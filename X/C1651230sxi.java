package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651230sxi {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1651230sxi)) {
            return false;
        }
        C1651230sxi c1651230sxi = (C1651230sxi) obj;
        return Intrinsics.areEqual(this.LIZ, c1651230sxi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1651230sxi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1651230sxi.LIZJ);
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
        sb.append("AssetMD5Model(md5=");
        sb.append(this.LIZ);
        sb.append(", h265Md5=");
        sb.append(this.LIZIZ);
        sb.append(", superH265Md5=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1651230sxi() {
        this(null, null, null);
    }

    public C1651230sxi(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
