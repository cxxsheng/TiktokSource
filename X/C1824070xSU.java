package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.manager.xr.StateMachine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824070xSU extends AbstractC1824190xSg implements InterfaceC1824210xSi {
    @Override // X.InterfaceC1824210xSi
    public final void LIZ(StateMachine lastState, StateMachine currentState) {
        Intrinsics.checkNotNullParameter(lastState, "lastState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StateMachine stateMachine = StateMachine.VIDEO_AND_AUDIO;
        if (lastState == stateMachine) {
            this.LIZ = (this.LIZ + jElapsedRealtime) - this.LIZIZ;
        }
        if (currentState == stateMachine) {
            this.LIZIZ = jElapsedRealtime;
        }
    }
}
