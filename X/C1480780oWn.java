package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480780oWn implements IParamModel {

    @SerializedName("pageUI")
    public final C1480770oWm LIZ;

    @SerializedName("commonInteraction")
    public final C1480790oWo LIZIZ;

    @SerializedName("popupInteraction")
    public final C1480800oWp LIZJ;

    public final C1480790oWo LIZ() {
        return this.LIZIZ;
    }

    public final C1480770oWm LIZIZ() {
        return this.LIZ;
    }

    public final C1480800oWp LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
