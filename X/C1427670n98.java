package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427670n98 implements IParamModel {

    @SerializedName("uploadParams")
    public JsonObject LIZ;

    @SerializedName("editContent")
    public String LIZIZ;

    @SerializedName("addimageDirectly")
    public Boolean LIZJ;

    @SerializedName("imageURLPrefix")
    public String LIZLLL;

    @SerializedName("pageHeight")
    public Integer LJ;

    @SerializedName("imageXInfo")
    public C1427690n9A LJFF;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final C1427690n9A LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final JsonObject LJFF() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
