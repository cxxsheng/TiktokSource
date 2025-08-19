package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VA1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VA1 {

    @SerializedName("avatar")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("sec_uid")
    public final String LIZJ;

    @SerializedName("last_login_time")
    public final String LIZLLL;
    public boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VA1)) {
            return false;
        }
        C0VA1 c0va1 = (C0VA1) obj;
        return Intrinsics.areEqual(this.LIZ, c0va1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0va1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0va1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0va1.LIZLLL) && this.LJ == c0va1.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwiceAccountInfo(avatar=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", secUid=");
        sb.append(this.LIZJ);
        sb.append(", lastLoginTime=");
        sb.append(this.LIZLLL);
        sb.append(", isSelected=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0VA1() {
        this("", "", "", "", false);
    }

    public C0VA1(String str, String str2, String str3, String str4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
    }
}
