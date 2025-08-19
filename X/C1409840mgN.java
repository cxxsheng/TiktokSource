package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409840mgN implements IParamModel {

    @SerializedName("avatarUrl")
    public String LIZ;

    @SerializedName("anchorUserID")
    public String LIZIZ;

    @SerializedName("anchorNickname")
    public String LIZJ;

    @SerializedName("columnTitle")
    public String LIZLLL;

    @SerializedName("columnIntroduction")
    public String LJ;

    @SerializedName("columnBackgroundUrl")
    public String LJFF;

    @SerializedName("columnBackgroundColor")
    public String LJI;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
