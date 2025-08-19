package Y;

import X.C07UR;
import X.C07V0;
import X.C07VN;
import X.C07VO;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1912707Uk;
import X.C1913707Uu;
import X.C1913807Uv;
import X.C1913907Uw;
import X.C1914007Ux;
import X.C1914107Uy;
import X.C1914207Uz;
import X.C1916707Vy;
import X.C1IM8;
import X.C659610PnI;
import android.graphics.Bitmap;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AObjectS339S0100000_52 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS339S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$6(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        Bitmap bitmap = (Bitmap) aObjectS339S0100000_52.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS529S0100000_52(bitmap, 5));
        callScope.on(4, new AObjectS529S0100000_52(bitmap, 2));
        callScope.on(6, new AObjectS529S0100000_52(bitmap, 3));
        return callScope.onDefault(new AObjectS529S0100000_52(bitmap, 4));
    }

    public static final Object invoke$0(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1914207Uz.class), new AObjectS756S0100000_52(state, 38));
        state.LIZIZ(C659610PnI.LIZ(C07V0.class), new AObjectS466S0200000_52(c07ur, state, 3));
        state.LIZIZ(C659610PnI.LIZ(C1914107Uy.class), new AObjectS756S0100000_52(state, 21));
        state.LIZIZ(C659610PnI.LIZ(C1916707Vy.class), new AObjectS756S0100000_52(state, 23));
        state.LIZIZ(C659610PnI.LIZ(C1912607Uj.class), new AObjectS756S0100000_52(state, 26));
        state.LIZIZ(C659610PnI.LIZ(C1912507Ui.class), new AObjectS466S0200000_52(c07ur, state, 5));
        state.LIZIZ(C659610PnI.LIZ(C07VN.class), new AObjectS756S0100000_52(state, 30));
        state.LIZIZ(C659610PnI.LIZ(C1913807Uv.class), new AObjectS756S0100000_52(state, 32));
        state.LIZIZ(C659610PnI.LIZ(C07VO.class), new AObjectS756S0100000_52(state, 34));
        state.LIZIZ(C659610PnI.LIZ(C1912707Uk.class), new AObjectS756S0100000_52(state, 36));
        state.LIZIZ(C659610PnI.LIZ(C1913907Uw.class), new AObjectS756S0100000_52(state, 17));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1914207Uz.class), new AObjectS756S0100000_52(state, 9));
        state.LIZIZ(C659610PnI.LIZ(C1914107Uy.class), new AObjectS756S0100000_52(state, 11));
        state.LIZIZ(C659610PnI.LIZ(C07V0.class), new AObjectS466S0200000_52(c07ur, state, 0));
        state.LIZIZ(C659610PnI.LIZ(C1912607Uj.class), new AObjectS756S0100000_52(state, 14));
        state.LIZIZ(C659610PnI.LIZ(C1912507Ui.class), new AObjectS466S0200000_52(c07ur, state, 2));
        state.LIZIZ(C659610PnI.LIZ(C1913807Uv.class), new AObjectS756S0100000_52(state, 16));
        state.LIZIZ(C659610PnI.LIZ(C07VO.class), new AObjectS756S0100000_52(state, 19));
        state.LIZIZ(C659610PnI.LIZ(C1912707Uk.class), new AObjectS756S0100000_52(state, 22));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder create = (StateMachine.GraphBuilder) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        create.LIZ(PaidSceneState.None.INSTANCE);
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.None.class), new AObjectS142S0000000_52(15));
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.Idle.class), new AObjectS339S0100000_52(c07ur, 1));
        create.LIZJ(C659610PnI.LIZ(C1IM8.class), new AObjectS142S0000000_52(14));
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.TempWatching.class), new AObjectS339S0100000_52(c07ur, 0));
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.TempWatchEnd.class), new AObjectS339S0100000_52(c07ur, 3));
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.Undelivery.class), new AObjectS339S0100000_52(c07ur, 4));
        create.LIZJ(C659610PnI.LIZ(PaidSceneState.Delivery.class), new AObjectS339S0100000_52(c07ur, 5));
        create.LIZIZ(new AObjectS296S0100000_3(c07ur, 22));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1914207Uz.class), new AObjectS756S0100000_52(state, 35));
        state.LIZIZ(C659610PnI.LIZ(C07V0.class), new AObjectS466S0200000_52(c07ur, state, 6));
        state.LIZIZ(C659610PnI.LIZ(C1914107Uy.class), new AObjectS756S0100000_52(state, 40));
        state.LIZIZ(C659610PnI.LIZ(C1916707Vy.class), new AObjectS756S0100000_52(state, 42));
        state.LIZIZ(C659610PnI.LIZ(C1912607Uj.class), new AObjectS756S0100000_52(state, 44));
        state.LIZIZ(C659610PnI.LIZ(C1912507Ui.class), new AObjectS466S0200000_52(c07ur, state, 8));
        state.LIZIZ(C659610PnI.LIZ(C07VN.class), new AObjectS756S0100000_52(state, 1));
        state.LIZIZ(C659610PnI.LIZ(C1913807Uv.class), new AObjectS756S0100000_52(state, 4));
        state.LIZIZ(C659610PnI.LIZ(C07VO.class), new AObjectS756S0100000_52(state, 6));
        state.LIZIZ(C659610PnI.LIZ(C1912707Uk.class), new AObjectS756S0100000_52(state, 8));
        state.LIZIZ(C659610PnI.LIZ(C1913907Uw.class), new AObjectS756S0100000_52(state, 37));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1914207Uz.class), new AObjectS756S0100000_52(state, 13));
        state.LIZIZ(C659610PnI.LIZ(C07V0.class), new AObjectS466S0200000_52(c07ur, state, 1));
        state.LIZIZ(C659610PnI.LIZ(C1914107Uy.class), new AObjectS756S0100000_52(state, 15));
        state.LIZIZ(C659610PnI.LIZ(C1916707Vy.class), new AObjectS756S0100000_52(state, 18));
        state.LIZIZ(C659610PnI.LIZ(C1912607Uj.class), new AObjectS756S0100000_52(state, 20));
        state.LIZIZ(C659610PnI.LIZ(C1912507Ui.class), new AObjectS466S0200000_52(c07ur, state, 4));
        state.LIZIZ(C659610PnI.LIZ(C1913807Uv.class), new AObjectS756S0100000_52(state, 24));
        state.LIZIZ(C659610PnI.LIZ(C07VO.class), new AObjectS756S0100000_52(state, 27));
        state.LIZIZ(C659610PnI.LIZ(C1912707Uk.class), new AObjectS756S0100000_52(state, 31));
        state.LIZIZ(C659610PnI.LIZ(C1914007Ux.class), new AObjectS756S0100000_52(state, 33));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS339S0100000_52 aObjectS339S0100000_52, Object obj) {
        C07UR c07ur = (C07UR) aObjectS339S0100000_52.l0;
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C07VN.class), new AObjectS756S0100000_52(state, 39));
        state.LIZIZ(C659610PnI.LIZ(C1916707Vy.class), new AObjectS756S0100000_52(state, 41));
        state.LIZIZ(C659610PnI.LIZ(C1912607Uj.class), new AObjectS756S0100000_52(state, 43));
        state.LIZIZ(C659610PnI.LIZ(C1912507Ui.class), new AObjectS466S0200000_52(c07ur, state, 7));
        state.LIZIZ(C659610PnI.LIZ(C1913807Uv.class), new AObjectS756S0100000_52(state, 45));
        state.LIZIZ(C659610PnI.LIZ(C07VO.class), new AObjectS756S0100000_52(state, 0));
        state.LIZIZ(C659610PnI.LIZ(C1912707Uk.class), new AObjectS756S0100000_52(state, 2));
        state.LIZIZ(C659610PnI.LIZ(C1914007Ux.class), new AObjectS756S0100000_52(state, 3));
        state.LIZIZ(C659610PnI.LIZ(C1913707Uu.class), new AObjectS756S0100000_52(state, 5));
        return Unit.INSTANCE;
    }
}
