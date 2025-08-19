package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413540mmL implements IParamModel {

    @SerializedName("tag")
    public String LIZ;

    @SerializedName("label")
    public String LIZIZ;

    @SerializedName("refer")
    public String LIZJ;

    @SerializedName("creative_id")
    public String LIZLLL;

    @SerializedName("log_extra")
    public String LJ;

    @SerializedName("extParam")
    public JsonObject LJFF;

    @SerializedName("group_id")
    public String LJI;

    @SerializedName("category")
    public String LJII;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
