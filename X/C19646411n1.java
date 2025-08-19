package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.11n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19646411n1 implements IParamModel {

    @SerializedName("packageName")
    public String LIZ;

    @SerializedName("schema")
    public String LIZIZ;

    @SerializedName("onlyCheck")
    public Boolean LIZJ;

    @SerializedName("packageNameList")
    public List<String> LIZLLL;

    @SerializedName("playType")
    public String LJ;

    @SerializedName("appId")
    public String LJFF;

    @SerializedName("isAnchor")
    public Boolean LJI;

    @SerializedName("gameName")
    public String LJII;

    public final String LIZ() {
        return this.LJII;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Boolean LJI() {
        return this.LJI;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
