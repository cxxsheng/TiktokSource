package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;

/* renamed from: X.0HN0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HN0 {
    public static boolean LIZ(Context context) {
        if (context != null && !TextUtils.isEmpty("com.ss.android.article.news") && !TextUtils.isEmpty("com.ss.android.article.news")) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.ss.android.article.news", 1) != null) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }
}
