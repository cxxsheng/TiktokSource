package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909760Zfn<STATE, EVENT, SIDE_EFFECT> extends AbstractC909790Zfq<STATE, EVENT, SIDE_EFFECT> {
    public final STATE LIZ;
    public final EVENT LIZIZ;
    public final STATE LIZJ;
    public final SIDE_EFFECT LIZLLL;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        STATE state = this.LIZ;
        int iHashCode4 = 0;
        if (state != null) {
            iHashCode = state.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        EVENT event = this.LIZIZ;
        if (event != null) {
            iHashCode2 = event.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        STATE state2 = this.LIZJ;
        if (state2 != null) {
            iHashCode3 = state2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        SIDE_EFFECT side_effect = this.LIZLLL;
        if (side_effect != null) {
            iHashCode4 = side_effect.hashCode();
        }
        return i3 + iHashCode4;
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
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C909760Zfn) {
                C909760Zfn c909760Zfn = (C909760Zfn) obj;
                if (Intrinsics.areEqual(this.LIZ, c909760Zfn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c909760Zfn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c909760Zfn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c909760Zfn.LIZLLL)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public C909760Zfn(STATE fromState, EVENT event, STATE toState, SIDE_EFFECT side_effect) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(toState, "toState");
        this.LIZ = fromState;
        this.LIZIZ = event;
        this.LIZJ = toState;
        this.LIZLLL = side_effect;
    }
}
