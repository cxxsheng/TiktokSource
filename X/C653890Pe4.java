package X;

import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653890Pe4 {

    @SerializedName("tuning_effect")
    public TuningEffectItem LJFF;

    @SerializedName("tuning_effect_file")
    public String LJI;

    @SerializedName("segment")
    public SegmentSelectResult LJII;

    @SerializedName("bg_select_list")
    public List<C660000Pnv> LJIIIIZZ;

    @SerializedName("template")
    public C660770PpA LJIIIZ;

    @SerializedName("audio_record")
    public C653480PdP LIZ = new C653480PdP();

    @SerializedName("midi_record")
    public C653470PdO LIZIZ = new C653470PdO();

    @SerializedName("voice_volume")
    public float LIZJ = 0.5f;

    @SerializedName("bgm_volume")
    public float LIZLLL = 0.5f;

    @SerializedName("is_use_original")
    public boolean LJ = true;

    @SerializedName("bg_category")
    public String LJIIJ = "recommend";

    @SerializedName("bg_mv_id")
    public String LJIIJJI = "";

    public final C653480PdP LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIIJJI;
    }

    public final List<C660000Pnv> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final C653470PdO LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final SegmentSelectResult LJII() {
        return this.LJII;
    }

    public final C660770PpA LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final TuningEffectItem LJIIIZ() {
        return this.LJFF;
    }

    public final String LJIIJ() {
        return this.LJI;
    }

    public final float LJIIJJI() {
        return this.LIZJ;
    }

    public final void LJIILL(List<C660000Pnv> list) {
        this.LJIIIIZZ = list;
    }

    public final void LJIILLIIL(float f) {
        this.LIZLLL = f;
    }

    public final void LJIJ(boolean z) {
        this.LJ = z;
    }

    public final void LJIJI(SegmentSelectResult segmentSelectResult) {
        this.LJII = segmentSelectResult;
    }

    public final void LJIJJ(C660770PpA c660770PpA) {
        this.LJIIIZ = c660770PpA;
    }

    public final void LJIJJLI(TuningEffectItem tuningEffectItem) {
        this.LJFF = tuningEffectItem;
    }

    public final void LJIL(String str) {
        this.LJI = str;
    }

    public final void LJJ(float f) {
        this.LIZJ = f;
    }

    public final void LJIIL(C653480PdP c653480PdP) {
        Intrinsics.checkNotNullParameter(c653480PdP, "<set-?>");
        this.LIZ = c653480PdP;
    }

    public final void LJIILIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJ = str;
    }

    public final void LJIILJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void LJIIZILJ(C653470PdO c653470PdO) {
        Intrinsics.checkNotNullParameter(c653470PdO, "<set-?>");
        this.LIZIZ = c653470PdO;
    }
}
