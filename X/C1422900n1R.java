package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0n1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422900n1R implements IParamModel {

    @SerializedName("keys")
    public List<C1422910n1S> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public final List<C1422910n1S> LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
