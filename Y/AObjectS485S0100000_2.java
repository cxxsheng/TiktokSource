package Y;

import X.AbstractC212611182c;
import X.C04IW;
import X.C04JM;
import X.C04N0;
import X.C07V2;
import X.C1114804Hn;
import X.C1115104Hq;
import X.C1115204Hr;
import X.C1116204Ib;
import X.C1139804Rd;
import X.InterfaceC1116404Id;
import X.InterfaceC1119404Jh;
import X.InterfaceC1936107bQ;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MobLogger;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseSupplementaryFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class AObjectS485S0100000_2 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$onCreate$5();
    }

    public static final Object invoke$10(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).getDataContext();
    }

    public static final Object invoke$13(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        LivePlayFragment livePlayFragment = (LivePlayFragment) aObjectS485S0100000_2.l0;
        LivePlayFragment.lambda$semisugar$getFragment$0(livePlayFragment);
        return livePlayFragment;
    }

    public static final Object invoke$14(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).roomEngine();
    }

    public static final Object invoke$15(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$prepareWidget$44();
    }

    public static final Object invoke$16(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return LivePlayFragment.lambda$startRoom$52((RoomContext) aObjectS485S0100000_2.l0);
    }

    public static final Object invoke$17(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return LivePlayFragment.lambda$startRoom$53(aObjectS485S0100000_2.l0);
    }

    public static final Object invoke$18(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$54();
    }

    public static final Object invoke$19(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$55();
    }

    public static final Object invoke$2(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$onCreate$6();
    }

    public static final Object invoke$20(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$49();
    }

    public static final Object invoke$21(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$50();
    }

    public static final Object invoke$3(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$47();
    }

    public static final Object invoke$33(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((DYShareResultPopDialog) aObjectS485S0100000_2.l0).lambda$onCreate$0();
    }

    public static final Object invoke$34(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((DYShareResultPopDialog) aObjectS485S0100000_2.l0).lambda$onCreate$1();
    }

    public static final Object invoke$4(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$setRoom$66();
    }

    public static final Object invoke$5(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$new$101();
    }

    public static final Object invoke$6(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$setRoom$67();
    }

    public static final Object invoke$7(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$onRoomEnterV2$116();
    }

    public static final Object invoke$8(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$onRoomEnterV2$117();
    }

    public static final Object invoke$9(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((LivePlayFragment) aObjectS485S0100000_2.l0).lambda$startRoom$48();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            default:
                return null;
        }
    }

    public static final Object invoke$12(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        C04N0 c04n0 = (C04N0) aObjectS485S0100000_2.l0;
        c04n0.start();
        return c04n0;
    }

    public static final Object invoke$39(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1116204Ib) aObjectS485S0100000_2.l0).LJII;
    }

    public static final Object invoke$40(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C04IW) aObjectS485S0100000_2.l0).LIZJ;
    }

    public static final Object invoke$41(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115204Hr) aObjectS485S0100000_2.l0).n;
    }

    public static final Object invoke$22(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        Function0<Unit> function0 = ((EnterpriseSupplementaryFragment) aObjectS485S0100000_2.l0).callback;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).d.LIZJ;
    }

    public static final Object invoke$25(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZJ;
    }

    public static final Object invoke$26(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).c.LJIILJJIL;
    }

    public static final Object invoke$28(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL;
    }

    public static final Object invoke$30(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL;
    }

    public static final Object invoke$32(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL;
    }

    public static final Object invoke$35(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return Boolean.valueOf(!((C1114804Hn) aObjectS485S0100000_2.l0).d);
    }

    public static final Object invoke$37(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1114804Hn) aObjectS485S0100000_2.l0).h.LIZLLL;
    }

    public static final Object invoke$11(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        InterfaceC1936107bQ interfaceC1936107bQCreateRevenueInstance = ((ILiveRevenueService) ServiceManager.getService(ILiveRevenueService.class)).createRevenueInstance(((RoomContext) aObjectS485S0100000_2.l0).mo1().getValue());
        interfaceC1936107bQCreateRevenueInstance.start();
        return interfaceC1936107bQCreateRevenueInstance;
    }

    public static final Object invoke$23(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL.businessManager().LIZ(C07V2.class);
    }

    public static final Object invoke$27(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        ((InterfaceC1116404Id) ((C1115104Hq) aObjectS485S0100000_2.l0).f.LIZ(InterfaceC1116404Id.class)).Rf0(new C04JM(new C1139804Rd(1)));
        return Unit.INSTANCE;
    }

    public static final Object invoke$29(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL.businessManager().LIZ(C07V2.class);
    }

    public static final Object invoke$31(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1115104Hq) aObjectS485S0100000_2.l0).b.LIZLLL.businessManager().LIZ(C07V2.class);
    }

    public static final Object invoke$36(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((C1114804Hn) aObjectS485S0100000_2.l0).h.LIZLLL.businessManager().LIZ(C07V2.class);
    }

    public static final Object invoke$38(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        return ((InterfaceC1119404Jh) ((C1116204Ib) aObjectS485S0100000_2.l0).LIZ(InterfaceC1119404Jh.class)).Rz();
    }

    public static final Object invoke$0(AObjectS485S0100000_2 aObjectS485S0100000_2) {
        MobLogger.with(((LivePlayFragment) aObjectS485S0100000_2.l0).getActivity()).send("audience_live_over", "back", 0L, 0L);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_room_exit", "user close on end fragment");
        ((LivePlayFragment) aObjectS485S0100000_2.l0).tryUserClose(8);
        return Boolean.TRUE;
    }

    public AObjectS485S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS485S0100000_2(LivePlayFragment livePlayFragment, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = livePlayFragment;
        } else {
            this.l0 = livePlayFragment;
        }
    }
}
