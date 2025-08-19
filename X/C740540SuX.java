package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0SuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740540SuX {

    @SerializedName("originTextMode")
    public Integer LIZ;

    @SerializedName("originColor")
    public Integer LIZIZ;

    @SerializedName("originAlign")
    public Integer LIZJ;

    @SerializedName("originFontType")
    public String LIZLLL;

    @SerializedName("originFontSize")
    public Float LJ;

    @SerializedName("originText")
    public List<String> LJFF;

    @SerializedName("speaker_id")
    public String LJI;

    @SerializedName("has_read_text_audio")
    public boolean LJII;

    @SerializedName("voice_effect_id")
    public String LJIIIIZZ;

    @SerializedName("old_text")
    public String LJIIIZ;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C740540SuX() {
        this(1, -1, 2, null, Float.valueOf(1.0f), CollectionsKt__CollectionsKt.emptyList(), null, false, null, null);
    }

    public final void LJIIIZ(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIIJ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIIJJI(List<String> list) {
        this.LJFF = list;
    }

    public final void LJIIL(Float f) {
        this.LJ = f;
    }

    public final void LJIILIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILJJIL(boolean z) {
        this.LJII = z;
    }

    public final void LJIILL(String str) {
        this.LJI = str;
    }

    public final void LJIILLIIL(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJIIZILJ(Integer num) {
        this.LIZ = num;
    }

    public final void LJIJ(String str) {
        this.LJIIIIZZ = str;
    }

    public C740540SuX(Integer num, Integer num2, Integer num3, String str, Float f, List<String> list, String str2, boolean z, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = str;
        this.LJ = f;
        this.LJFF = list;
        this.LJI = str2;
        this.LJII = z;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
    }
}
