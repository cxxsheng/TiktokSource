package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868580ycH {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1868580ycH)) {
            return false;
        }
        C1868580ycH c1868580ycH = (C1868580ycH) obj;
        return Intrinsics.areEqual(this.LIZ, c1868580ycH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1868580ycH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:");
        sb.append(this.LIZ);
        sb.append(",sdk:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1868580ycH(String resVersion) {
        Intrinsics.checkNotNullParameter(resVersion, "resVersion");
        this.LIZ = resVersion;
        this.LIZIZ = "0.7.7";
    }
}
