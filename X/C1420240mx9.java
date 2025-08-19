package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0mx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420240mx9 implements IParamModel {

    @SerializedName("mode")
    public String LIZ;

    @SerializedName("imageCountLimit")
    public Integer LIZIZ;

    @SerializedName("videoCountLimit")
    public Integer LIZJ;

    @SerializedName("maxImageFileSize")
    public Integer LIZLLL;

    @SerializedName("durationLimit")
    public Integer LJ;

    @SerializedName("videoNeedCoverData")
    public Boolean LJFF;

    @SerializedName("hintText")
    public String LJI;

    @SerializedName("preSelectedPaths")
    public List<String> LJII;

    @SerializedName("isPreSelectReally")
    public Boolean LJIIIIZZ;

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LIZJ;
    }

    public final Boolean LJII() {
        return this.LJFF;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
