package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965930b8O {
    public final Long LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965930b8O)) {
            return false;
        }
        C965930b8O c965930b8O = (C965930b8O) obj;
        return Intrinsics.areEqual(this.LIZ, c965930b8O.LIZ) && this.LIZIZ == c965930b8O.LIZIZ && this.LIZJ == c965930b8O.LIZJ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        return ((((l == null ? 0 : l.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeCallRecord(lastCallTimeStamp=");
        sb.append(this.LIZ);
        sb.append(", callTimes=");
        sb.append(this.LIZIZ);
        sb.append(", callFreqTimes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965930b8O(Long l, int i, int i2) {
        this.LIZ = l;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
