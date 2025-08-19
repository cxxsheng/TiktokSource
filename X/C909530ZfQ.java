package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909530ZfQ<STATE, SIDE_EFFECT> {
    public final STATE LIZ;
    public final SIDE_EFFECT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909530ZfQ)) {
            return false;
        }
        C909530ZfQ c909530ZfQ = (C909530ZfQ) obj;
        return Intrinsics.areEqual(this.LIZ, c909530ZfQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909530ZfQ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SIDE_EFFECT side_effect = this.LIZIZ;
        return iHashCode + (side_effect == null ? 0 : side_effect.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionTo(toState=");
        sb.append(this.LIZ);
        sb.append(", sideEffect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C909530ZfQ(STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = toState;
        this.LIZIZ = side_effect;
    }
}
