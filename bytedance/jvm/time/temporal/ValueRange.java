package bytedance.jvm.time.temporal;

import X.InterfaceC2375211Hrg;
import bytedance.jvm.time.DateTimeException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes49.dex */
public final class ValueRange implements Serializable {
    public static final long serialVersionUID = -7317881728594519368L;
    public final long maxLargest;
    public final long maxSmallest;
    public final long minLargest;
    public final long minSmallest;

    public long getLargestMinimum() {
        return this.minLargest;
    }

    public long getMaximum() {
        return this.maxLargest;
    }

    public long getMinimum() {
        return this.minSmallest;
    }

    public long getSmallestMaximum() {
        return this.maxSmallest;
    }

    public boolean isFixed() {
        if (this.minSmallest == this.minLargest && this.maxSmallest == this.maxLargest) {
            return true;
        }
        return false;
    }

    public boolean isIntValue() {
        if (getMinimum() >= -2147483648L && getMaximum() <= 2147483647L) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j = this.minSmallest;
        long j2 = this.minLargest;
        long j3 = j + (j2 << 16) + (j2 >> 48);
        long j4 = this.maxSmallest;
        long j5 = j3 + (j4 << 32) + (j4 >> 32);
        long j6 = this.maxLargest;
        long j7 = j5 + (j6 << 48) + (j6 >> 16);
        return (int) (j7 ^ (j7 >>> 32));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.minSmallest);
        if (this.minSmallest != this.minLargest) {
            sb.append('/');
            sb.append(this.minLargest);
        }
        sb.append(" - ");
        sb.append(this.maxSmallest);
        if (this.maxSmallest != this.maxLargest) {
            sb.append('/');
            sb.append(this.maxLargest);
        }
        return sb.toString();
    }

    public boolean isValidIntValue(long j) {
        if (isIntValue() && isValidValue(j)) {
            return true;
        }
        return false;
    }

    public boolean isValidValue(long j) {
        if (j >= getMinimum() && j <= getMaximum()) {
            return true;
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j = this.minSmallest;
        long j2 = this.minLargest;
        if (j <= j2) {
            long j3 = this.maxSmallest;
            long j4 = this.maxLargest;
            if (j3 <= j4) {
                if (j2 <= j4) {
                    return;
                } else {
                    throw new InvalidObjectException("Minimum value must be less than maximum value");
                }
            }
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ValueRange)) {
            return false;
        }
        ValueRange valueRange = (ValueRange) obj;
        if (this.minSmallest == valueRange.minSmallest && this.minLargest == valueRange.minLargest && this.maxSmallest == valueRange.maxSmallest && this.maxLargest == valueRange.maxLargest) {
            return true;
        }
        return false;
    }

    public static ValueRange of(long j, long j2) {
        if (j <= j2) {
            return new ValueRange(j, j, j2, j2);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public int checkValidIntValue(long j, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (isValidIntValue(j)) {
            return (int) j;
        }
        throw new DateTimeException(LIZ(interfaceC2375211Hrg, j));
    }

    public long checkValidValue(long j, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (isValidValue(j)) {
            return j;
        }
        throw new DateTimeException(LIZ(interfaceC2375211Hrg, j));
    }

    public final String LIZ(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value for ");
            sb.append(interfaceC2375211Hrg);
            sb.append(" (valid values ");
            sb.append(this);
            sb.append("): ");
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid value (valid values ");
        sb2.append(this);
        sb2.append("): ");
        sb2.append(j);
        return StringBuilderCache.release(sb2);
    }

    public static ValueRange of(long j, long j2, long j3) {
        return of(j, j, j2, j3);
    }

    public ValueRange(long j, long j2, long j3, long j4) {
        this.minSmallest = j;
        this.minLargest = j2;
        this.maxSmallest = j3;
        this.maxLargest = j4;
    }

    public static ValueRange of(long j, long j2, long j3, long j4) {
        if (j <= j2) {
            if (j3 <= j4) {
                if (j2 <= j4) {
                    return new ValueRange(j, j2, j3, j4);
                }
                throw new IllegalArgumentException("Minimum value must be less than maximum value");
            }
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
    }
}
