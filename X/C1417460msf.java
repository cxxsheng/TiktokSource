package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0msf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417460msf implements IParamModel {

    @SerializedName("exposure")
    public Boolean LIZ;

    @SerializedName("key")
    public String LIZIZ;

    @SerializedName("owner")
    public String LIZJ;

    @SerializedName("desc")
    public String LIZLLL;

    @SerializedName("defaultValue")
    public String LJ;

    @SerializedName("valueType")
    public Integer LJFF;

    @SerializedName("isSticky")
    public Boolean LJI;

    public final String LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
