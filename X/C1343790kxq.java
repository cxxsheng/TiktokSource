package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343790kxq {

    @SerializedName("c_uid")
    public final Long LIZ;

    @SerializedName("c_name")
    public final String LIZIZ;

    @SerializedName("d_uid")
    public final Long LIZJ;

    @SerializedName("d_name")
    public final String LIZLLL;

    @SerializedName("inner_user")
    public final Boolean LJ;

    @SerializedName("author")
    public final User LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1343790kxq)) {
            return false;
        }
        C1343790kxq c1343790kxq = (C1343790kxq) obj;
        return Intrinsics.areEqual(this.LIZ, c1343790kxq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1343790kxq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1343790kxq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1343790kxq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1343790kxq.LJ) && Intrinsics.areEqual(this.LJFF, c1343790kxq.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        User user = this.LJFF;
        return iHashCode5 + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateAuthorStruct(c_uid=");
        sb.append(this.LIZ);
        sb.append(", c_name=");
        sb.append(this.LIZIZ);
        sb.append(", d_uid=");
        sb.append(this.LIZJ);
        sb.append(", d_name=");
        sb.append(this.LIZLLL);
        sb.append(", inner_user=");
        sb.append(this.LJ);
        sb.append(", author=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C1343790kxq() {
        this(-1L, "", -1L, "", Boolean.FALSE, null);
    }

    public C1343790kxq(Long l, String str, Long l2, String str2, Boolean bool, User user) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
        this.LIZLLL = str2;
        this.LJ = bool;
        this.LJFF = user;
    }
}
