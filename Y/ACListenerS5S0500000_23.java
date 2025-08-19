package Y;

import X.C0XNL;
import X.C1000600c2J;
import X.C1000780c2b;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1009660cGv;
import X.C994460bsP;
import X.C995390btu;
import X.C997300bwz;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public class ACListenerS5S0500000_23 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS5S0500000_23 aCListenerS5S0500000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S0500000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0500000_23.class.getName());
            LIZ$0(aCListenerS5S0500000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS5S0500000_23 aCListenerS5S0500000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S0500000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0500000_23.class.getName());
            LIZ$1(aCListenerS5S0500000_23, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS5S0500000_23 aCListenerS5S0500000_23, View view) {
        String name;
        String simpleName;
        aCListenerS5S0500000_23.getClass();
        C1009660cGv.LIZ(new C995390btu((NearbyCities.CityBean) aCListenerS5S0500000_23.l0, true, ((CityChangeHandler) aCListenerS5S0500000_23.l1).LIZJ, true));
        ((C1000600c2J) aCListenerS5S0500000_23.l2).LIZIZ = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aCListenerS5S0500000_23.l1;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aCListenerS5S0500000_23.l4;
        NearbyCities.CityBean cityBean2 = (NearbyCities.CityBean) aCListenerS5S0500000_23.l0;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        String str = "";
        if (cityBean == null || (name = cityBean.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean2.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        linkedHashMap.put("click_type", "change");
        C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        PopupWindow popupWindow = (PopupWindow) ((Ref.ObjectRef) aCListenerS5S0500000_23.l3).element;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popupWindow);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0500000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.changecity.CityChangeHandler$showChangeCityBubble$showChangeCityBubbleInner$builder$1$bubbleView$1$2", "com_bytedance_locallife_aweme_groupon_bizmodule_common_changecity_CityChangeHandler$showChangeCityBubble$showChangeCityBubbleInner$builder$1$bubbleView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS5S0500000_23 aCListenerS5S0500000_23, View view) {
        String name;
        aCListenerS5S0500000_23.getClass();
        C1000780c2b c1000780c2b = C1000780c2b.LIZ;
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(((CityChangeHandler) aCListenerS5S0500000_23.l0).LIZJ);
        Intrinsics.checkNotNullExpressionValue(cityBeanLIZIZ, "getCurrentCity(...)");
        C1000780c2b.LIZJ(cityBeanLIZIZ, ((CityChangeHandler) aCListenerS5S0500000_23.l0).LIZJ);
        C1000600c2J c1000600c2J = (C1000600c2J) aCListenerS5S0500000_23.l1;
        c1000600c2J.LIZ = false;
        c1000600c2J.LIZIZ = false;
        String simpleName = null;
        C1009660cGv.LIZ(new C994460bsP(false, null, ((CityChangeHandler) aCListenerS5S0500000_23.l0).LIZJ, 47));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aCListenerS5S0500000_23.l0;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aCListenerS5S0500000_23.l3;
        NearbyCities.CityBean cityBean2 = (NearbyCities.CityBean) aCListenerS5S0500000_23.l4;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        String str = "";
        if (cityBean == null || (name = cityBean.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean2.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        linkedHashMap.put("click_type", "close");
        C1002310c54.LIZJ("life_window_city_change_click", linkedHashMap);
        PopupWindow popupWindow = (PopupWindow) ((Ref.ObjectRef) aCListenerS5S0500000_23.l2).element;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popupWindow);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0500000_23.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.changecity.CityChangeHandler$showChangeCityBubble$showChangeCityBubbleInner$builder$1$bubbleView$1$3", "com_bytedance_locallife_aweme_groupon_bizmodule_common_changecity_CityChangeHandler$showChangeCityBubble$showChangeCityBubbleInner$builder$1$bubbleView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS5S0500000_23(com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler r2, X.C1000600c2J r3, com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r4, com.ss.android.ugc.aweme.feed.model.NearbyCities.CityBean r5, kotlin.jvm.internal.Ref.ObjectRef r6, int r7) {
        /*
            r1 = this;
            r1.$t = r7
            if (r7 == 0) goto L13
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            r0.l2 = r6
            r0.l3 = r4
            r0.l4 = r5
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r4
            r0.l1 = r2
            r0.l2 = r3
            r0.l3 = r6
            r0.l4 = r5
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS5S0500000_23.<init>(com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler, X.0c2J, com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean, com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
