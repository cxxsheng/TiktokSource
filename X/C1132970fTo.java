package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132970fTo {

    @SerializedName("show_scene")
    public final String LIZ;

    @SerializedName("pendant_bubble")
    public final C1132960fTn LIZIZ;

    @SerializedName("pendant_animate")
    public final C1133020fTt LIZJ;

    @SerializedName(alternate = {"pendant_extend_area"}, value = "pendant_extendArea")
    public final C1133010fTs LIZLLL;

    @SerializedName("background")
    public final C1133100fU1 LJ;

    @SerializedName("biz_type")
    public final String LJFF;

    @SerializedName("priority")
    public Integer LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIIIZZ;

    @SerializedName("remove_interrupt_capsule_after_click")
    public final Boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132970fTo)) {
            return false;
        }
        C1132970fTo c1132970fTo = (C1132970fTo) obj;
        return Intrinsics.areEqual(this.LIZ, c1132970fTo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132970fTo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132970fTo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132970fTo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132970fTo.LJ) && Intrinsics.areEqual(this.LJFF, c1132970fTo.LJFF) && Intrinsics.areEqual(this.LJI, c1132970fTo.LJI) && Intrinsics.areEqual(this.LJII, c1132970fTo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132970fTo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1132970fTo.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1132960fTn c1132960fTn = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132960fTn == null ? 0 : c1132960fTn.hashCode())) * 31;
        C1133020fTt c1133020fTt = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133020fTt == null ? 0 : c1133020fTt.hashCode())) * 31;
        C1133010fTs c1133010fTs = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1133010fTs == null ? 0 : c1133010fTs.hashCode())) * 31;
        C1133100fU1 c1133100fU1 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1133100fU1 == null ? 0 : c1133100fU1.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantRightArea(showScene=");
        sb.append(this.LIZ);
        sb.append(", pendantBubble=");
        sb.append(this.LIZIZ);
        sb.append(", pendantAnimate=");
        sb.append(this.LIZJ);
        sb.append(", pendantExtendArea=");
        sb.append(this.LIZLLL);
        sb.append(", background=");
        sb.append(this.LJ);
        sb.append(", bizType=");
        sb.append(this.LJFF);
        sb.append(", priority=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(", logExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(", removeInterruptCapsuleAfterClick=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133100fU1 LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final C1133020fTt LJ() {
        return this.LIZJ;
    }

    public final C1132960fTn LJFF() {
        return this.LIZIZ;
    }

    public final C1133010fTs LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public C1132970fTo() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJ(Integer num) {
        this.LJI = num;
    }

    public C1132970fTo(String str, C1132960fTn c1132960fTn, C1133020fTt c1133020fTt, C1133010fTs c1133010fTs, C1133100fU1 c1133100fU1, String str2, Integer num, String str3, Map<String, String> map, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = c1132960fTn;
        this.LIZJ = c1133020fTt;
        this.LIZLLL = c1133010fTs;
        this.LJ = c1133100fU1;
        this.LJFF = str2;
        this.LJI = num;
        this.LJII = str3;
        this.LJIIIIZZ = map;
        this.LJIIIZ = bool;
    }
}
