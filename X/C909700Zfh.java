package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909700Zfh<STATE, SIDE_EFFECT> {
    public final STATE LIZ;
    public final SIDE_EFFECT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909700Zfh)) {
            return false;
        }
        C909700Zfh c909700Zfh = (C909700Zfh) obj;
        return Intrinsics.areEqual(this.LIZ, c909700Zfh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909700Zfh.LIZIZ);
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

    /* JADX WARN: Multi-variable type inference failed */
    public C909700Zfh(C2236651CZg toState, C2237591CbC c2237591CbC) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = toState;
        this.LIZIZ = c2237591CbC;
    }
}
