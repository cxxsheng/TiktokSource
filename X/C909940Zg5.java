package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909940Zg5<STATE, EVENT, SIDE_EFFECT> extends AbstractC909960Zg7<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;
    public final STATE LIZJ;
    public final SIDE_EFFECT LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909940Zg5)) {
            return false;
        }
        C909940Zg5 c909940Zg5 = (C909940Zg5) obj;
        return Intrinsics.areEqual(this.LIZ, c909940Zg5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909940Zg5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c909940Zg5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c909940Zg5.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        SIDE_EFFECT side_effect = this.LIZLLL;
        return iHashCode + (side_effect == null ? 0 : side_effect.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Valid(fromState=");
        sb.append(this.LIZ);
        sb.append(", event=");
        sb.append(this.LIZIZ);
        sb.append(", toState=");
        sb.append(this.LIZJ);
        sb.append(", sideEffect=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C909940Zg5(Object fromState, AbstractC1459050nxk event, Object toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = fromState;
        this.LIZIZ = event;
        this.LIZJ = toState;
        this.LIZLLL = obj;
    }
}
