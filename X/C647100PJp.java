package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647100PJp implements IParamModel {

    @SerializedName("selectedPhotoArray")
    public List<C647120PJr> LIZ;

    public final List<C647120PJr> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
