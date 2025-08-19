package X;

import com.bytedance.ies.ugc.aweme.hunter.background_js.ErrorType;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.1GSP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSP {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("runtime_schema")
    public String LIZIZ = "";

    @SerializedName("runtime_url")
    public String LIZJ = "";

    @SerializedName(PushMessageHelper.ERROR_TYPE)
    public String LIZLLL = ErrorType.DEFAULT.toString();

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public String LJ = "";

    public final void LIZ() {
        this.LJ = "";
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public final void LJ(int i) {
        this.LIZ = i;
    }

    public C1GSP(C1GSR c1gsr) {
    }
}
