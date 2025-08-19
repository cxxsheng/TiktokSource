package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930820aDl implements IParamModel {

    @SerializedName("episodeID")
    public String LIZ;

    @SerializedName("episode")
    public String LIZIZ;

    @SerializedName("preloadSize")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
