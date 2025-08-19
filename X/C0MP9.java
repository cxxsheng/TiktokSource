package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MP9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP9 {

    @SerializedName("item_id")
    public final long LIZ;

    @SerializedName("show_status")
    public final int LIZIZ;

    @SerializedName("status")
    public final int LIZJ;

    @SerializedName("chapter_node_index")
    public final int LIZLLL;

    @SerializedName("modified_chapter_title")
    public final String LJ;

    @SerializedName("modified_chapter_desc")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MP9)) {
            return false;
        }
        C0MP9 c0mp9 = (C0MP9) obj;
        return this.LIZ == c0mp9.LIZ && this.LIZIZ == c0mp9.LIZIZ && this.LIZJ == c0mp9.LIZJ && this.LIZLLL == c0mp9.LIZLLL && Intrinsics.areEqual(this.LJ, c0mp9.LJ) && Intrinsics.areEqual(this.LJFF, c0mp9.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterInfoRes(itemId=");
        sb.append(this.LIZ);
        sb.append(", showStatus=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", index=");
        sb.append(this.LIZLLL);
        sb.append(", modifiedTitle=");
        sb.append(this.LJ);
        sb.append(", modifiedDesc=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C0MP9() {
        this(0L, 1, -1, -1, null, null);
    }

    public C0MP9(long j, int i, int i2, int i3, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str;
        this.LJFF = str2;
    }
}
