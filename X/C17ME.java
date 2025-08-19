package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17ME, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ME implements IParamModel {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("draggable")
    public Boolean LIZIZ;

    @SerializedName("type")
    public Integer LIZJ;

    @SerializedName("action")
    public Integer LIZLLL;

    @SerializedName("touchable")
    public Boolean LJ;

    @SerializedName("channel")
    public String LJFF;

    @SerializedName("superViewIdentifier")
    public String LJI;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
