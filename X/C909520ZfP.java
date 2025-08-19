package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909520ZfP<STATE, SIDE_EFFECT> {
    public final STATE LIZ;
    public final SIDE_EFFECT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909520ZfP)) {
            return false;
        }
        C909520ZfP c909520ZfP = (C909520ZfP) obj;
        return Intrinsics.areEqual(this.LIZ, c909520ZfP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909520ZfP.LIZIZ);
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

    public C909520ZfP(STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = toState;
        this.LIZIZ = side_effect;
    }
}
