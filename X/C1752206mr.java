package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1752206mr implements IParamModel {

    @SerializedName("game_id")
    public String LIZ;

    @SerializedName("anchor_id")
    public String LIZIZ;

    @SerializedName("status")
    public Integer LIZJ = 0;

    @SerializedName("promoting_quantity")
    public Integer LIZLLL = 0;

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
