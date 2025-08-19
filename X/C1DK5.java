package X;

import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DK5, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DK5 {
    public final StateMachine<C1DKH, C1DK7, C1DKB> LIZ;
    public final C1DKF LIZIZ;

    public C1DK5(C1DKF stateListener, C1DHT logger) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZIZ = stateListener;
        C909770Zfo c909770Zfo = StateMachine.LIZJ;
        ALambdaS520S0200000_48 aLambdaS520S0200000_48 = new ALambdaS520S0200000_48(this, logger, 125);
        c909770Zfo.getClass();
        this.LIZ = C909770Zfo.LIZ(aLambdaS520S0200000_48);
    }
}
