package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252740iaz {

    @SerializedName("launchMode")
    public final String LIZ;

    @SerializedName("referrer")
    public final String LIZIZ;

    @SerializedName("coldBoot")
    public final Boolean LIZJ;

    @SerializedName("bizLaunchMode")
    public final String LIZLLL;

    @SerializedName("finishActivity")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1252740iaz)) {
            return false;
        }
        C1252740iaz c1252740iaz = (C1252740iaz) obj;
        return Intrinsics.areEqual(this.LIZ, c1252740iaz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1252740iaz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1252740iaz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1252740iaz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1252740iaz.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1252740iaz() {
        this("", "", null, "", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{launchMode = ");
        sb.append(this.LIZ);
        sb.append(", referrer = ");
        sb.append(this.LIZIZ);
        sb.append(", coldBoot = ");
        sb.append(this.LIZJ);
        sb.append(", bizLaunchMode = ");
        sb.append(this.LIZLLL);
        sb.append(", finishActivity = ");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1252740iaz(String str, String str2, Boolean bool, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
