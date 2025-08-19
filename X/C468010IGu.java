package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.paas.ApkUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.Properties;
import org.json.JSONObject;

/* renamed from: X.0IGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468010IGu {
    public static C468010IGu LIZLLL;
    public Properties LIZ;
    public final JSONObject LIZIZ;
    public final Context LIZJ;

    public final String LIZ() {
        Object obj;
        JSONObject jSONObject;
        try {
            jSONObject = this.LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.paa.liv36", "reak", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (jSONObject != null) {
            obj = jSONObject.get("LIVESDK_VERSION");
        } else {
            obj = null;
        }
        if (obj == null) {
            try {
                LIZIZ();
                Properties properties = this.LIZ;
                if (properties != null && properties.containsKey("LIVESDK_VERSION")) {
                    obj = this.LIZ.get("LIVESDK_VERSION");
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.paa.liv36", "reak", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (!(obj instanceof String)) {
            return "";
        }
        return (String) obj;
    }

    public final void LIZIZ() throws IOException {
        if (this.LIZ == null) {
            Properties properties = new Properties();
            this.LIZ = properties;
            try {
                properties.load(this.LIZJ.getAssets().open("live_build_info.properties"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.paa.liv36", "inpro10", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C468010IGu(Context context) {
        this.LIZJ = context;
        try {
            this.LIZIZ = LIZJ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.paa.liv36", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
                CatcherTrace.reportThrowable(th, "c.b.a.li.paa.liv36", "gapkpat", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th2, "c.b.a.li.paa.liv36", "chcha2val", "java/lang/Throwable", ProfileManager.VERSION);
                z = false;
            }
            if (!z) {
                return null;
            }
            return jSONObject;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.paa.liv36", "trlopro10fapk", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
