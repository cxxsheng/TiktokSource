package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.1E4W, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4W implements IParamModel {

    @SerializedName("appKey")
    public String LIZ;

    @SerializedName("sosSilenceTimeout")
    public Integer LIZIZ;

    @SerializedName("eosSilenceTimeout")
    public Integer LIZJ;

    @SerializedName("sentenceMaxSeconds")
    public Integer LIZLLL;

    @SerializedName("useLLM")
    public Boolean LJ;

    @SerializedName("domain")
    public String LJFF;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LJI;

    @SerializedName("appId")
    public String LJII;

    @SerializedName("appToken")
    public String LJIIIIZZ;

    @SerializedName("resourceId")
    public String LJIIIZ;

    @SerializedName("saveAudioToFile")
    public Boolean LJIIJ;

    @SerializedName("requestParam")
    public JsonObject LJIIJJI;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final JsonObject LJI() {
        return this.LJIIJJI;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Integer LJIIIZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIJ() {
        return this.LIZIZ;
    }

    public final Boolean LJIIJJI() {
        return this.LJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
