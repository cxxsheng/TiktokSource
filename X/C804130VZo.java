package X;

import android.content.Context;
import android.os.SystemClock;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804130VZo {
    public static final Map<String, C804150VZq> LIZ = new ConcurrentHashMap(4);

    public static void LIZ(String str, String str2, String str3, String str4, String str5, AbstractC804180VZt abstractC804180VZt) {
        String str6;
        String str7 = "";
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        C804160VZr c804160VZr = new C804160VZr(str6);
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null) {
            c804160VZr.LIZIZ = -11;
            c804160VZr.LIZJ = "not set TTAccountConfig";
            abstractC804180VZt.LIZ(c804160VZr, false);
            return;
        }
        Context applicationContext = tTAccountConfig.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "ttAccountConfig.applicationContext");
        if (str4.equals(applicationContext.getPackageName())) {
            c804160VZr.LIZIZ = -8;
            c804160VZr.LIZJ = "clientPkg illegal";
            abstractC804180VZt.LIZ(c804160VZr, false);
        } else {
            String strLIZIZ = C0H84.LIZIZ(C0H84.LIZ(tTAccountConfig.getApplicationContext(), str4));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (str5 != null) {
                str7 = str5;
            }
            TTTokenManager.LJ(new C804110VZm(new C804160VZr(str7), jElapsedRealtime, str, str2, str3, str4, strLIZIZ, str5, abstractC804180VZt));
        }
    }
}
