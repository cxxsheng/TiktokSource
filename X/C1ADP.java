package X;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.1ADP, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1ADP {
    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        if (this instanceof C1ADR) {
            return "MultiLoad";
        }
        if (this instanceof C1ADM) {
            return "Normal";
        }
        if (this instanceof C1ADQ) {
            return "Cache";
        }
        if (this instanceof C1ADT) {
            return "Preload";
        }
        if (this instanceof C1ADN) {
            return "Refresh";
        }
        if (this instanceof C1ADS) {
            return "Retry";
        }
        throw new NoWhenBranchMatchedException();
    }
}
