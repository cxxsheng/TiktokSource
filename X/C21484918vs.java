package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.18vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21484918vs implements IParamModel {

    @SerializedName("roomId")
    public String LIZ;

    @SerializedName("watchedTime")
    public Integer LIZIZ;

    @SerializedName("inspireTime")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
