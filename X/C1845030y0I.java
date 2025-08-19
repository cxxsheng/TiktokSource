package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845030y0I {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("conv_type")
    public final int LIZ;

    @SerializedName("sec_uid")
    public final String LIZIZ;

    @SerializedName("uid")
    public final String LIZJ;

    @SerializedName("conv_id")
    public final String LIZLLL;

    @SerializedName("biz_type")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1845030y0I)) {
            return false;
        }
        C1845030y0I c1845030y0I = (C1845030y0I) obj;
        return this.LIZ == c1845030y0I.LIZ && Intrinsics.areEqual(this.LIZIZ, c1845030y0I.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1845030y0I.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1845030y0I.LIZLLL) && this.LJ == c1845030y0I.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMShareContactInfo(conv_type=");
        sb.append(this.LIZ);
        sb.append(", sec_uid=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(", conv_id=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1845030y0I() {
        this(1, null, null, null, 0);
    }

    public final C1082790eAs LJFF() {
        return new C1082790eAs(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public C1845030y0I(int i, String str, String str2, String str3, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
    }
}
