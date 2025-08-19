package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0s5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617800s5n implements IParamModel {

    @SerializedName("viewId")
    public String LIZ;

    @SerializedName("type")
    public String LIZIZ;

    @SerializedName("qrCodeScheme")
    public String LIZJ;

    @SerializedName("gameInfo")
    public C1617810s5o LIZLLL;

    @SerializedName("qrShareScene")
    public String LJ;

    @SerializedName("posterActivityVideoType")
    public Integer LJFF;

    @SerializedName("publishMusicId")
    public String LJI;

    @SerializedName("contentType")
    public String LJII;

    @SerializedName("moduleType")
    public String LJIIIIZZ;

    @SerializedName("unmodifiablePublishParams")
    public String LJIIIZ;

    @SerializedName("saveViewId")
    public String LJIIJ;

    @SerializedName("schemaParams")
    public String LJIIJJI;

    @SerializedName("logParams")
    public String LJIIL;

    public final String LIZ() {
        return this.LJII;
    }

    public final C1617810s5o LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final String LJIIL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
