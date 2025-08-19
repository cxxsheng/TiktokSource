package Y;

import X.C0XNL;
import X.C1435400nLb;
import X.C19286910Qu;
import X.C19287010Qv;
import X.C19287110Qw;
import X.C19305310Xw;
import X.C2177808Yj;
import X.C2177908Yk;
import X.C2258608mL;
import X.C2258708mM;
import android.view.View;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ACListenerS6S2200000_4 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S2200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S2200000_4.class.getName());
            LIZ$0(aCListenerS6S2200000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S2200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S2200000_4.class.getName());
            LIZ$1(aCListenerS6S2200000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS6S2200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S2200000_4.class.getName());
            LIZ$2(aCListenerS6S2200000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS6S2200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S2200000_4.class.getName());
            LIZ$3(aCListenerS6S2200000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS6S2200000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S2200000_4.class.getName());
            LIZ$4(aCListenerS6S2200000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        String simpleName;
        if (!Intrinsics.areEqual(((C2258608mL) aCListenerS6S2200000_4.l2).b, aCListenerS6S2200000_4.s0)) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIL().LJIIIIZZ(aCListenerS6S2200000_4.s0, aCListenerS6S2200000_4.s1);
            C2258608mL c2258608mL = (C2258608mL) aCListenerS6S2200000_4.l2;
            String str = aCListenerS6S2200000_4.s0;
            c2258608mL.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2258608mL.b = str;
            View view2 = ((C2258708mM) aCListenerS6S2200000_4.l3).itemView;
            final C2258608mL c2258608mL2 = (C2258608mL) aCListenerS6S2200000_4.l2;
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.08mN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c2258608mL2.notifyDataSetChanged();
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S2200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.BeautyModeSelectorAdapter$onBindViewHolder$1", "com_bytedance_android_live_effect_beauty_BeautyModeSelectorAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) throws JSONException {
        String simpleName;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS6S2200000_4.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            String str = aCListenerS6S2200000_4.s0;
            String str2 = aCListenerS6S2200000_4.s1;
            jSONObject.put("product_id", str);
            jSONObject.put("gd_pre_shelf_id", str2);
            EventCenter.enqueueEvent(new Event("gd_skeleton_on_click_confirm_btn", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            C2177808Yj.LIZ(((NewGoodsDetailStatusView) aCListenerS6S2200000_4.l3).C, "gd_skeleton_click_confirm", MapsKt__MapsKt.emptyMap());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S2200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.NewGoodsDetailStatusView$getSkeletonViewNative$1$1$3$1", "com_bytedance_locallife_pdp_view_NewGoodsDetailStatusView$getSkeletonViewNative$1$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        String simpleName;
        if (aCListenerS6S2200000_4.s0 != null) {
            SmartRouter.buildRoute(((C19287010Qv) aCListenerS6S2200000_4.l2).LJJIJIIJI(), aCListenerS6S2200000_4.s0).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
            eventMapBuilderNewBuilder.appendParam("author_id", ((User) aCListenerS6S2200000_4.l3).getUid());
            eventMapBuilderNewBuilder.appendParam("previous_page", aCListenerS6S2200000_4.s1);
            eventMapBuilderNewBuilder.appendParam("is_vs", 1);
            eventMapBuilderNewBuilder.appendParam("vs_app_theme", C19305310Xw.LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_video_click_showlist_detail_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaVsDescription", "com.ss.android.ugc.aweme.profile.panda.PandaVsDescription$displayVsProfile$1", "com_ss_android_ugc_aweme_profile_panda_PandaVsDescription$displayVsProfile$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S2200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaVsDescription$displayVsProfile$1", "com_ss_android_ugc_aweme_profile_panda_PandaVsDescription$displayVsProfile$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) {
        String simpleName;
        String str;
        String strLIZIZ;
        if (aCListenerS6S2200000_4.s0 != null) {
            SmartRouter.buildRoute(((C19286910Qu) aCListenerS6S2200000_4.l2).LJJIJIIJI(), aCListenerS6S2200000_4.s0).open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (((C19286910Qu) aCListenerS6S2200000_4.l2).LJJJLIIL()) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("author_id", ((User) aCListenerS6S2200000_4.l3).getUid());
            if (((C19286910Qu) aCListenerS6S2200000_4.l2).LJJJLIIL()) {
                strLIZIZ = "";
            } else {
                strLIZIZ = C19287110Qw.LIZIZ((User) aCListenerS6S2200000_4.l3);
            }
            eventMapBuilderNewBuilder.appendParam("homepage_type", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("previous_page", aCListenerS6S2200000_4.s1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_showlist_more_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaLongVideoDescription", "com.ss.android.ugc.aweme.profile.panda.PandaLongVideoDescription$displayLongVideoProfile$1", "com_ss_android_ugc_aweme_profile_panda_PandaLongVideoDescription$displayLongVideoProfile$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S2200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaLongVideoDescription$displayLongVideoProfile$1", "com_ss_android_ugc_aweme_profile_panda_PandaLongVideoDescription$displayLongVideoProfile$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS6S2200000_4 aCListenerS6S2200000_4, View view) throws JSONException {
        String simpleName;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS6S2200000_4.l2;
        if (!booleanRef.element) {
            booleanRef.element = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            String str = aCListenerS6S2200000_4.s0;
            String str2 = aCListenerS6S2200000_4.s1;
            jSONObject.put("product_id", str);
            jSONObject.put("gd_pre_shelf_id", str2);
            EventCenter.enqueueEvent(new Event("gd_skeleton_on_click_confirm_btn", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            C2177908Yk.LIZ(((com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView) aCListenerS6S2200000_4.l3).C, "gd_skeleton_click_confirm", MapsKt__MapsKt.emptyMap());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S2200000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.NewGoodsDetailStatusView$getSkeletonViewNative$1$1$3$1", "com_ss_android_ugc_aweme_trade_goods_view_NewGoodsDetailStatusView$getSkeletonViewNative$1$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S2200000_4(Object obj, String str, String str2, Object obj2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
    }
}
