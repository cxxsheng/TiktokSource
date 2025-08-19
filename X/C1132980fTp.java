package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132980fTp {

    @SerializedName("pendant_bubble")
    public final C1132960fTn LIZ;

    @SerializedName("pendant_capsule")
    public final C1132950fTm LIZIZ;

    @SerializedName("pendant_animate")
    public final C1133020fTt LIZJ;

    @SerializedName("background")
    public final C1133100fU1 LIZLLL;

    @SerializedName("biz_type")
    public final String LJ;

    @SerializedName("priority")
    public final Integer LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJI;

    @SerializedName("log_extra")
    public final Map<String, String> LJII;

    @SerializedName("interrupt_capsule")
    public final C1132950fTm LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132980fTp)) {
            return false;
        }
        C1132980fTp c1132980fTp = (C1132980fTp) obj;
        return Intrinsics.areEqual(this.LIZ, c1132980fTp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132980fTp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132980fTp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132980fTp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132980fTp.LJ) && Intrinsics.areEqual(this.LJFF, c1132980fTp.LJFF) && Intrinsics.areEqual(this.LJI, c1132980fTp.LJI) && Intrinsics.areEqual(this.LJII, c1132980fTp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132980fTp.LJIIIIZZ);
    }

    public final int hashCode() {
        C1132960fTn c1132960fTn = this.LIZ;
        int iHashCode = (c1132960fTn == null ? 0 : c1132960fTn.hashCode()) * 31;
        C1132950fTm c1132950fTm = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132950fTm == null ? 0 : c1132950fTm.hashCode())) * 31;
        C1133020fTt c1133020fTt = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133020fTt == null ? 0 : c1133020fTt.hashCode())) * 31;
        C1133100fU1 c1133100fU1 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1133100fU1 == null ? 0 : c1133100fU1.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        C1132950fTm c1132950fTm2 = this.LJIIIIZZ;
        return iHashCode8 + (c1132950fTm2 != null ? c1132950fTm2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantBottomArea(pendantBubble=");
        sb.append(this.LIZ);
        sb.append(", pendantCapsule=");
        sb.append(this.LIZIZ);
        sb.append(", pendantAnimate=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(", priority=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(", logExtra=");
        sb.append(this.LJII);
        sb.append(", interruptCapsule=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133100fU1 LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final C1132950fTm LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Map<String, String> LJ() {
        return this.LJII;
    }

    public final C1132960fTn LJFF() {
        return this.LIZ;
    }

    public final C1132950fTm LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJFF;
    }

    public C1132980fTp() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1132980fTp(C1132960fTn c1132960fTn, C1132950fTm c1132950fTm, C1133020fTt c1133020fTt, C1133100fU1 c1133100fU1, String str, Integer num, String str2, Map<String, String> map, C1132950fTm c1132950fTm2) {
        this.LIZ = c1132960fTn;
        this.LIZIZ = c1132950fTm;
        this.LIZJ = c1133020fTt;
        this.LIZLLL = c1133100fU1;
        this.LJ = str;
        this.LJFF = num;
        this.LJI = str2;
        this.LJII = map;
        this.LJIIIIZZ = c1132950fTm2;
    }
}
