package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410320mh9 implements IParamModel {

    @SerializedName("cacheKey")
    public String LIZ;

    @SerializedName("cacheData")
    public String LIZIZ;

    @SerializedName("validSeconds")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
