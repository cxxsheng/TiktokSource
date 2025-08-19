package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.11yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19719011yj implements IParamModel {

    @SerializedName("react_id")
    public String LIZ;

    @SerializedName("page")
    public Integer LIZIZ;

    @SerializedName("has_more")
    public Boolean LIZJ;

    @SerializedName("clearOldData")
    public Boolean LIZLLL;

    @SerializedName("insert_before")
    public Boolean LJ;

    @SerializedName("aweme_list")
    public List<? extends Object> LJFF;

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
