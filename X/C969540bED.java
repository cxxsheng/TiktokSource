package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bED, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969540bED implements InterfaceC966000b8V {

    @SerializedName("ratio")
    public Float LIZ;

    @SerializedName("cta_ratio")
    public Float LIZIZ;

    @SerializedName("bubble_ratio")
    public Float LIZJ;

    @SerializedName("top_container_config")
    public final C964040b5L LIZLLL;

    @SerializedName("segment_controll_mask_width")
    public final Float LJ;

    @SerializedName("segment_controll_item_config")
    public final C1FKB LJFF;

    @SerializedName("red_dot_config")
    public final C1FKA LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969540bED)) {
            return false;
        }
        C969540bED c969540bED = (C969540bED) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c969540bED.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c969540bED.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c969540bED.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c969540bED.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c969540bED.LJ) && Intrinsics.areEqual(this.LJFF, c969540bED.LJFF) && Intrinsics.areEqual(this.LJI, c969540bED.LJI);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        C964040b5L c964040b5L = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c964040b5L == null ? 0 : c964040b5L.hashCode())) * 31;
        Float f4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f4 == null ? 0 : f4.hashCode())) * 31;
        C1FKB c1fkb = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1fkb == null ? 0 : c1fkb.hashCode())) * 31;
        C1FKA c1fka = this.LJI;
        return iHashCode6 + (c1fka != null ? c1fka.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageTopBarUiConfig(ratio=");
        sb.append(this.LIZ);
        sb.append(", ctaRatio=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleRadio=");
        sb.append(this.LIZJ);
        sb.append(", topContainerConfig=");
        sb.append(this.LIZLLL);
        sb.append(", segmentControlMaskWidth=");
        sb.append(this.LJ);
        sb.append(", segmentControlItemConfig=");
        sb.append(this.LJFF);
        sb.append(", redDotConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZJ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public final Float LIZJ() {
        return this.LIZ;
    }

    public final C1FKA LIZLLL() {
        return this.LJI;
    }

    public final C1FKB LJ() {
        return this.LJFF;
    }

    public final Float LJFF() {
        return this.LJ;
    }

    public final C964040b5L LJI() {
        return this.LIZLLL;
    }

    public C969540bED() {
        this(null, null, null, null, null, null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZLLL, this.LJFF, this.LJ, this.LJI);
    }

    public final void LJII(Float f) {
        this.LIZJ = f;
    }

    public final void LJIIIIZZ(Float f) {
        this.LIZIZ = f;
    }

    public final void LJIIIZ(Float f) {
        this.LIZ = f;
    }

    public C969540bED(Float f, Float f2, Float f3, C964040b5L c964040b5L, Float f4, C1FKB c1fkb, C1FKA c1fka) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = c964040b5L;
        this.LJ = f4;
        this.LJFF = c1fkb;
        this.LJI = c1fka;
    }
}
