package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133690fUy {

    @SerializedName("pendant_mid_area")
    public C1134350fW2 LIZ;

    @SerializedName("pendant_right_area")
    public C1134290fVw LIZIZ;

    @SerializedName("pendant_bottom_area")
    public C1134280fVv LIZJ;

    @SerializedName("pendant_bubble_area")
    public C1134310fVy LIZLLL;

    @SerializedName("progress_circle")
    public C1133810fVA LJ;

    @SerializedName("unique_key")
    public String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJI;

    @SerializedName("priority")
    public int LJII;

    @SerializedName("feed_vv_configs")
    public final List<C778720UZv> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133690fUy)) {
            return false;
        }
        C1133690fUy c1133690fUy = (C1133690fUy) obj;
        return Intrinsics.areEqual(this.LIZ, c1133690fUy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133690fUy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133690fUy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133690fUy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133690fUy.LJ) && Intrinsics.areEqual(this.LJFF, c1133690fUy.LJFF) && Intrinsics.areEqual(this.LJI, c1133690fUy.LJI) && this.LJII == c1133690fUy.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1133690fUy.LJIIIIZZ);
    }

    public final int hashCode() {
        C1134350fW2 c1134350fW2 = this.LIZ;
        int iHashCode = (c1134350fW2 == null ? 0 : c1134350fW2.hashCode()) * 31;
        C1134290fVw c1134290fVw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1134290fVw == null ? 0 : c1134290fVw.hashCode())) * 31;
        C1134280fVv c1134280fVv = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134280fVv == null ? 0 : c1134280fVv.hashCode())) * 31;
        C1134310fVy c1134310fVy = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134310fVy == null ? 0 : c1134310fVy.hashCode())) * 31;
        C1133810fVA c1133810fVA = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1133810fVA == null ? 0 : c1133810fVA.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJII) * 31;
        List<C778720UZv> list = this.LJIIIIZZ;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final List<C778720UZv> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C1134280fVv LIZJ() {
        return this.LIZJ;
    }

    public final C1134310fVy LIZLLL() {
        return this.LIZLLL;
    }

    public final C1134350fW2 LJ() {
        return this.LIZ;
    }

    public final C1134290fVw LJFF() {
        return this.LIZIZ;
    }

    public final C1133810fVA LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C1133690fUy() {
        this(null, null, null, null, null, null, null, 0, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewPendantUITemplateConfig(pendantMidArea=");
        sb.append(this.LIZ);
        sb.append(", pendantRightArea=");
        sb.append(this.LIZIZ);
        sb.append(", pendantBottomArea=");
        sb.append(this.LIZJ);
        sb.append(", pendantBubble=");
        sb.append(this.LIZLLL);
        sb.append(", progressCircle=");
        sb.append(this.LJ);
        sb.append(", uniqueKey=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(", priority=");
        sb.append(this.LJII);
        sb.append(", feedVVConfigs=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(C1134310fVy c1134310fVy) {
        this.LIZLLL = c1134310fVy;
    }

    public final void LJIIIZ(C1133810fVA c1133810fVA) {
        this.LJ = c1133810fVA;
    }

    public final void LJIIJ(String str) {
        this.LJFF = str;
    }

    public C1133690fUy(C1134350fW2 c1134350fW2, C1134290fVw c1134290fVw, C1134280fVv c1134280fVv, C1134310fVy c1134310fVy, C1133810fVA c1133810fVA, String str, String str2, int i, List<C778720UZv> list) {
        this.LIZ = c1134350fW2;
        this.LIZIZ = c1134290fVw;
        this.LIZJ = c1134280fVv;
        this.LIZLLL = c1134310fVy;
        this.LJ = c1133810fVA;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = i;
        this.LJIIIIZZ = list;
    }
}
