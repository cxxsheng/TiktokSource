package Y;

import X.C0D0O;
import X.C0DE8;
import X.C0DHV;
import X.C0DHZ;
import X.C0DK0;
import X.C0DK1;
import X.C0DKA;
import X.C0DKC;
import X.C0XNL;
import X.C321770Cce;
import X.InterfaceC321340Cbx;
import X.InterfaceC321780Ccf;
import X.InterfaceC321930Ccu;
import android.view.View;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ACListenerS5S0400000_7 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS5S0400000_7 aCListenerS5S0400000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S0400000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0400000_7.class.getName());
            LIZ$0(aCListenerS5S0400000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS5S0400000_7 aCListenerS5S0400000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S0400000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S0400000_7.class.getName());
            LIZ$1(aCListenerS5S0400000_7, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS5S0400000_7 aCListenerS5S0400000_7, View view) {
        C0DK0 c0dk0;
        C0DKA c0dkaLIZJ;
        C0DKC c0dkcLJII = ((C0DHV) aCListenerS5S0400000_7.l0).LJII();
        if (c0dkcLJII != null && (c0dkaLIZJ = c0dkcLJII.LIZJ()) != null) {
            ECRouterService.INSTANCE.openSchema(((C0DHZ) aCListenerS5S0400000_7.l2).getContext(), c0dkaLIZJ.LIZJ());
        }
        C0DE8 c0de8 = (C0DE8) aCListenerS5S0400000_7.l1;
        if (c0de8 != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de8, "button", null, null, bool, null, null);
        }
        C0DHZ c0dhz = (C0DHZ) aCListenerS5S0400000_7.l2;
        C0DK1 c0dk1 = (C0DK1) ((Ref.ObjectRef) aCListenerS5S0400000_7.l3).element;
        c0dhz.getClass();
        String simpleName = null;
        if ((c0dk1 instanceof C0DK0) && (c0dk0 = (C0DK0) c0dk1) != null) {
            c0dk0.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0400000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.ResourceCardView$bindNativeCard$5$1", "com_bytedance_android_shopping_feed_resourcecard_view_ResourceCardView$bindNativeCard$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS5S0400000_7 aCListenerS5S0400000_7, View view) {
        Integer type;
        String strLIZJ;
        Integer type2;
        String schema;
        InterfaceC321340Cbx interfaceC321340Cbx = (InterfaceC321340Cbx) aCListenerS5S0400000_7.l0;
        String simpleName = null;
        if (interfaceC321340Cbx != null) {
            CommonFindSameElement commonFindSameElement = (CommonFindSameElement) aCListenerS5S0400000_7.l1;
            if (commonFindSameElement != null && (schema = commonFindSameElement.getSchema()) != null) {
                strLIZJ = C0D0O.LIZJ(schema, (C321770Cce) aCListenerS5S0400000_7.l2, "a1.b8094.c86220.d28012", new Pair[0]);
            } else {
                strLIZJ = null;
            }
            InterfaceC321780Ccf interfaceC321780Ccf = (InterfaceC321780Ccf) aCListenerS5S0400000_7.l3;
            CommonFindSameElement commonFindSameElement2 = (CommonFindSameElement) aCListenerS5S0400000_7.l1;
            if (commonFindSameElement2 != null) {
                type2 = commonFindSameElement2.getType();
            } else {
                type2 = null;
            }
            interfaceC321340Cbx.LJ(strLIZJ, interfaceC321780Ccf, type2);
        }
        InterfaceC321930Ccu interfaceC321930Ccu = ((C321770Cce) aCListenerS5S0400000_7.l2).a;
        if (interfaceC321930Ccu != null) {
            CommonFindSameElement commonFindSameElement3 = (CommonFindSameElement) aCListenerS5S0400000_7.l1;
            if (commonFindSameElement3 != null) {
                type = commonFindSameElement3.getType();
            } else {
                type = null;
            }
            interfaceC321930Ccu.LJJIIJZLJL(1, null, type);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S0400000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ind1.AnchorV4FindSameIndicator$bind$2", "com_bytedance_android_shopping_anchorv4_voavhs_head_indicator_AnchorV4FindSameIndicator$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S0400000_7(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
