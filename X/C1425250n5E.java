package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425250n5E implements IParamModel {

    @SerializedName("categoryKey")
    public String LIZ;

    @SerializedName("subCategoryKey")
    public String LIZIZ;

    @SerializedName("effectID")
    public String LIZJ;

    @SerializedName("shouldScrollToEffect")
    public Boolean LIZLLL;

    @SerializedName("shouldSelectEffect")
    public Boolean LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
