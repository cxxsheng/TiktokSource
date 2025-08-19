package X;

import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21039617Ex {

    @SerializedName("adjust_base")
    public int LIZ;

    @SerializedName("scale")
    public int LIZIZ;

    @SerializedName("align")
    public int LIZJ;

    @SerializedName("auto_center_v")
    public boolean LJII;

    @SerializedName("top_offset")
    public int LJIIJ;

    @SerializedName("anchor_top_offset")
    public int LJIIJJI;

    @SerializedName("ui_container")
    public C21039717Ey LIZLLL = new C21039717Ey();

    @SerializedName("anchor_height_fix_mode")
    public int LJ = AnchorHeightFixMode.RationTransformHeight.ordinal();

    @SerializedName("anchor_container_offset")
    public C20979116wU LJFF = new C20979116wU();

    @SerializedName("audience_height_fix_mode")
    public int LJI = AudienceHeightFixMode.RationTransformHeight.ordinal();

    @SerializedName("auto_center_h")
    public boolean LJIIIIZZ = true;

    @SerializedName("canvas_transform")
    public C20993616yp LJIIIZ = new C20993616yp();

    public final void LJIJ() {
        this.LJIIIIZZ = true;
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final C20979116wU LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final C20993616yp LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LIZIZ;
    }

    public final int LJIIJ() {
        return this.LJIIJ;
    }

    public final C21039717Ey LJIIJJI() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdjustRule={adjustBase=");
        sb.append(this.LIZ);
        sb.append(",scale=");
        sb.append(this.LIZIZ);
        sb.append(",align=");
        sb.append(this.LIZJ);
        sb.append(",uiContainer=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIL(int i) {
        this.LIZ = i;
    }

    public final void LJIILIIL(int i) {
        this.LIZJ = i;
    }

    public final void LJIILL(int i) {
        this.LJ = i;
    }

    public final void LJIILLIIL(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIIZILJ(int i) {
        this.LJI = i;
    }

    public final void LJIJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJIJJ(int i) {
        this.LJIIJ = i;
    }

    public final void LJIILJJIL(C20979116wU c20979116wU) {
        Intrinsics.checkNotNullParameter(c20979116wU, "<set-?>");
        this.LJFF = c20979116wU;
    }

    public final void LJIJJLI(C21039717Ey c21039717Ey) {
        Intrinsics.checkNotNullParameter(c21039717Ey, "<set-?>");
        this.LIZLLL = c21039717Ey;
    }
}
