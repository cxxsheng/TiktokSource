package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1E6F, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E6F implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("width")
    public Integer LIZIZ;

    @SerializedName("height")
    public Integer LIZJ;

    @SerializedName("timeout")
    public Integer LIZLLL;

    @SerializedName("initialProps")
    public JsonObject LJ;

    @SerializedName("saveToAlbum")
    public Boolean LJFF;

    @SerializedName("filename")
    public String LJI;

    @SerializedName("quality")
    public Integer LJII;

    @SerializedName("measureSpec")
    public String LJIIIIZZ;

    public final String LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final JsonObject LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final Integer LJII() {
        return this.LIZLLL;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
