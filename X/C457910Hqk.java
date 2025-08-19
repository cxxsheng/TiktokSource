package X;

import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;

/* renamed from: X.0Hqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457910Hqk {
    public static ApplicationInfo LIZ(ApplicationInfo applicationInfo) {
        String str;
        if (applicationInfo != null && applicationInfo.packageName != null && (str = applicationInfo.sourceDir) != null && str.length() != 0) {
            int iHashCode = Process.myUserHandle().hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/data/user/");
            sb.append(iHashCode);
            sb.append("/");
            String strRelease = StringBuilderCache.release(sb);
            String str2 = applicationInfo.sourceDir;
            if (!str2.startsWith(strRelease)) {
                int iLJFF = C457880Hqh.LJFF(applicationInfo.packageName);
                String strLJIIL = C458640Hrv.LJIIL(iLJFF, applicationInfo.packageName);
                if (TextUtils.isEmpty(strLJIIL)) {
                    return applicationInfo;
                }
                applicationInfo.sourceDir = strLJIIL;
                applicationInfo.publicSourceDir = strLJIIL;
                try {
                    if (C02TL.LIZIZ(applicationInfo, "scanSourceDir") == null) {
                        C02TL.LJ(applicationInfo, "scanSourceDir", strLJIIL);
                    }
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                String str3 = applicationInfo.publicSourceDir;
                try {
                    if (C02TL.LIZIZ(applicationInfo, "scanPublicSourceDir") == null) {
                        C02TL.LJ(applicationInfo, "scanPublicSourceDir", str3);
                    }
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                applicationInfo.nativeLibraryDir = C458640Hrv.LJII(applicationInfo.packageName, iLJFF);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FixMultiUserUtils fixApplicationInfo after, old sourceDir=");
                sb2.append(str2);
                sb2.append(", new sourceDir=");
                sb2.append(strLJIIL);
                MiraLogger.LIZJ("mira/file", StringBuilderCache.release(sb2));
            }
            return applicationInfo;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FixMultiUserUtils fixApplicationInfo check valid failed, info=");
        sb3.append(applicationInfo);
        MiraLogger.LIZIZ("mira/file", StringBuilderCache.release(sb3), null);
        return applicationInfo;
    }
}
