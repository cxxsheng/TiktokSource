package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192199101a {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("background_url")
    public final String LIZIZ;

    @SerializedName("btn_enable")
    public final boolean LIZJ;

    @SerializedName("btn_text")
    public final String LIZLLL;

    @SerializedName("btn_schema")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192199101a)) {
            return false;
        }
        C192199101a c192199101a = (C192199101a) obj;
        return this.LIZ == c192199101a.LIZ && Intrinsics.areEqual(this.LIZIZ, c192199101a.LIZIZ) && this.LIZJ == c192199101a.LIZJ && Intrinsics.areEqual(this.LIZLLL, c192199101a.LIZLLL) && Intrinsics.areEqual(this.LJ, c192199101a.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SidebarRevisitConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", btnEnable=");
        sb.append(this.LIZJ);
        sb.append(", btnText=");
        sb.append(this.LIZLLL);
        sb.append(", btnSchema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C192199101a(boolean z, String str, boolean z2, String str2, String str3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
