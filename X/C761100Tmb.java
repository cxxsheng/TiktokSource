package X;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Deprecated;

/* renamed from: X.0Tmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761100Tmb {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("from")
    public final String LIZIZ;

    @SerializedName("original_path")
    public final String LIZJ;

    @SerializedName("id")
    public String LIZLLL;

    @SerializedName("original_id")
    public String LJ;

    @SerializedName("exists")
    public Boolean LJFF;

    @SerializedName("mime_type")
    public String LJI;

    @SerializedName("file_type")
    public String LJII;

    @SerializedName("width")
    public Integer LJIIIIZZ;

    @SerializedName("height")
    public Integer LJIIIZ;

    @SerializedName("duration")
    public Integer LJIIJ;

    @SerializedName("fps")
    public Integer LJIIJJI;

    @SerializedName("meta_data")
    public String LJIIL;

    @SerializedName("hash")
    public String LJIILIIL;

    @SerializedName("debug_info")
    public String LJIILJJIL;

    public final Integer LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    @Deprecated(message = "不要用，直接崩溃")
    public C761100Tmb() {
        this(null, null, null);
    }

    public final void LJFF(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJI(Integer num) {
        this.LJIIJ = num;
    }

    public final void LJII(Boolean bool) {
        this.LJFF = bool;
    }

    public final void LJIIIIZZ(String str) {
        this.LJII = str;
    }

    public final void LJIIIZ(Integer num) {
        this.LJIIJJI = num;
    }

    public final void LJIIJ(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIJJI(Integer num) {
        this.LJIIIZ = num;
    }

    public final void LJIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILIIL(String str) {
        this.LJIIL = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJI = str;
    }

    public final void LJIILL(String str) {
        this.LJ = str;
    }

    public final void LJIILLIIL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public C761100Tmb(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
