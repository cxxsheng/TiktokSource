package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0ji8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295610ji8 implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("extension")
    public String LIZIZ;

    @SerializedName("header")
    public Map<String, ? extends Object> LIZJ;

    @SerializedName("params")
    public Map<String, ? extends Object> LIZLLL;

    @SerializedName("needCommonParams")
    public Boolean LJ = Boolean.TRUE;

    @SerializedName("saveToAlbum")
    public String LJFF;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
