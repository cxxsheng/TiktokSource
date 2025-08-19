package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565860qk1 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("bid")
    public final String LIZIZ;

    @SerializedName("channel")
    public final String LIZJ;

    @SerializedName("bundle")
    public final String LIZLLL;

    @SerializedName("decode")
    public final boolean LJ;

    @SerializedName("pre_code_cache")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1565860qk1)) {
            return false;
        }
        C1565860qk1 c1565860qk1 = (C1565860qk1) obj;
        return this.LIZ == c1565860qk1.LIZ && Intrinsics.areEqual(this.LIZIZ, c1565860qk1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1565860qk1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1565860qk1.LIZLLL) && this.LJ == c1565860qk1.LJ && this.LJFF == c1565860qk1.LJFF;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdLynxTemplatePreloadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", bid=");
        sb.append(this.LIZIZ);
        sb.append(", channel=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(", decode=");
        sb.append(this.LJ);
        sb.append(", preCodeCache=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public C1565860qk1() {
        this(false, "default_bid", "", "", false, false);
    }

    public C1565860qk1(boolean z, String str, String str2, String str3, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
