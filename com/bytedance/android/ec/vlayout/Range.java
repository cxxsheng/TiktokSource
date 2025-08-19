package com.bytedance.android.ec.vlayout;

import java.lang.Comparable;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class Range<T extends Comparable<? super T>> {
    public final T LIZ;
    public final T LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ, this.LIZIZ);
    }

    public final String toString() {
        return String.format("[%s, %s]", this.LIZ, this.LIZIZ);
    }

    public final boolean LIZ(T t2) {
        boolean z;
        boolean z2;
        if (t2 != null) {
            if (t2.compareTo(this.LIZ) >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (t2.compareTo(this.LIZIZ) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("value must not be null");
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        if (!this.LIZ.equals(range.LIZ) || !this.LIZIZ.equals(range.LIZIZ)) {
            return false;
        }
        return true;
    }

    public Range(T t2, T t3) {
        if (t2 != null) {
            if (t3 != null) {
                this.LIZ = t2;
                this.LIZIZ = t3;
                if (t2.compareTo(t3) <= 0) {
                    return;
                } else {
                    throw new IllegalArgumentException("lower must be less than or equal to upper");
                }
            }
            throw new IllegalArgumentException("upper must not be null");
        }
        throw new IllegalArgumentException("lower must not be null");
    }
}
