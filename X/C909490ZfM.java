package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909490ZfM<STATE, EVENT, SIDE_EFFECT> extends AbstractC909510ZfO<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;
    public final STATE LIZJ;
    public final SIDE_EFFECT LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909490ZfM)) {
            return false;
        }
        C909490ZfM c909490ZfM = (C909490ZfM) obj;
        return Intrinsics.areEqual(this.LIZ, c909490ZfM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909490ZfM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c909490ZfM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c909490ZfM.LIZLLL);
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

    public C909490ZfM(STATE fromState, EVENT event, STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = fromState;
        this.LIZIZ = event;
        this.LIZJ = toState;
        this.LIZLLL = side_effect;
    }
}
