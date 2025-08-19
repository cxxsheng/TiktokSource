package com.bytedance.android.ec.core.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ECColorUtils {
    public static final ECColorUtils INSTANCE = new ECColorUtils();

    public static Integer LIZIZ(String str) {
        boolean z;
        String strRelease;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            return null;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str;
            }
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
            return numValueOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecc5", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("an error occurs when parsing color ");
            sb2.append(str);
            ECExceptionMonitor.ensureNotReachHere(e, StringBuilderCache.release(sb2));
            return numValueOf;
        }
    }

    public static int LIZ(String str, int i) {
        String strRelease;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = str;
                }
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecc5", "pacol", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("an error occurs when parsing color ");
                sb2.append(str);
                ECExceptionMonitor.ensureNotReachHere(e, StringBuilderCache.release(sb2));
                return i;
            }
        }
        return i;
    }
}
