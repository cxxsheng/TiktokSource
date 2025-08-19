package X;

import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Inf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2398201Inf {
    public final InterfaceC2398221Inh LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public long LIZLLL;
    public long LJ;
    public final StateMachine<AbstractC2398151Ina, AbstractC1470980oGz, AbstractC2398211Ing> LJFF;

    public final void LIZ(AbstractC1470980oGz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJFF.transition(event, null);
    }

    public C2398201Inf(C1470020oFR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LJFF = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 15));
    }
}
