package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.frontendapiinterface.ApiCallResult;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C496020JQn {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public JSONObject LIZLLL;
    public int LJ;

    public final String toString() {
        AppBrandLogger.e("ApiCallResult", "Please avoid using Builder Of toString");
        return LIZ().a;
    }

    public final ApiCallResult LIZ() throws JSONException {
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, LIZIZ(this.LIZ, this.LIZIZ, this.LIZJ));
            int i = this.LJ;
            if (i != 0) {
                jSONObject.put("errCode", i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.fro1.api16", "bu", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ApiCallResult", "build", e);
        }
        return new ApiCallResult(jSONObject);
    }

    public static C496020JQn LIZLLL(String str) {
        return new C496020JQn(str, "ok");
    }

    public C496020JQn(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public static C496020JQn LIZJ(int i, String str, String str2) {
        C496020JQn c496020JQn = new C496020JQn(str, "fail");
        c496020JQn.LIZJ = str2;
        c496020JQn.LJ = i;
        return c496020JQn;
    }

    public static String LIZIZ(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(str3);
        return StringBuilderCache.release(sb2);
    }
}
