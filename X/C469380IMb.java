package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;

/* renamed from: X.0IMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469380IMb {
    public static int LIZ = 112;
    public static TTVideoEngineLogListener LIZIZ = null;
    public static int LIZJ = 116;

    public static void LIZIZ(Throwable th) {
        if (((LIZ >> 1) & 1) == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZJ(String str, String str2) {
        if (((LIZJ >> 6) & 1) == 1) {
            LIZ(str, str2);
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (((LIZJ >> 2) & 1) == 1) {
            LIZ(str, str2);
        }
    }

    public static void LIZ(String str, String str2) {
        if (LIZIZ != null && !TextUtils.isEmpty(str2)) {
            TTVideoEngineLogListener tTVideoEngineLogListener = LIZIZ;
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TTVideoEngine: tag = ");
                sb.append(str);
                sb.append(";  ");
                sb.append(str2);
                str2 = StringBuilderCache.release(sb);
            }
            tTVideoEngineLogListener.consoleLog(str2);
        }
    }
}
