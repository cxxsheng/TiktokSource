package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C698002hD implements InterfaceC1889180z9V {
    public static final C698002hD LIZIZ = new C698002hD();
    public int LIZ = 5;

    @Override // X.InterfaceC1889180z9V
    public final int getMinimumLoggingLevel() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1889180z9V
    public final void setMinimumLoggingLevel(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC1889180z9V
    public final boolean isLoggable(int i) {
        if (this.LIZ <= i) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1889180z9V
    public final void LIZ(String str, String str2) {
        LIZLLL(str, str2);
    }

    @Override // X.InterfaceC1889180z9V
    public final void d(String str, String str2) {
        LIZLLL(str, str2);
    }

    @Override // X.InterfaceC1889180z9V
    public final void i(String str, String str2) {
        LIZLLL(str, str2);
    }

    @Override // X.InterfaceC1889180z9V
    public final void v(String str, String str2) {
        LIZLLL(str, str2);
    }

    @Override // X.InterfaceC1889180z9V
    public final void w(String str, String str2) {
        LIZLLL(str, str2);
    }

    public final void LIZLLL(String str, String str2) {
        if (!LIZJ(str)) {
            LIZJ(str2);
        }
    }

    @Override // X.InterfaceC1889180z9V
    public final void e(String str, String str2) {
        if (str2 != null) {
            if (str2.contains("init FrescoTTNetFetcher")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init FrescoTTNetFetcher ");
                sb.append(Log.getStackTraceString(new Throwable()));
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            }
            if (str2.contains("Fresco has already been initialized!")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Fresco has already been initialized! ");
                sb2.append(Log.getStackTraceString(new Throwable()));
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
        }
        LIZLLL(str, str2);
    }

    @Override // X.InterfaceC1889180z9V
    public final void LIZIZ(String str, String str2, Throwable th) {
        LJ(str, str2, th);
    }

    @Override // X.InterfaceC1889180z9V
    public final void d(String str, String str2, Throwable th) {
        LJ(str, str2, th);
    }

    @Override // X.InterfaceC1889180z9V
    public final void i(String str, String str2, Throwable th) {
        LJ(str, str2, th);
    }

    @Override // X.InterfaceC1889180z9V
    public final void v(String str, String str2, Throwable th) {
        LJ(str, str2, th);
    }

    public final void LJ(String str, String str2, Throwable th) {
        if (!LIZJ(str) && !LIZJ(str2) && th != null && th.getMessage() != null) {
            th.getMessage().getClass();
        }
    }

    @Override // X.InterfaceC1889180z9V
    public final void e(String str, String str2, Throwable th) {
        LJ(str, str2, th);
        if (str2 != null && str2.contains("Malformed escape pair")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageEncryptUtils failed:");
            sb.append(str2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1889180z9V
    public final void w(String str, String str2, Throwable th) throws JSONException {
        String string;
        LJ(str, str2, th);
        if (th instanceof IllegalStateException) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!LIZJ(str2)) {
                    jSONObject.put("errorField", str2);
                }
                if (th != null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    try {
                        th.printStackTrace(printWriter);
                        string = stringWriter.toString();
                    } finally {
                        printWriter.close();
                    }
                } else {
                    string = "";
                }
                jSONObject.put("errorDesc", string);
                jSONObject.put("status", 1);
                TerminalMonitor.monitorCommonLog("aweme_image_error_log", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.fre24", "w", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
