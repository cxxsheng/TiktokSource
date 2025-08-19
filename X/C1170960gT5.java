package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170960gT5 {
    public static JSONObject LIZ(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("actionScene", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.api7.sea214", "buscei", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZJ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJumpAway ");
        sb.append(str);
        sb.append(" , ");
        sb.append((String) null);
        StringBuilderCache.release(sb);
        C1289380jY5.LJFF(1, "search", str, LIZ(null));
    }

    public static void LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess ");
        sb.append(str);
        sb.append(" , ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1289380jY5.LJI("search", str, LIZ(str2));
    }

    public static void LJ(int i, String str) {
        int i2 = 1;
        if (i != 1) {
            i2 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRequest ");
        sb.append(str);
        sb.append(" , ");
        sb.append(i2);
        sb.append(" , ");
        sb.append(i);
        StringBuilderCache.release(sb);
        C1289380jY5.LJIIJJI(i2, i, "search", str);
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        int iLIZ = C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed ");
        sb.append(str);
        sb.append(" , ");
        sb.append(str2);
        sb.append(" ， ");
        sb.append(iLIZ);
        StringBuilderCache.release(sb);
        C1289380jY5.LIZIZ(iLIZ, "search", str, LIZ(str2));
    }
}
