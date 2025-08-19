package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132950fTm {

    @SerializedName("capsule_type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1132930fTk LIZIZ;

    @SerializedName("sub_title")
    public C1132930fTk LIZJ;

    @SerializedName("click_event")
    public final C1133120fU3 LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    @SerializedName("margin_top")
    public final Integer LJFF;

    @SerializedName("capsule_height")
    public final Integer LJI;

    @SerializedName("capsule_width")
    public final Integer LJII;

    @SerializedName("frequency_control")
    public final C1126490fJM LJIIIIZZ;

    public final void LJIIIZ() {
        this.LIZJ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132950fTm)) {
            return false;
        }
        C1132950fTm c1132950fTm = (C1132950fTm) obj;
        return Intrinsics.areEqual(this.LIZ, c1132950fTm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132950fTm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132950fTm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132950fTm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132950fTm.LJ) && Intrinsics.areEqual(this.LJFF, c1132950fTm.LJFF) && Intrinsics.areEqual(this.LJI, c1132950fTm.LJI) && Intrinsics.areEqual(this.LJII, c1132950fTm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132950fTm.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1132930fTk c1132930fTk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132930fTk == null ? 0 : c1132930fTk.hashCode())) * 31;
        C1132930fTk c1132930fTk2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1132930fTk2 == null ? 0 : c1132930fTk2.hashCode())) * 31;
        C1133120fU3 c1133120fU3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1133120fU3 == null ? 0 : c1133120fU3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LJIIIIZZ;
        return iHashCode8 + (c1126490fJM != null ? c1126490fJM.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantCapsule(capsuleType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", clickEvent=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", marginTop=");
        sb.append(this.LJFF);
        sb.append(", capsuleHeight=");
        sb.append(this.LJI);
        sb.append(", capsuleWidth=");
        sb.append(this.LJII);
        sb.append(", frequencyControl=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LJII;
    }

    public final C1133120fU3 LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final C1126490fJM LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final C1132930fTk LJII() {
        return this.LIZJ;
    }

    public final C1132930fTk LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C1132950fTm() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1132950fTm(String str, C1132930fTk c1132930fTk, C1132930fTk c1132930fTk2, C1133120fU3 c1133120fU3, String str2, Integer num, Integer num2, Integer num3, C1126490fJM c1126490fJM) {
        this.LIZ = str;
        this.LIZIZ = c1132930fTk;
        this.LIZJ = c1132930fTk2;
        this.LIZLLL = c1133120fU3;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = c1126490fJM;
    }
}
