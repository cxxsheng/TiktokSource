package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646320PGp implements IParamModel {

    @SerializedName("assetsIds")
    public List<Integer> LIZ;

    @SerializedName("priority")
    public Integer LIZIZ;

    public final List<Integer> LIZ() {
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
