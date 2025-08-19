package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0HRU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRU {
    public static File LIZ(Context context) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getApplicationInfo().dataDir);
        sb.append("/shared_prefs");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getApplicationInfo().dataDir);
        sb2.append("/spFiles");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(File.separator);
        sb3.append("/tmp");
        String strRelease3 = StringBuilderCache.release(sb3);
        File file = new File(strRelease);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                String name = file2.getName();
                if (name.endsWith(".xml") && !C0HRZ.LIZJ(file2.getAbsolutePath(), strRelease3, name)) {
                    return null;
                }
            }
        }
        try {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            String str = File.separator;
            sb4.append(str);
            sb4.append("sp.zip");
            C0HRZ.LIZIZ(StringBuilderCache.release(sb4), strRelease3);
            C0HRZ.LJI(strRelease3);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append(str);
            sb5.append("sp.zip");
            return new File(StringBuilderCache.release(sb5));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
