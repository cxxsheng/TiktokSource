package Y;

import X.C07OX;
import X.C07UR;
import X.C1IMA;
import X.C1IMB;
import X.C1IMC;
import X.C1IMF;
import X.C1IMG;
import X.C1IMI;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AObjectS466S0200000_52 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public AObjectS466S0200000_52(C07UR c07ur, StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, int i) {
        this.$t = i;
        this.l0 = c07ur;
        this.l1 = stateDefinitionBuilder;
    }

    public static final Object invoke$0(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
            C1IMB c1imb = new C1IMB();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1imb);
        }
        PaidSceneState.Idle idle = new PaidSceneState.Idle();
        C1IMA c1ima = C1IMA.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, idle, c1ima);
    }

    public static final Object invoke$1(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
            C1IMB c1imb = new C1IMB();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1imb);
        }
        PaidSceneState.TempWatchEnd tempWatchEnd2 = new PaidSceneState.TempWatchEnd();
        C1IMI c1imi = new C1IMI();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd2, c1imi);
    }

    public static final Object invoke$2(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
            C1IMF c1imf = new C1IMF();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1imf);
        }
        PaidSceneState.Delivery delivery2 = new PaidSceneState.Delivery();
        C1IMC c1imc = new C1IMC();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery2, c1imc);
    }

    public static final Object invoke$3(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
            C1IMB c1imb = new C1IMB();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1imb);
        }
        PaidSceneState.TempWatchEnd tempWatchEnd2 = new PaidSceneState.TempWatchEnd();
        C1IMI c1imi = new C1IMI();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd2, c1imi);
    }

    public static final Object invoke$4(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
            C1IMG c1img = new C1IMG();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1img);
        }
        PaidSceneState.Delivery delivery2 = new PaidSceneState.Delivery();
        C1IMC c1imc = new C1IMC();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery2, c1imc);
    }

    public static final Object invoke$5(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
            C1IMF c1imf = new C1IMF();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1imf);
        }
        PaidSceneState.Delivery delivery2 = new PaidSceneState.Delivery();
        C1IMC c1imc = new C1IMC();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery2, c1imc);
    }

    public static final Object invoke$6(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.TempWatchEnd tempWatchEnd = new PaidSceneState.TempWatchEnd();
            C1IMB c1imb = new C1IMB();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd, c1imb);
        }
        PaidSceneState.TempWatchEnd tempWatchEnd2 = new PaidSceneState.TempWatchEnd();
        C1IMI c1imi = new C1IMI();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, tempWatchEnd2, c1imi);
    }

    public static final Object invoke$7(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
            C1IMA c1ima = C1IMA.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1ima);
        }
        PaidSceneState.Delivery delivery2 = new PaidSceneState.Delivery();
        C1IMC c1imc = new C1IMC();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery2, c1imc);
    }

    public static final Object invoke$8(AObjectS466S0200000_52 aObjectS466S0200000_52, Object on, Object it) {
        C07UR c07ur = (C07UR) aObjectS466S0200000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aObjectS466S0200000_52.l1;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C07OX.LIZ[c07ur.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            PaidSceneState.Delivery delivery = new PaidSceneState.Delivery();
            C1IMG c1img = new C1IMG();
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery, c1img);
        }
        PaidSceneState.Delivery delivery2 = new PaidSceneState.Delivery();
        C1IMC c1imc = new C1IMC();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, delivery2, c1imc);
    }
}
