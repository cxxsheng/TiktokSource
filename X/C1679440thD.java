package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679440thD {

    @SerializedName("enter_from")
    public int LIZ;

    @SerializedName("aweme")
    public Aweme LIZIZ;

    @SerializedName("play_progress")
    public long LIZJ;

    @SerializedName("to_client")
    public Integer LIZLLL;

    @SerializedName("from_client")
    public Integer LJ;

    @SerializedName("record_type")
    public Integer LJFF;

    @SerializedName("create_time")
    public long LJI;

    @SerializedName("from_device_id")
    public Long LJII;

    @SerializedName("live_continue")
    public Integer LJIIIIZZ;

    @SerializedName("room_schema")
    public String LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public C1679460thF LJIIL;
    public String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1679440thD)) {
            return false;
        }
        C1679440thD c1679440thD = (C1679440thD) obj;
        return this.LIZ == c1679440thD.LIZ && Intrinsics.areEqual(this.LIZIZ, c1679440thD.LIZIZ) && this.LIZJ == c1679440thD.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1679440thD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1679440thD.LJ) && Intrinsics.areEqual(this.LJFF, c1679440thD.LJFF) && this.LJI == c1679440thD.LJI && Intrinsics.areEqual(this.LJII, c1679440thD.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1679440thD.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1679440thD.LJIIIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = aweme == null ? 0 : aweme.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (i2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode4 = num3 == null ? 0 : num3.hashCode();
        long j2 = this.LJI;
        int i3 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l = this.LJII;
        int iHashCode5 = (i3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num4 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.LJIIIZ;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeviceResumeItemInfo(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", playProgress=");
        sb.append(this.LIZJ);
        sb.append(", toClient=");
        sb.append(this.LIZLLL);
        sb.append(", fromClient=");
        sb.append(this.LJ);
        sb.append(", recordType=");
        sb.append(this.LJFF);
        sb.append(", createTime=");
        sb.append(this.LJI);
        sb.append(", fromDeviceId=");
        sb.append(this.LJII);
        sb.append(", liveContinue=");
        sb.append(this.LJIIIIZZ);
        sb.append(", roomSchema=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Long LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public C1679440thD() {
        this(1, null, 0L, null, null, null, 0L, null, null, null);
    }

    public final int LIZ() {
        C1679460thF c1679460thF = this.LJIIL;
        if (c1679460thF != null) {
            return c1679460thF.LIZIZ();
        }
        Integer num = this.LJ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean LJIIIIZZ() {
        C1679460thF c1679460thF = this.LJIIL;
        if (c1679460thF != null) {
            if (c1679460thF.LJFF() == 2) {
                return true;
            }
            return false;
        }
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJIIJ(String str) {
        this.LJIIIZ = str;
    }

    public C1679440thD(int i, Aweme aweme, long j, Integer num, Integer num2, Integer num3, long j2, Long l, Integer num4, String str) {
        this.LIZ = i;
        this.LIZIZ = aweme;
        this.LIZJ = j;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = j2;
        this.LJII = l;
        this.LJIIIIZZ = num4;
        this.LJIIIZ = str;
    }
}
