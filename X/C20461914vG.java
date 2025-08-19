package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461914vG {

    @SerializedName("notice_id")
    public String LIZ;

    @SerializedName("create_time")
    public long LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("highlight")
    public String LIZLLL;

    @SerializedName("sender_name")
    public String LJ;

    @SerializedName("is_official")
    public boolean LJFF;

    @SerializedName("effect_groups")
    public List<Integer> LJI;

    @SerializedName("born_ts_ms")
    public Long LJII;

    @SerializedName("notice_type")
    public int LJIIIIZZ;

    @SerializedName("sub_type")
    public int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20461914vG)) {
            return false;
        }
        C20461914vG c20461914vG = (C20461914vG) obj;
        return Intrinsics.areEqual(this.LIZ, c20461914vG.LIZ) && this.LIZIZ == c20461914vG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20461914vG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20461914vG.LIZLLL) && Intrinsics.areEqual(this.LJ, c20461914vG.LJ) && this.LJFF == c20461914vG.LJFF && Intrinsics.areEqual(this.LJI, c20461914vG.LJI) && Intrinsics.areEqual(this.LJII, c20461914vG.LJII) && this.LJIIIIZZ == c20461914vG.LJIIIIZZ && this.LJIIIZ == c20461914vG.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<Integer> list = this.LJI;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LJII;
        return ((((iHashCode5 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushNoticeMessage(nid=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", highlight=");
        sb.append(this.LIZLLL);
        sb.append(", senderName=");
        sb.append(this.LJ);
        sb.append(", isOfficial=");
        sb.append(this.LJFF);
        sb.append(", groups=");
        sb.append(this.LJI);
        sb.append(", bornTimeStamp=");
        sb.append(this.LJII);
        sb.append(", noticeType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", subType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZIZ() {
        return this.LJII;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final boolean LJIIJ() {
        return this.LJFF;
    }

    public static C20461914vG LIZ(C20461914vG c20461914vG) {
        String str = c20461914vG.LIZ;
        long j = c20461914vG.LIZIZ;
        String str2 = c20461914vG.LIZJ;
        String str3 = c20461914vG.LIZLLL;
        String str4 = c20461914vG.LJ;
        boolean z = c20461914vG.LJFF;
        List<Integer> list = c20461914vG.LJI;
        Long l = c20461914vG.LJII;
        int i = c20461914vG.LJIIIIZZ;
        int i2 = c20461914vG.LJIIIZ;
        c20461914vG.getClass();
        return new C20461914vG(str, j, str2, str3, str4, z, list, l, i, i2);
    }

    public C20461914vG(String str, long j, String str2, String str3, String str4, boolean z, List<Integer> list, Long l, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = list;
        this.LJII = l;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
    }
}
