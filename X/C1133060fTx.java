package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133060fTx {

    @SerializedName("pendant_bubble")
    public C1132960fTn LIZ;

    @SerializedName("pendant_capsule")
    public final C1132950fTm LIZIZ;

    @SerializedName("pendant_animate")
    public final C1133020fTt LIZJ;

    @SerializedName("background")
    public final C1133100fU1 LIZLLL;

    @SerializedName("biz_type")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    public final void LIZIZ() {
        this.LIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133060fTx)) {
            return false;
        }
        C1133060fTx c1133060fTx = (C1133060fTx) obj;
        return Intrinsics.areEqual(this.LIZ, c1133060fTx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133060fTx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133060fTx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133060fTx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133060fTx.LJ) && Intrinsics.areEqual(this.LJFF, c1133060fTx.LJFF);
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
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantTopArea(pendantBubble=");
        sb.append(this.LIZ);
        sb.append(", pendantCapsule=");
        sb.append(this.LIZIZ);
        sb.append(", pendantAnimate=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1132960fTn LIZ() {
        return this.LIZ;
    }

    public C1133060fTx() {
        this(null, null, null, null, null, null);
    }

    public C1133060fTx(C1132960fTn c1132960fTn, C1132950fTm c1132950fTm, C1133020fTt c1133020fTt, C1133100fU1 c1133100fU1, String str, String str2) {
        this.LIZ = c1132960fTn;
        this.LIZIZ = c1132950fTm;
        this.LIZJ = c1133020fTt;
        this.LIZLLL = c1133100fU1;
        this.LJ = str;
        this.LJFF = str2;
    }
}
