package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0shV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641180shV implements IParamModel {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("slotInfo")
    public List<C1641190shW> LIZIZ;

    @SerializedName("togetherId")
    public String LIZJ;

    @SerializedName("currentCount")
    public Integer LIZLLL;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final List<C1641190shW> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
