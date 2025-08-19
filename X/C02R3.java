package X;

import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.File;
import java.util.concurrent.Callable;

/* renamed from: X.02R3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R3 {
    public static void LIZ(int i) {
        final File fileLIZIZ;
        if (LIZIZ(i) != null && (fileLIZIZ = LIZIZ(i)) != null && fileLIZIZ.exists()) {
            Task.callInBackground(new Callable() { // from class: X.01S0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.use99", "lam19cac4", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
    }

    public static File LIZIZ(int i) {
        String strShareDir;
        String str;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null) {
            strShareDir = null;
        } else {
            strShareDir = orNull.configService().cacheConfig().shareDir();
        }
        if (!TextUtils.isEmpty(strShareDir)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            if (i == 1) {
                str = "_qrcode_image_cache_for_invite";
            } else {
                str = "_qrcode_image_cache";
            }
            sb.append(str);
            File file = new File(strShareDir, StringBuilderCache.release(sb));
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }
}
