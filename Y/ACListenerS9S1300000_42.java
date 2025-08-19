package Y;

import X.C0XNL;
import X.C20740415z5;
import X.C207613165w;
import X.C207614165x;
import X.C982003lv;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiProduct;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS9S1300000_42 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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

    public static final void onClick$0(ACListenerS9S1300000_42 aCListenerS9S1300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S1300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1300000_42.class.getName());
            LIZ$0(aCListenerS9S1300000_42, view);
        }
    }

    public static final void onClick$2(ACListenerS9S1300000_42 aCListenerS9S1300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S1300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S1300000_42.class.getName());
            LIZ$1(aCListenerS9S1300000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS9S1300000_42 aCListenerS9S1300000_42, View view) {
        C20740415z5 c20740415z5 = (C20740415z5) aCListenerS9S1300000_42.l1;
        PoiProduct poiProduct = (PoiProduct) aCListenerS9S1300000_42.l2;
        PoiBundle poiBundle = (PoiBundle) aCListenerS9S1300000_42.l3;
        String str = aCListenerS9S1300000_42.s0;
        c20740415z5.getClass();
        PoiSpu poiSpu = poiProduct.detailInfo;
        if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getUrl())) {
            C207614165x.LIZIZ(c20740415z5.itemView.getContext(), poiProduct.detailInfo.getSchemaType(), poiProduct.detailInfo.getUrl(), "poi_page", "click_card");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("product_id", poiProduct.extId);
            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
            eventMapBuilderNewBuilder.appendParam("content_type", str);
            eventMapBuilderNewBuilder.appendParam("video_id", poiBundle.awemeid);
            C20740415z5.h2(poiProduct, eventMapBuilderNewBuilder);
            C207613165w.LIZLLL(poiBundle, "project_click_card", eventMapBuilderNewBuilder);
        }
    }

    public static void LIZ$1(ACListenerS9S1300000_42 aCListenerS9S1300000_42, View view) {
        String str;
        String str2;
        String str3;
        String str4;
        PoiSpu poiSpu = ((PoiProduct) aCListenerS9S1300000_42.l1).detailInfo;
        String simpleName = null;
        if (poiSpu != null && !TextUtils.isEmpty(poiSpu.getUrl())) {
            C207614165x.LIZIZ(((C982003lv) aCListenerS9S1300000_42.l2).itemView.getContext(), ((PoiProduct) aCListenerS9S1300000_42.l1).detailInfo.getSchemaType(), ((PoiProduct) aCListenerS9S1300000_42.l1).detailInfo.getUrl(), "poi_page", "click_card");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            PoiBundle poiBundle = (PoiBundle) aCListenerS9S1300000_42.l3;
            if (poiBundle != null) {
                str = poiBundle.previousEnterFrom;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_enter_from", str);
            eventMapBuilderNewBuilder.appendParam("product_id", ((PoiProduct) aCListenerS9S1300000_42.l1).extId);
            PoiBundle poiBundle2 = (PoiBundle) aCListenerS9S1300000_42.l3;
            if (poiBundle2 != null) {
                str2 = poiBundle2.poiId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str2);
            PoiBundle poiBundle3 = (PoiBundle) aCListenerS9S1300000_42.l3;
            if (poiBundle3 != null) {
                str3 = poiBundle3.enterId;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str3);
            eventMapBuilderNewBuilder.appendParam("content_type", aCListenerS9S1300000_42.s0);
            PoiBundle poiBundle4 = (PoiBundle) aCListenerS9S1300000_42.l3;
            if (poiBundle4 != null) {
                str4 = poiBundle4.awemeid;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("video_id", str4);
            C982003lv c982003lv = (C982003lv) aCListenerS9S1300000_42.l2;
            PoiProduct poiProduct = (PoiProduct) aCListenerS9S1300000_42.l1;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            c982003lv.getClass();
            int i = poiProduct.houseType;
            if (i != 1) {
                if (i == 2) {
                    eventMapBuilderNewBuilder.appendParam("house_type", "old");
                }
            } else {
                eventMapBuilderNewBuilder.appendParam("house_type", "new");
            }
            C207613165w.LIZLLL((PoiBundle) aCListenerS9S1300000_42.l3, "project_click_card", eventMapBuilderNewBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S1300000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiExpDcdProductViewHolder$bind$1", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiExpDcdProductViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012b A[PHI: r3
      0x012b: PHI (r3v39 android.app.Activity) = (r3v35 android.app.Activity), (r3v40 android.app.Activity) binds: [B:83:0x0129, B:74:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS9S1300000_42 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS9S1300000_42.LIZ$0(Y.ACListenerS9S1300000_42, android.view.View):void");
    }

    public ACListenerS9S1300000_42(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
