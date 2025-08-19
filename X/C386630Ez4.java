package X;

import androidx.compose.animation.EnterExitState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ez4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386630Ez4<S> implements InterfaceC386700EzB<S> {
    public final S LIZ;
    public final S LIZIZ;

    @Override // X.InterfaceC386700EzB
    public final S LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC386700EzB
    public final S LIZJ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode;
        S s = this.LIZ;
        int iHashCode2 = 0;
        if (s != null) {
            iHashCode = s.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        S s2 = this.LIZIZ;
        if (s2 != null) {
            iHashCode2 = s2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof InterfaceC386700EzB) {
            InterfaceC386700EzB interfaceC386700EzB = (InterfaceC386700EzB) obj;
            if (Intrinsics.areEqual(this.LIZ, interfaceC386700EzB.LIZ()) && Intrinsics.areEqual(this.LIZIZ, interfaceC386700EzB.LIZJ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C386630Ez4(S s, S s2) {
        this.LIZ = s;
        this.LIZIZ = s2;
    }

    @Override // X.InterfaceC386700EzB
    public final boolean LIZIZ(EnterExitState enterExitState, EnterExitState enterExitState2) {
        if (Intrinsics.areEqual(enterExitState, LIZ()) && Intrinsics.areEqual(enterExitState2, LIZJ())) {
            return true;
        }
        return false;
    }
}
