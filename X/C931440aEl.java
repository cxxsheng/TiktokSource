package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931440aEl {
    public static final AtomicBoolean LIZ = new AtomicBoolean();
    public static volatile Boolean LIZIZ;
    public static volatile Boolean LIZJ;
    public static volatile Boolean LIZLLL;

    public static void LIZIZ() {
        try {
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null && !LIZ.getAndSet(true)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sdk_aid", 1729);
                jSONObject.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, iMiddleWareHostContext.getVersionName());
                jSONObject.put("update_version_code", String.valueOf(iMiddleWareHostContext.getUpdateVersionCode()));
                jSONObject.put("os_version", Build.VERSION.RELEASE);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("sdk_session_launch", jSONObject, "com.bytedance.android.live.core.launch.LaunchMonitor", "com.bytedance.android.live.core.launch.LaunchMonitor", "reportSessionLaunch", "()V", ProfileManager.VERSION);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.lau.lau4", "rseslau", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(boolean z) {
        String str;
        Boolean bool = LIZLLL;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        LIZLLL = Boolean.valueOf(z);
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_live_page", str);
        try {
            Npth.addTags(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.lau.lau4", "selivpagnptag", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZLLL(boolean z) {
        String str;
        Boolean bool = LIZIZ;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        LIZIZ = Boolean.valueOf(z);
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_live_streaming", str);
        try {
            Npth.addTags(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.lau.lau4", "sestr35nptag", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJ(boolean z) {
        String str;
        Boolean bool = LIZJ;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        LIZJ = Boolean.valueOf(z);
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_live_watching", str);
        try {
            Npth.addTags(map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.lau.lau4", "sewat3nptag", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZ(long j, List list, Map map) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("task_exe_thread", "WorkThread");
            Iterator it = ((ArrayList) list).iterator();
            String strC = "";
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 != null) {
                    new StringBuilder();
                    if (strC.length() == 0) {
                        str = "";
                    } else {
                        str = ", ";
                    }
                    strC = O.C(strC, str, str2);
                }
            }
            jSONObject.put("exe_tasks", strC);
            HashMap map2 = (HashMap) map;
            Set<String> setKeySet = map2.keySet();
            JSONObject jSONObject2 = new JSONObject();
            for (String str3 : setKeySet) {
                jSONObject2.put(str3, map2.get(str3));
            }
            jSONObject.put("task_duration", jSONObject2);
            jSONObject.put("exception_task", "");
            jSONObject.put("exception_msg", "");
            jSONObject.put("duration", j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.lau.lau4", "mo", "java/lang/Exception", ProfileManager.VERSION);
        }
        C936910aNa.LJFF(j, "ttlive_sdk_launch", jSONObject);
    }
}
