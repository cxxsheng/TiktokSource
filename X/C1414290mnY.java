package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0mnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414290mnY implements IParamModel {

    @SerializedName("track_label")
    public String LIZ;

    @SerializedName("track_url_list")
    public List<String> LIZIZ;

    @SerializedName("creative_id")
    public String LIZJ;

    @SerializedName("log_extra")
    public String LIZLLL;

    @SerializedName("ad_id")
    public String LJ;

    @SerializedName("group_id")
    public String LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
