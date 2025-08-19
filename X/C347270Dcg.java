package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347270Dcg {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("lynx_url")
    public final String LIZIZ;

    @SerializedName("raw_data")
    public final String LIZJ;

    @SerializedName("load_more")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C347270Dcg)) {
            return false;
        }
        C347270Dcg c347270Dcg = (C347270Dcg) obj;
        return this.LIZ == c347270Dcg.LIZ && Intrinsics.areEqual(this.LIZIZ, c347270Dcg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c347270Dcg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c347270Dcg.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadImageRateResponseData(statusCode=");
        sb.append(this.LIZ);
        sb.append(", lynxUrl=");
        sb.append(this.LIZIZ);
        sb.append(", rawData=");
        sb.append(this.LIZJ);
        sb.append(", loadMore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C347270Dcg() {
        this(0, null, null, null);
    }

    public C347270Dcg(int i, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
