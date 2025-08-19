package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717300ugH {
    public final double LIZ;
    public final String LIZIZ;

    public C1717300ugH() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717300ugH)) {
            return false;
        }
        C1717300ugH c1717300ugH = (C1717300ugH) obj;
        return Double.compare(this.LIZ, c1717300ugH.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c1717300ugH.LIZIZ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(percent=");
        sb.append(this.LIZ);
        sb.append(", localMsgId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1717300ugH(String str, int i) {
        this(0.0d, (i & 2) != 0 ? "" : str);
    }

    public static C1717300ugH LIZ(C1717300ugH c1717300ugH, double d) {
        String str = c1717300ugH.LIZIZ;
        c1717300ugH.getClass();
        return new C1717300ugH(d, str);
    }

    public C1717300ugH(double d, String str) {
        this.LIZ = d;
        this.LIZIZ = str;
    }
}
