package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736190SnW {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int[] LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736190SnW)) {
            return false;
        }
        C736190SnW c736190SnW = (C736190SnW) obj;
        return this.LIZ == c736190SnW.LIZ && this.LIZIZ == c736190SnW.LIZIZ && this.LIZJ == c736190SnW.LIZJ && Intrinsics.areEqual(this.LIZLLL, c736190SnW.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Arrays.hashCode(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UsedSizeInfo(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", screenOffsetWidth=");
        sb.append(this.LIZJ);
        sb.append(", location=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C736190SnW(int i, int i2, int i3, int[] location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = location;
    }
}
