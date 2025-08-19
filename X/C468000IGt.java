package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.ApkUtil;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.Properties;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468000IGt {
    public static C468000IGt LIZJ;
    public final Properties LIZ = new Properties();
    public final JSONObject LIZIZ;

    public static C468000IGt LIZIZ(Context context) {
        if (LIZJ == null) {
            synchronized (C468000IGt.class) {
                if (LIZJ == null) {
                    LIZJ = new C468000IGt(context);
                }
            }
        }
        return LIZJ;
    }

    public C468000IGt(Context context) throws IOException {
        try {
            this.LIZIZ = LIZJ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ap.ttp1", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            this.LIZ.load(context.getAssets().open("ss.properties"));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.new3.ap.ttp1", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static JSONObject LIZJ(Context context) {
        String str;
        boolean z;
        ApplicationInfo applicationInfo;
        try {
            try {
                applicationInfo = context.getApplicationInfo();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.ap.ttp1", "gapkpat", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th2, "c.s.a.new3.ap.ttp1", "chcha2val", "java/lang/Throwable", ProfileManager.VERSION);
                z = false;
            }
            if (!z) {
                return null;
            }
            return jSONObject;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.new3.ap.ttp1", "trlopro10fapk", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LIZ(String str, String str2) throws JSONException {
        Object obj;
        Object obj2 = null;
        try {
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject != null) {
                obj = jSONObject.get(str);
            } else {
                Properties properties = this.LIZ;
                if (properties != null && properties.containsKey(str)) {
                    obj = this.LIZ.get(str);
                } else {
                    obj = null;
                }
            }
            Logger.debug();
            obj2 = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ap.ttp1", "reak", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!(obj2 instanceof String)) {
            return str2;
        }
        return (String) obj2;
    }
}
