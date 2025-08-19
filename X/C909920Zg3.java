package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909920Zg3<STATE, SIDE_EFFECT> {
    public final STATE LIZ;
    public final SIDE_EFFECT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909920Zg3)) {
            return false;
        }
        C909920Zg3 c909920Zg3 = (C909920Zg3) obj;
        return Intrinsics.areEqual(this.LIZ, c909920Zg3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909920Zg3.LIZIZ);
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
    public C909920Zg3(AbstractC1456370ntQ toState, AbstractC1458910nxW abstractC1458910nxW) {
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = toState;
        this.LIZIZ = abstractC1458910nxW;
    }
}
