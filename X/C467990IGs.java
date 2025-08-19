package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApkUtil;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.Properties;
import org.json.JSONObject;

/* renamed from: X.0IGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467990IGs {
    public static C467990IGs LIZLLL;
    public Properties LIZ;
    public final JSONObject LIZIZ;
    public final Context LIZJ;

    public final void LIZIZ() throws IOException {
        if (this.LIZ == null) {
            Properties properties = new Properties();
            this.LIZ = properties;
            try {
                properties.load(this.LIZJ.getAssets().open("ss.properties"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.bui1", "inpro10", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C467990IGs(Context context) {
        this.LIZJ = context;
        try {
            this.LIZIZ = LJ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.bui1", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static C467990IGs LIZJ(Context context) {
        if (LIZLLL == null) {
            synchronized (C467990IGs.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C467990IGs(context);
                }
            }
        }
        return LIZLLL;
    }

    public final Object LIZLLL(String str) {
        Object obj = null;
        try {
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject != null) {
                obj = jSONObject.get(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.bui1", "reak", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (obj != null) {
            return obj;
        }
        try {
            LIZIZ();
            Properties properties = this.LIZ;
            if (properties != null && properties.containsKey(str)) {
                obj = this.LIZ.get(str);
                return obj;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.app8.bui1", "reak", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return obj;
    }

    public static JSONObject LJ(Context context) {
        String str;
        boolean z;
        ApplicationInfo applicationInfo;
        try {
            try {
                applicationInfo = context.getApplicationInfo();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.bui1", "gapkpat", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (applicationInfo != null) {
                str = applicationInfo.sourceDir;
            } else {
                str = null;
            }
            String strLIZIZ = ApkUtil.LIZIZ(str);
            if (TextUtils.isEmpty(strLIZIZ)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strLIZIZ);
            try {
                z = !TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObject, "meta_channel"));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.app8.bui1", "chcha2val", "java/lang/Throwable", ProfileManager.VERSION);
                z = false;
            }
            if (!z) {
                return null;
            }
            return jSONObject;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.u.app8.bui1", "trlopro10fapk", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LIZ(String str, String str2) {
        Object objLIZLLL = LIZLLL(str);
        if (!(objLIZLLL instanceof String)) {
            return str2;
        }
        return (String) objLIZLLL;
    }
}
