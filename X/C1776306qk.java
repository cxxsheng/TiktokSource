package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.06qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1776306qk implements IParamModel {

    @SerializedName("initial_value")
    public String LIZ;

    @SerializedName("amount_list")
    public List<String> LIZIZ;

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
