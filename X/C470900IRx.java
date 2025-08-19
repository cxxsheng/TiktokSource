package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0IRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470900IRx {

    @SerializedName("client_ai_block_enable")
    public Boolean LIZ = Boolean.FALSE;

    @SerializedName("prohibitedAdMinFileSize")
    public Long LIZIZ = 20480L;

    @SerializedName("prohibitedAdMaxFileSize")
    public Long LIZJ = 4194304L;

    @SerializedName("prohibitedAdMinImageSide")
    public Integer LIZLLL = 150;

    @SerializedName("adMaxImageSideForDownSample")
    public Integer LJ = 1300;

    @SerializedName("scoreThreshold")
    public Float LJFF = Float.valueOf(0.7f);

    @SerializedName("maxDecodeCount")
    public Integer LJI = 2;

    @SerializedName("image_key_length")
    public Integer LJII = 50;

    @SerializedName("block_white_host")
    public String LJIIIIZZ = "";

    @SerializedName("block_white_host_suffix")
    public String LJIIIZ = "";

    @SerializedName("block_js_config")
    public String LJIIJ = "";

    @SerializedName("block_js_script")
    public String LJIIJJI = "";

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public final Long LJII() {
        return this.LIZJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJ;
    }

    public final Long LJIIIZ() {
        return this.LIZIZ;
    }

    public final Integer LJIIJ() {
        return this.LIZLLL;
    }

    public final Float LJIIJJI() {
        return this.LJFF;
    }
}
