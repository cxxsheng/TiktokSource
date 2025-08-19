package Y;

import X.C0XNL;
import X.C0YA4;
import X.C0YA5;
import X.C0YA8;
import X.C0YEC;
import X.C0YED;
import X.C0YER;
import X.C1184410gom;
import X.C862750XmA;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.Car;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.EnterPropDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ACListenerS7S0301000_21 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS7S0301000_21 aCListenerS7S0301000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0301000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0301000_21.class.getName());
            LIZ$0(aCListenerS7S0301000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0301000_21 aCListenerS7S0301000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0301000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0301000_21.class.getName());
            LIZ$1(aCListenerS7S0301000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS7S0301000_21 aCListenerS7S0301000_21, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S0301000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0301000_21.class.getName());
            LIZ$2(aCListenerS7S0301000_21, view);
        }
    }

    public static void LIZ$0(ACListenerS7S0301000_21 aCListenerS7S0301000_21, View view) {
        String simpleName;
        String microAppSchemaModel = ((Car) aCListenerS7S0301000_21.l0).getMicroAppSchemaModel();
        if (microAppSchemaModel != null) {
            C0YA4 c0ya4 = (C0YA4) aCListenerS7S0301000_21.l2;
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom("general_search");
            builder.position("microapp");
            builder.scene(Scene.GLOBAL_SEARCH);
            ExtraParams extraParamsBuild = builder.build();
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                Context context = c0ya4.itemView.getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sslocal://microapp?app_id=tt3ed7486aa1fd80c3&start_page=");
                sb.append(Uri.encode(microAppSchemaModel));
                service.openMiniApp(context, StringBuilderCache.release(sb), extraParamsBuild);
            }
        }
        C0YA8 c0ya8 = ((C0YA5) aCListenerS7S0301000_21.l1).x;
        String title = ((Car) aCListenerS7S0301000_21.l0).getTitle();
        int i = aCListenerS7S0301000_21.i3;
        View itemView = ((C0YA4) aCListenerS7S0301000_21.l2).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ItemMobParam itemMobParam = C1184410gom.LIZ(itemView);
        c0ya8.getClass();
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJZ("vehicle_brand");
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", "click_photo");
        searchResultClickMobEventLIZIZ.LJLLJ(UGCMonitor.TYPE_PHOTO);
        searchResultClickMobEventLIZIZ.LJLJLJ(title);
        searchResultClickMobEventLIZIZ.LJLLILLLL("");
        searchResultClickMobEventLIZIZ.LJJLIIJ(c0ya8.b);
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(i));
        searchResultClickMobEventLIZIZ.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS7S0301000_21.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ada.CarBrandCarsAdapter$CarBrandCarsViewHolder$bind$4", "com_ss_android_ugc_aweme_discover_mixfeed_adapter_CarBrandCarsAdapter$CarBrandCarsViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S0301000_21 aCListenerS7S0301000_21, View view) {
        String simpleName;
        if (((NewFaceSticker) aCListenerS7S0301000_21.l0).getEffectId() != null) {
            Intrinsics.checkNotNull(view);
            ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(view);
            EnterPropDetailMobEvent enterPropDetailMobEvent = new EnterPropDetailMobEvent();
            enterPropDetailMobEvent.LJJJLZIJ("aladdin_card");
            enterPropDetailMobEvent.LJJIJIIJI(itemMobParamLIZ.LJII);
            enterPropDetailMobEvent.LJJZ(itemMobParamLIZ.LJFF);
            enterPropDetailMobEvent.LJJLIIIJL(itemMobParamLIZ.LJIILLIIL);
            enterPropDetailMobEvent.LJJI("prop_id", ((NewFaceSticker) aCListenerS7S0301000_21.l0).getEffectId());
            enterPropDetailMobEvent.LJJI("from_user_id", ((NewFaceSticker) aCListenerS7S0301000_21.l0).getOwnerId());
            enterPropDetailMobEvent.post();
            C0YER.LIZ(view, ((NewFaceSticker) aCListenerS7S0301000_21.l0).getOwnerId());
            ArrayList arrayList = new ArrayList();
            String effectId = ((NewFaceSticker) aCListenerS7S0301000_21.l0).getEffectId();
            Intrinsics.checkNotNull(effectId);
            arrayList.add(effectId);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C0YEC) aCListenerS7S0301000_21.l1).a, "//stickers/detail");
            smartRouteBuildRoute.withParam("extra_stickers", arrayList);
            smartRouteBuildRoute.withParam("extra_sticker_from", "reuse");
            smartRouteBuildRoute.open();
            ((C0YEC) aCListenerS7S0301000_21.l1).b.LIZIZ(aCListenerS7S0301000_21.i3, ((C0YED) aCListenerS7S0301000_21.l2).itemView, (NewFaceSticker) aCListenerS7S0301000_21.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0301000_21.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.EffectCardListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_alading_EffectCardListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012e A[PHI: r9 r10 r11
      0x012e: PHI (r9v2 java.lang.Long) = (r9v1 java.lang.Long), (r9v4 java.lang.Long), (r9v4 java.lang.Long), (r9v4 java.lang.Long), (r9v4 java.lang.Long) binds: [B:58:0x012b, B:45:0x00e0, B:47:0x00e6, B:49:0x00ec, B:51:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r10v2 java.lang.Integer) = 
      (r10v1 java.lang.Integer)
      (r10v4 java.lang.Integer)
      (r10v4 java.lang.Integer)
      (r10v4 java.lang.Integer)
      (r10v4 java.lang.Integer)
     binds: [B:58:0x012b, B:45:0x00e0, B:47:0x00e6, B:49:0x00ec, B:51:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r11v1 java.lang.String) = 
      (r11v0 java.lang.String)
      (r11v3 java.lang.String)
      (r11v3 java.lang.String)
      (r11v3 java.lang.String)
      (r11v3 java.lang.String)
     binds: [B:58:0x012b, B:45:0x00e0, B:47:0x00e6, B:49:0x00ec, B:51:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS7S0301000_21 r13, android.view.View r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0301000_21.LIZ$2(Y.ACListenerS7S0301000_21, android.view.View):void");
    }

    public ACListenerS7S0301000_21(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
