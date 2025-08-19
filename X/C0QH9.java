package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0QH9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QH9 implements IParamModel {

    @SerializedName("msgID")
    public Integer LIZ;

    @SerializedName("arg1")
    public Integer LIZIZ;

    @SerializedName("arg2")
    public Integer LIZJ;

    @SerializedName("arg3")
    public String LIZLLL;

    @SerializedName("channel")
    public String LJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
