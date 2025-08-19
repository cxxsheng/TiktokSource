package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909610ZfY<STATE, EVENT, SIDE_EFFECT> extends AbstractC909630Zfa<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;
    public final STATE LIZJ;
    public final SIDE_EFFECT LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909610ZfY)) {
            return false;
        }
        C909610ZfY c909610ZfY = (C909610ZfY) obj;
        return Intrinsics.areEqual(this.LIZ, c909610ZfY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909610ZfY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c909610ZfY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c909610ZfY.LIZLLL);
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

    @Override // X.AbstractC909630Zfa
    public final EVENT LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC909630Zfa
    public final STATE LIZIZ() {
        return this.LIZ;
    }

    public C909610ZfY(STATE fromState, EVENT event, STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = fromState;
        this.LIZIZ = event;
        this.LIZJ = toState;
        this.LIZLLL = side_effect;
    }
}
