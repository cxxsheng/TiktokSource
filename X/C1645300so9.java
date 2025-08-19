package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0so9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645300so9 implements IParamModel {

    @SerializedName("gift_id")
    public String LIZ;

    @SerializedName("gift_id_list")
    public List<String> LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
