package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271880j5r {
    public static final String[] LIZIZ = {"uid", "user_id", "author_id", "target_user_ud", "to_user_id", "from_user_id", "push_user_id", "share_user_id", "star_uid"};
    public static volatile C1271880j5r LIZJ;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public C1271880j5r() {
        Keva repo = Keva.getRepo("aweme_network");
        repo.getBoolean("strict_mode", false);
        repo.getBoolean("request_with_compile_mode", false);
    }

    public static C1271880j5r LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1271880j5r.class) {
                if (LIZJ == null) {
                    LIZJ = new C1271880j5r();
                }
            }
        }
        return LIZJ;
    }

    public static void LIZLLL(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        jSONObject.put("pages", C440620H9l.LIZ());
        TerminalMonitor.monitorCommonLog("log_miss_sec_uid", jSONObject);
    }

    public static void LIZ(String str) {
        try {
            Reflect.on(Reflect.on("com.ss.android.ugc.aweme.secuid.SecUidDialogController").call("getInstance").get()).call("addJsUrlToCache", new Class[]{String.class}, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sec3", "ajsurtca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final String LIZJ(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("0", str) && !TextUtils.equals(GeckoXAdapter.INVALID_BUCKET_ID, str)) {
            return this.LIZ.get(str);
        }
        return null;
    }

    public final void LJI(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("0", str) && !TextUtils.equals(GeckoXAdapter.INVALID_BUCKET_ID, str) && !TextUtils.isEmpty(str2)) {
            this.LIZ.put(str, str2);
        }
    }

    public static void LJFF(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject.length() > 0) {
            try {
                for (String str2 : LIZIZ) {
                    String strOptString = jSONObject.optString(str2);
                    new StringBuilder();
                    String strOptString2 = jSONObject.optString(O.C("sec_", str2));
                    if (!TextUtils.isEmpty(strOptString) && !"null".equalsIgnoreCase(strOptString) && (TextUtils.isEmpty(strOptString2) || "null".equalsIgnoreCase(strOptString2))) {
                        LIZLLL(str);
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sec3", "mo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJ(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            try {
                LIZLLL(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sec3", "mo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
