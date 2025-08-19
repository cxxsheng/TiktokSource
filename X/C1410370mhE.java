package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0mhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410370mhE implements IParamModel {

    @SerializedName("sharePosterList")
    public List<String> LIZ;

    @SerializedName("addRoomInfo")
    public Boolean LIZIZ;

    @SerializedName("logExtra")
    public String LIZJ;

    @SerializedName("logReflowExtra")
    public String LIZLLL;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
