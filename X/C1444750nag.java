package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444750nag implements IParamModel {

    @SerializedName("shortTopicContent")
    public String LIZ;

    @SerializedName("topicContent")
    public String LIZIZ;

    @SerializedName("schema")
    public String LIZJ;

    @SerializedName("type")
    public Integer LIZLLL;

    @SerializedName("topicId")
    public String LJ;

    @SerializedName("topicType")
    public Integer LJFF;

    @SerializedName("trackParams")
    public JsonObject LJI;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final JsonObject LJFF() {
        return this.LJI;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
