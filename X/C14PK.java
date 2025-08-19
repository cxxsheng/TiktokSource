package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PK, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PK {

    @SerializedName("app_scheme")
    public final String LIZ;

    @SerializedName("download_page_url")
    public final String LIZIZ;

    @SerializedName("exit_interval")
    public final int LIZJ;

    @SerializedName("show_count")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PK)) {
            return false;
        }
        C14PK c14pk = (C14PK) obj;
        return Intrinsics.areEqual(this.LIZ, c14pk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pk.LIZIZ) && this.LIZJ == c14pk.LIZJ && this.LIZLLL == c14pk.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLandingDsBannerConfig(appScheme=");
        sb.append(this.LIZ);
        sb.append(", downloadPageUrl=");
        sb.append(this.LIZIZ);
        sb.append(", exitInterval=");
        sb.append(this.LIZJ);
        sb.append(", showCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C14PK() {
        this("", "", 0, 0);
    }

    public C14PK(String str, String str2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
