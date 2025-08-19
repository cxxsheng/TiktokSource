package X;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467960IGp {
    public static C467960IGp LJ;
    public static volatile boolean LJFF;
    public final JSONObject LIZ;
    public String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public static String LIZ(ContentResolver contentResolver) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        Object[] objArr = {contentResolver, "bytest_automation_info"};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1601142883);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, "bytest_automation_info");
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    public static C467960IGp LIZJ() {
        if (LJ == null) {
            LJ = new C467960IGp();
        }
        return LJ;
    }

    public C467960IGp() {
        JSONObject jSONObject;
        Context contextLJ;
        try {
            contextLJ = C1264990iuk.LJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.BytestConfig", "getConfigs", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (contextLJ != null) {
            this.LIZIZ = LIZ(contextLJ.getContentResolver());
            jSONObject = new JSONObject(this.LIZIZ);
        } else {
            jSONObject = new JSONObject();
        }
        if (jSONObject.length() != 0) {
            this.LIZ = jSONObject.optJSONObject("slardar_filter");
        } else {
            this.LIZ = null;
        }
        JSONObject jSONObject2 = this.LIZ;
        if (jSONObject2 != null) {
            "true".equals(jSONObject2.optString("gwp_asan_switch"));
            "true".equals(this.LIZ.optString("core_dump_switch"));
            this.LIZJ = "true".equals(this.LIZ.optString("is_all_exception_collected"));
            C1264610iu8.LIZJ = true;
        } else {
            this.LIZJ = false;
        }
        String strOptString = jSONObject.optString("bytrace_id_prefix");
        if (TextUtils.isEmpty(strOptString)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(Process.myPid());
            strOptString = StringBuilderCache.release(sb);
        }
        this.LIZLLL = strOptString;
    }

    public static void LIZIZ(JSONObject jSONObject) {
        JSONObject jSONObject2 = LIZJ().LIZ;
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            C1265410ivQ.LIZLLL(jSONObject, jSONObject2);
        }
    }

    public static void LIZLLL(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Object objOpt;
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!"slardar_filter".equals(next) && (objOpt = jSONObject.opt(next)) != null) {
                    try {
                        jSONObject2.put(next, objOpt);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.dumper.BytestConfig", "lo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.dumper.BytestConfig", "lo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
