package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205350hMY {
    public static final File LIZIZ(Keva keva) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = new File(applicationContext.getApplicationInfo().dataDir, "files");
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva/repo/");
        sb.append(keva.name());
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        return file;
    }

    public static final void LIZ(Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        keva.erase(key);
        try {
            File fileLIZIZ = LIZIZ(keva);
            if (fileLIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(key);
                sb.append(".sgv");
                File file = new File(fileLIZIZ, StringBuilderCache.release(sb));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea153", "erasg", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "erase sgv error", e);
        }
    }
}
