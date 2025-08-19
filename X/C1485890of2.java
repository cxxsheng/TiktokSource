package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0of2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485890of2 implements IParamModel {

    @SerializedName("authInfo")
    public C1485900of3 LIZ;

    @SerializedName("uploadServerPath")
    public String LIZIZ;

    @SerializedName("videoUploadExtra")
    public String LIZJ;

    @SerializedName("fileType")
    public String LIZLLL;

    @SerializedName("filePathList")
    public List<String> LJ;

    @SerializedName("useUploaderV2")
    public Boolean LJFF;

    @SerializedName("needEncrypt")
    public Boolean LJI;

    public final C1485900of3 LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
