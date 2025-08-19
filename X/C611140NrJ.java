package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611140NrJ {

    @SerializedName("detail_prefix")
    public final String LIZ;

    @SerializedName("detail_desc")
    public final String LIZIZ;

    @SerializedName("detail_suffix")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611140NrJ)) {
            return false;
        }
        C611140NrJ c611140NrJ = (C611140NrJ) obj;
        return Intrinsics.areEqual(this.LIZ, c611140NrJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611140NrJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c611140NrJ.LIZJ);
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
        sb.append("WindowCouponCollectDesc(detailPrefix=");
        sb.append(this.LIZ);
        sb.append(", detailDesc=");
        sb.append(this.LIZIZ);
        sb.append(", detailSuffix=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C611140NrJ() {
        this(null, null, null);
    }

    public C611140NrJ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
