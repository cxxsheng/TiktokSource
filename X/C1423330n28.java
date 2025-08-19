package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0n28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423330n28 implements IParamModel {

    @SerializedName("panel")
    public String LIZ;

    @SerializedName("effectIDList")
    public List<String> LIZIZ;

    @SerializedName("effectResourceIDList")
    public List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
