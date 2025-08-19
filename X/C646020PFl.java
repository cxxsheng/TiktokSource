package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646020PFl implements IParamModel {

    @SerializedName("assets_ids")
    public List<Long> LIZ;

    public final List<Long> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
