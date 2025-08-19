package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0fe6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139350fe6 {
    public static Context LIZJ;
    public static final C1139360fe7 LIZLLL = new AbstractC938810aQe<C1139350fe6>() { // from class: X.0fe7
        @Override // X.AbstractC938810aQe
        public final C1139350fe6 LIZ() {
            return new C1139350fe6();
        }
    };
    public InterfaceC1138520fcl LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final InterfaceC1138520fcl LIZ() {
        if (!this.LIZIZ.get()) {
            synchronized (this.LIZIZ) {
                if (this.LIZIZ.compareAndSet(false, true)) {
                    this.LIZ = new C1138510fck();
                }
            }
        }
        return this.LIZ;
    }

    public static C1139350fe6 LIZIZ(Context context) {
        LIZJ = context.getApplicationContext();
        return LIZLLL.LIZIZ();
    }

    public final void LJ(String str) {
        try {
            LIZLLL(Uri.parse(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.launchlog.LaunchLogManager", "upi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Map LIZJ(Uri uri) {
        Uri uri2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (uri != null) {
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str)) {
                    linkedHashMap.put(str, uri.getQueryParameter(str));
                }
            }
            String queryParameter = uri.getQueryParameter("params_url");
            if (!TextUtils.isEmpty(queryParameter) && (uri2 = Uri.parse(queryParameter)) != null) {
                for (String str2 : uri2.getQueryParameterNames()) {
                    if (!TextUtils.isEmpty(str2)) {
                        linkedHashMap.put(str2, uri2.getQueryParameter(str2));
                    }
                }
            }
            linkedHashMap.put("launchlog_protocol", uri.getScheme());
            linkedHashMap.put("launchlog_authority", uri.getAuthority());
            linkedHashMap.put("launchlog_path", uri.getPath());
        }
        return linkedHashMap;
    }

    public final void LIZLLL(Uri uri) {
        int i;
        try {
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("needlaunchlog", false);
            try {
                i = KevaSpAopHook.getSharedPreferences(LIZJ, "KEY_NEED_UPLOAD_LAUNCHLOG", 0).getInt("json_data", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.launchlog.LaunchLogManager", "getLaunchlogSetting", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                i = 0;
            }
            if (booleanQueryParameter && i > 0) {
                Map<String, String> mapLIZJ = LIZJ(uri);
                if (LIZ() != null) {
                    LIZ().onEvent(mapLIZJ);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.launchlog.LaunchLogManager", "upi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
