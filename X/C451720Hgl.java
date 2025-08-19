package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* renamed from: X.0Hgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451720Hgl {

    @SerializedName("app_launch")
    public int LIZ = 1;

    @SerializedName("switch_to_background")
    public int LIZIZ = 1;

    @SerializedName("switch_to_foreground")
    public int LIZJ = 1;

    @SerializedName("depths")
    public int LIZLLL = 11;

    @SerializedName("host_invoke")
    public int LJ = 11;

    public static C451720Hgl LIZ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C451720Hgl c451720Hgl = new C451720Hgl();
            c451720Hgl.LIZ = LIZIZ(1, "app_launch", jSONObject);
            c451720Hgl.LIZIZ = LIZIZ(1, "switch_to_background", jSONObject);
            c451720Hgl.LIZJ = LIZIZ(1, "switch_to_foreground", jSONObject);
            c451720Hgl.LIZLLL = LIZIZ(11, "depths", jSONObject);
            c451720Hgl.LJ = LIZIZ(11, "host_invoke", jSONObject);
            C450470Hek.LIZIZ("PullStrategy", O.C("[parseFromStr]strategy:", str, " strategyObj:", C0HW1.LIZIZ(c451720Hgl)));
            return c451720Hgl;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.mo.PullStrategy", "parseFromStr", "java/lang/Throwable", ProfileManager.VERSION);
            C450470Hek.LIZ("PullStrategy", O.C("[parseFromStr]error:", th.getLocalizedMessage()));
            return new C451720Hgl();
        }
    }

    public static int LIZIZ(int i, String str, JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt(str, i);
            if (!InterfaceC451840Hgx.LIZ.contains(Integer.valueOf(iOptInt))) {
                C450470Hek.LIZJ("PullStrategy", "[parseValidStrategy]strategyValue not in VALID_STRATEGY so use defaultStrategy as backup,scene:" + str + " strategyValue:" + iOptInt + " defaultStrategy:" + i);
                return i;
            }
            C450470Hek.LIZIZ("PullStrategy", "[parseValidStrategy]scene:" + str + " strategyValue:" + iOptInt);
            return iOptInt;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.mo.PullStrategy", "parseValidStrategy", "java/lang/Throwable", ProfileManager.VERSION);
            C450470Hek.LIZ("PullStrategy", "[parseValidStrategy]error:" + th.getLocalizedMessage());
            C450470Hek.LIZJ("PullStrategy", "[parseValidStrategy]use defaultStrategy as backup,scene:" + str + " defaultStrategy:" + i);
            return i;
        }
    }
}
