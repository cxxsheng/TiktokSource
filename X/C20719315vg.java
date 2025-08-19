package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20719315vg {

    @SerializedName("share_from_uid")
    public final long LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZIZ;

    @SerializedName("anchor_id")
    public final long LIZJ;

    @SerializedName("play_share_id")
    public final String LIZLLL;

    @SerializedName("play_id")
    public final String LJ;

    @SerializedName("share_coupon_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20719315vg)) {
            return false;
        }
        C20719315vg c20719315vg = (C20719315vg) obj;
        return this.LIZ == c20719315vg.LIZ && Intrinsics.areEqual(this.LIZIZ, c20719315vg.LIZIZ) && this.LIZJ == c20719315vg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20719315vg.LIZLLL) && Intrinsics.areEqual(this.LJ, c20719315vg.LJ) && Intrinsics.areEqual(this.LJFF, c20719315vg.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareRefluxInfo(shareFromUid=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZJ);
        sb.append(", playShareId=");
        sb.append(this.LIZLLL);
        sb.append(", playId=");
        sb.append(this.LJ);
        sb.append(", shareCouponId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C20719315vg() {
        this(0L, 1, 0L, null, null, null);
    }

    public C20719315vg(long j, Integer num, long j2, String str, String str2, String str3) {
        this.LIZ = j;
        this.LIZIZ = num;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
