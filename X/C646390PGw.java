package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646390PGw implements IParamModel {

    @SerializedName("imageUrlList")
    public List<String> LIZ;

    @SerializedName("originDataList")
    public List<String> LIZIZ;

    @SerializedName("position")
    public Integer LIZJ;

    @SerializedName("enableRotation")
    public Boolean LIZLLL;

    @SerializedName("thumbImageUrlList")
    public List<String> LJ;

    @SerializedName("trackerNode")
    public C646400PGx LJFF;

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final C646400PGx LJ() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
