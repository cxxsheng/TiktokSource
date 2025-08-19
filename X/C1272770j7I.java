package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Collections;

/* renamed from: X.0j7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272770j7I {
    public static void LIZ(long j, File file, File file2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(j);
        sb.append("temp.hprof");
        File file3 = new File(file, StringBuilderCache.release(sb));
        File file4 = new File(file, "scal_memory.hprof");
        try {
            InterfaceC1272800j7L interfaceC1272800j7L = C1272820j7N.LIZIZ;
            if (interfaceC1272800j7L != null) {
                interfaceC1272800j7L.LIZ(file3.getAbsolutePath());
            }
            long j2 = 900;
            while (!file3.exists()) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lib.blade.mem.ScalpelMemoryDumper", "syncDump", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
                j2--;
                if (j2 <= 0) {
                    break;
                }
            }
            C1273100j7p c1273100j7p = C1273100j7p.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tempFile exists ");
            sb2.append(file3.exists());
            c1273100j7p.log("ScalpelMemoryDumper", StringBuilderCache.release(sb2));
            if (file3.exists()) {
                InterfaceC1272800j7L interfaceC1272800j7L2 = C1272820j7N.LIZIZ;
                if (interfaceC1272800j7L2 != null) {
                    interfaceC1272800j7L2.LIZIZ(file3.getAbsolutePath(), file4.getAbsolutePath());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("miniFile exists ");
            sb3.append(file4.exists());
            c1273100j7p.log("ScalpelMemoryDumper", StringBuilderCache.release(sb3));
            if (file4.exists()) {
                C444890HPw.LIZIZ(file.getAbsolutePath(), file2.getName(), Collections.singletonList(file4.getAbsolutePath()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lib.blade.mem.ScalpelMemoryDumper", "dumhp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
