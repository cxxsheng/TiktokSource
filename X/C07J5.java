package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07J5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07J5 implements IParamModel {

    @SerializedName("reported_user_id")
    public String LIZ;

    @SerializedName("reported_sec_user_id")
    public String LIZIZ;

    @SerializedName("reported_comment")
    public String LIZJ;

    @SerializedName("msg_id")
    public String LIZLLL;

    @SerializedName("room_id")
    public String LJ;

    @SerializedName("stream_type")
    public String LJFF;

    @SerializedName("type")
    public Integer LJI;

    @SerializedName("source")
    public String LJII;

    @SerializedName("request_page")
    public String LJIIIIZZ;

    @SerializedName("report_type")
    public String LJIIIZ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
