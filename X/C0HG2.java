package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0HG2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HG2 {
    public static boolean LIZ(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            try {
                String strLIZ = C0HG1.LIZ(str);
                BdpLogger.d("StarkMD5Helper", String.format("md5 (%s); file_md5 (%s)", str2, strLIZ));
                boolean zStartsWith = strLIZ.startsWith(str2);
                if (!zStartsWith) {
                    File file = new File(str);
                    if (file.exists()) {
                        BdpLogger.e("StarkMD5Helper", "MD5 check failed, delete game apk");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
                return zStartsWith;
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.ut.sta102", "chmd5anddelifnot1mat", "java/lang/Error", ProfileManager.VERSION);
                BdpLogger.e("StarkMD5Helper", String.format("md5 StackOverflowError! %s", e));
                return false;
            }
        }
        BdpLogger.e("StarkMD5Helper", "MD5 is empty! It should not happen. File md5 check failed.");
        return false;
    }
}
