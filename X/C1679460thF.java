package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679460thF {

    @SerializedName("UserId")
    public long LIZ;

    @SerializedName("ItemId")
    public long LIZIZ;

    @SerializedName("ItemType")
    public int LIZJ;

    @SerializedName("PlayTime")
    public long LIZLLL;

    @SerializedName("Cover")
    public String LJ;

    @SerializedName("FromDeviceId")
    public long LJFF;

    @SerializedName("FromDeviceType")
    public int LJI;

    @SerializedName("RecordType")
    public int LJII;

    @SerializedName("EnterFrom")
    public int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1679460thF)) {
            return false;
        }
        C1679460thF c1679460thF = (C1679460thF) obj;
        return this.LIZ == c1679460thF.LIZ && this.LIZIZ == c1679460thF.LIZIZ && this.LIZJ == c1679460thF.LIZJ && this.LIZLLL == c1679460thF.LIZLLL && Intrinsics.areEqual(this.LJ, c1679460thF.LJ) && this.LJFF == c1679460thF.LJFF && this.LJI == c1679460thF.LJI && this.LJII == c1679460thF.LJII && this.LJIIIIZZ == c1679460thF.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.LJ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j4 = this.LJFF;
        return ((((((((i3 + iHashCode) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiDeviceResumeSimpleItemInfo(UserId=");
        sb.append(this.LIZ);
        sb.append(", ItemId=");
        sb.append(this.LIZIZ);
        sb.append(", ItemType=");
        sb.append(this.LIZJ);
        sb.append(", PlayTime=");
        sb.append(this.LIZLLL);
        sb.append(", Cover=");
        sb.append(this.LJ);
        sb.append(", FromDeviceId=");
        sb.append(this.LJFF);
        sb.append(", FromDeviceType=");
        sb.append(this.LJI);
        sb.append(", RecordType=");
        sb.append(this.LJII);
        sb.append(", enterFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final C1679440thD LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C1679440thD(1, aweme, this.LIZLLL, null, null, null, 0L, null, null, null);
    }

    public C1679460thF(long j, long j2, int i, long j3, String str, long j4, int i2, int i3, int i4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = j3;
        this.LJ = str;
        this.LJFF = j4;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
    }
}
