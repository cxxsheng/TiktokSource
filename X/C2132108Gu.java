package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132108Gu {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C505620JlV LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2132108Gu)) {
            return false;
        }
        C2132108Gu c2132108Gu = (C2132108Gu) obj;
        return this.LIZ == c2132108Gu.LIZ && Intrinsics.areEqual(this.LIZIZ, c2132108Gu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2132108Gu.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C505620JlV c505620JlV = this.LIZJ;
        return iHashCode + (c505620JlV != null ? c505620JlV.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XtGetShareIdResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C505620JlV LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2132108Gu() {
        this(-1, null, null);
    }

    public C2132108Gu(int i, String str, C505620JlV c505620JlV) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c505620JlV;
    }
}
