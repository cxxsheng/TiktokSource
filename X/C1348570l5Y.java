package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348570l5Y {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1348570l5Y)) {
            return false;
        }
        C1348570l5Y c1348570l5Y = (C1348570l5Y) obj;
        return Intrinsics.areEqual(this.LIZ, c1348570l5Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1348570l5Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1348570l5Y.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogDownloadMVDetailParams(mediaType=");
        sb.append(this.LIZ);
        sb.append(", mvMetaSongId=");
        sb.append(this.LIZIZ);
        sb.append(", mvId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1348570l5Y() {
        this(null, null, null);
    }

    public C1348570l5Y(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
