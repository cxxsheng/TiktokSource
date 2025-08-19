package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770760U5f {

    @SerializedName("authorizationInfo")
    public final String LIZ;

    @SerializedName("authorizationUIIcon2x")
    public final String LIZIZ;

    @SerializedName("authorizationUIIcon3x")
    public final String LIZJ;

    @SerializedName("tmplListUIIcon2x")
    public final String LIZLLL;

    @SerializedName("tmplListUIIcon3x")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C770760U5f)) {
            return false;
        }
        C770760U5f c770760U5f = (C770760U5f) obj;
        return Intrinsics.areEqual(this.LIZ, c770760U5f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c770760U5f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c770760U5f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c770760U5f.LIZLLL) && Intrinsics.areEqual(this.LJ, c770760U5f.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActorSettingData(authorizationInfo=");
        sb.append(this.LIZ);
        sb.append(", authorizationUIIcon2x=");
        sb.append(this.LIZIZ);
        sb.append(", authorizationUIIcon3x=");
        sb.append(this.LIZJ);
        sb.append(", tmplListUIIcon2x=");
        sb.append(this.LIZLLL);
        sb.append(", tmplListUIIcon3x=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public C770760U5f() {
        this(null, null, null, null, null);
    }

    public C770760U5f(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
