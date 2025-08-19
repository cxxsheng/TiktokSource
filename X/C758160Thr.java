package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Thr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758160Thr {

    @SerializedName("public")
    public final String LIZ;

    @SerializedName("friend")
    public final String LIZIZ;

    @SerializedName("close_friend")
    public final String LIZJ;

    @SerializedName("part_see")
    public final String LIZLLL;

    @SerializedName("private")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758160Thr)) {
            return false;
        }
        C758160Thr c758160Thr = (C758160Thr) obj;
        return Intrinsics.areEqual(this.LIZ, c758160Thr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c758160Thr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c758160Thr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c758160Thr.LIZLLL) && Intrinsics.areEqual(this.LJ, c758160Thr.LJ);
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
        sb.append("PrivacyTextConfig(public=");
        sb.append(this.LIZ);
        sb.append(", friend=");
        sb.append(this.LIZIZ);
        sb.append(", closeFriend=");
        sb.append(this.LIZJ);
        sb.append(", partSee=");
        sb.append(this.LIZLLL);
        sb.append(", private=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C758160Thr() {
        this("公开可见", "朋友可见", "密友可见", "部分可见", "仅自己可见");
    }

    public C758160Thr(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
