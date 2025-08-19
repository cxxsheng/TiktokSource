package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0XGS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGS {

    @SerializedName("type")
    public int LJ;

    @SerializedName(Constants.APP_ID)
    public String LIZ = "";

    @SerializedName("app_name")
    public String LIZIZ = "";

    @SerializedName("icon")
    public String LIZJ = "";

    @SerializedName("bubble_msg")
    public final String LIZLLL = "";

    @SerializedName("schema")
    public String LJFF = "";

    @SerializedName("recommend_reason")
    public String LJI = "";

    @SerializedName("micro_app_extra")
    public final String LJII = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJ;
    }

    public final String LJ() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(this.LJII).optString("item_using_type");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.rec10.be.rec69", "gitusity", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public final String LJII() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(this.LJII).optString("recommend_str");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.com3.rec10.be.rec69", "grec2str2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }
}
