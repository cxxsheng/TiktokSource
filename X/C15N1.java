package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.15N1, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15N1 {

    @SerializedName("ConsecutiveChatValue")
    public String LIZ;

    @SerializedName("ConsecutiveChatLevel")
    public String LIZIZ;

    @SerializedName("ConsecutiveChatData")
    public String LIZJ;

    public final String toString() {
        String strLIZIZ;
        try {
            strLIZIZ = C20437514rK.LIZIZ(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.mo.con102", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public final void LIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }
}
