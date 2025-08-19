package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909650Zfc<STATE, EVENT, SIDE_EFFECT> extends AbstractC909660Zfd<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;
    public final STATE LIZJ;
    public final SIDE_EFFECT LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C909650Zfc)) {
            return false;
        }
        C909650Zfc c909650Zfc = (C909650Zfc) obj;
        return Intrinsics.areEqual(this.LIZ, c909650Zfc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909650Zfc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c909650Zfc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c909650Zfc.LIZLLL);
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

    @Override // X.AbstractC909660Zfd
    public final EVENT LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC909660Zfd
    public final STATE LIZIZ() {
        return this.LIZ;
    }

    public C909650Zfc(STATE fromState, EVENT event, STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = fromState;
        this.LIZIZ = event;
        this.LIZJ = toState;
        this.LIZLLL = side_effect;
    }
}
