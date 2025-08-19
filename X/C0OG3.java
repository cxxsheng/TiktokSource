package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG3 {

    @SerializedName("author_id")
    public final long LIZ;

    @SerializedName("author_name")
    public final String LIZIZ;

    @SerializedName("avatar_url")
    public final String LIZJ;

    @SerializedName("browsing_title")
    public final String LIZLLL;

    @SerializedName("jump_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG3)) {
            return false;
        }
        C0OG3 c0og3 = (C0OG3) obj;
        return this.LIZ == c0og3.LIZ && Intrinsics.areEqual(this.LIZIZ, c0og3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0og3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0og3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0og3.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderWindowInfo(authorID=");
        sb.append(this.LIZ);
        sb.append(", authorName=");
        sb.append(this.LIZIZ);
        sb.append(", avatarURL=");
        sb.append(this.LIZJ);
        sb.append(", browsingTitle=");
        sb.append(this.LIZLLL);
        sb.append(", jumpURL=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C0OG3(long j, String str, String str2, String str3, String str4) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
