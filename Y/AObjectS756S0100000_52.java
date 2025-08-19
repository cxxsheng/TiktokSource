package Y;

import X.C07W5;
import X.C1916707Vy;
import X.C1926807Zv;
import X.C1926907Zw;
import X.C1IM8;
import X.C1IM9;
import X.C1IMA;
import X.C1IMB;
import X.C1IMD;
import X.C1IME;
import X.C1IMF;
import X.C1IMG;
import X.C1IMH;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AObjectS756S0100000_52 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS756S0100000_52(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, int i) {
        this.$t = i;
        this.l0 = stateDefinitionBuilder;
    }

    public static final Object invoke$0(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1im9);
    }

    public static final Object invoke$1(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
        C1926907Zw c1926907Zw = new C1926907Zw();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1926907Zw);
    }

    public static final Object invoke$10(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1IM8 c1im8 = new C1IM8();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1im8, c1im9);
    }

    public static final Object invoke$11(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$12(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1IM8 c1im8 = new C1IM8();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1im8, c1im9);
    }

    public static final Object invoke$13(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IME c1ime = new C1IME();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ime);
    }

    public static final Object invoke$14(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$15(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$16(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IMH c1imh = new C1IMH();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1imh);
    }

    public static final Object invoke$17(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1IM8 c1im8 = new C1IM8();
        C1926807Zv c1926807Zv = new C1926807Zv();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1im8, c1926807Zv);
    }

    public static final Object invoke$18(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IMA c1ima = C1IMA.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ima);
    }

    public static final Object invoke$19(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Idle idle = new PaidSceneState.Idle();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, c1im9);
    }

    public static final Object invoke$2(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1im9);
    }

    public static final Object invoke$20(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMB c1imb = new C1IMB();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imb);
    }

    public static final Object invoke$21(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$22(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Idle idle = new PaidSceneState.Idle();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, c1im9);
    }

    public static final Object invoke$24(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IMH c1imh = new C1IMH();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1imh);
    }

    public static final Object invoke$25(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Idle idle = new PaidSceneState.Idle();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, null);
    }

    public static final Object invoke$26(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$27(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1im9);
    }

    public static final Object invoke$28(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1im9);
    }

    public static final Object invoke$29(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1im9);
    }

    public static final Object invoke$3(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
        C1IMB c1imb = new C1IMB();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1imb);
    }

    public static final Object invoke$30(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1926907Zw c1926907Zw = new C1926907Zw();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1926907Zw);
    }

    public static final Object invoke$31(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1im9);
    }

    public static final Object invoke$32(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IMH c1imh = new C1IMH();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1imh);
    }

    public static final Object invoke$33(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMB c1imb = new C1IMB();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imb);
    }

    public static final Object invoke$34(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1im9);
    }

    public static final Object invoke$35(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IME c1ime = new C1IME();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ime);
    }

    public static final Object invoke$36(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1im9);
    }

    public static final Object invoke$37(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1IM8 c1im8 = new C1IM8();
        C1926807Zv c1926807Zv = new C1926807Zv();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1im8, c1926807Zv);
    }

    public static final Object invoke$38(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IME c1ime = new C1IME();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ime);
    }

    public static final Object invoke$39(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
        C1IMF c1imf = new C1IMF();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1imf);
    }

    public static final Object invoke$4(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IMH c1imh = new C1IMH();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1imh);
    }

    public static final Object invoke$40(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$41(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IME c1ime = new C1IME();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ime);
    }

    public static final Object invoke$43(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$44(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Undelivery undelivery = new PaidSceneState.Undelivery();
        C1IMD c1imd = new C1IMD();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, undelivery, c1imd);
    }

    public static final Object invoke$45(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.None none = PaidSceneState.None.INSTANCE;
        C1IMH c1imh = new C1IMH();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, none, c1imh);
    }

    public static final Object invoke$5(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
        C1IMG c1img = new C1IMG();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1img);
    }

    public static final Object invoke$6(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1im9);
    }

    public static final Object invoke$7(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.Idle idle = new PaidSceneState.Idle();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, null);
    }

    public static final Object invoke$8(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
        C1IM9 c1im9 = new C1IM9();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1im9);
    }

    public static final Object invoke$9(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object it) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C1IME c1ime = new C1IME();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c1ime);
    }

    public static final Object invoke$23(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        C1916707Vy it = (C1916707Vy) obj;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PaidSceneState.TempWatching tempWatching = new PaidSceneState.TempWatching();
        C07W5 c07w5 = new C07W5(it.LIZIZ, it.LIZJ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatching, c07w5);
    }

    public static final Object invoke$42(AObjectS756S0100000_52 aObjectS756S0100000_52, Object on, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS756S0100000_52.l0;
        C1916707Vy it = (C1916707Vy) obj;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
            C07W5 c07w5 = new C07W5(it.LIZIZ, it.LIZJ);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c07w5);
        }
        PaidSceneState.TempWatchEnd tempWatchEnd2 = new PaidSceneState.TempWatchEnd();
        C1IMA c1ima = C1IMA.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd2, c1ima);
    }
}
