package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829040WXj {
    public static String LIZ(int i) {
        boolean z;
        AhaUtil.Companion.getClass();
        String resourceEntryName = null;
        try {
            resourceEntryName = C840820Wrt.LIZJ().getResources().getResourceEntryName(i);
            if ("_".equals(resourceEntryName)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("0x");
                sb.append(Integer.toHexString(i));
                resourceEntryName = StringBuilderCache.release(sb);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.ah.uti.res2.res55", "gres4na", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (resourceEntryName != null && resourceEntryName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return String.valueOf(i);
        }
        return resourceEntryName;
    }
}
