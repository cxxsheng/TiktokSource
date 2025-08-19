package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429870nCg implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("method")
    public String LIZIZ;

    @SerializedName("header")
    public JsonObject LIZJ;

    @SerializedName("body")
    public JsonElement LIZLLL;

    @SerializedName("responseType")
    public String LJ;

    @SerializedName("params")
    public JsonObject LJFF;

    @SerializedName("usePrefetch")
    public Boolean LJI;

    @SerializedName("needCommonParams")
    public Boolean LJII;

    public final JsonElement LIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final JsonObject LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final Boolean LJII() {
        return this.LJI;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    public final void LJIIIIZZ(JsonObject jsonObject) {
        this.LIZJ = jsonObject;
    }

    public final void LJIIIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIJ(Boolean bool) {
        this.LJII = bool;
    }

    public final void LJIIJJI(String str) {
        this.LJ = str;
    }

    public final void LJIIL(String str) {
        this.LIZ = str;
    }
}
