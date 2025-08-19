package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418401dD {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("id")
    public final Long LIZIZ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final String LIZJ;

    @SerializedName("comment_user_name")
    public final String LIZLLL;

    @SerializedName("comment_user_avatar")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418401dD)) {
            return false;
        }
        C418401dD c418401dD = (C418401dD) obj;
        return Intrinsics.areEqual(this.LIZ, c418401dD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418401dD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c418401dD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418401dD.LIZLLL) && Intrinsics.areEqual(this.LJ, c418401dD.LJ) && Intrinsics.areEqual(this.LJFF, c418401dD.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Comment(mediaType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", comment=");
        sb.append(this.LIZJ);
        sb.append(", commentUserName=");
        sb.append(this.LIZLLL);
        sb.append(", commentUserAvatar=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C418401dD() {
        this(null, null, null, null, null, null);
    }

    public C418401dD(Integer num, Long l, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
