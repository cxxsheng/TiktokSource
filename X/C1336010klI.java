package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336010klI {

    @SerializedName("app_name")
    public final String LIZ;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final String LIZIZ;

    @SerializedName("app_permission")
    public final C433320GsB LIZJ;

    @SerializedName("privacy_policy")
    public final C433320GsB LIZLLL;

    @SerializedName("app_function")
    public final C433320GsB LJ;

    @SerializedName("app_developer")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1336010klI)) {
            return false;
        }
        C1336010klI c1336010klI = (C1336010klI) obj;
        return Intrinsics.areEqual(this.LIZ, c1336010klI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1336010klI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1336010klI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1336010klI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1336010klI.LJ) && Intrinsics.areEqual(this.LJFF, c1336010klI.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C433320GsB c433320GsB = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c433320GsB == null ? 0 : c433320GsB.hashCode())) * 31;
        C433320GsB c433320GsB2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c433320GsB2 == null ? 0 : c433320GsB2.hashCode())) * 31;
        C433320GsB c433320GsB3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c433320GsB3 == null ? 0 : c433320GsB3.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadCompliance(appName=");
        sb.append(this.LIZ);
        sb.append(", appVersion=");
        sb.append(this.LIZIZ);
        sb.append(", appPermission=");
        sb.append(this.LIZJ);
        sb.append(", privacyPolicy=");
        sb.append(this.LIZLLL);
        sb.append(", appFunction=");
        sb.append(this.LJ);
        sb.append(", appDeveloper=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final C433320GsB LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C433320GsB LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final C433320GsB LJFF() {
        return this.LIZLLL;
    }

    public C1336010klI() {
        this(null, null, null, null, null, null);
    }

    public C1336010klI(String str, String str2, C433320GsB c433320GsB, C433320GsB c433320GsB2, C433320GsB c433320GsB3, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c433320GsB;
        this.LIZLLL = c433320GsB2;
        this.LJ = c433320GsB3;
        this.LJFF = str3;
    }
}
