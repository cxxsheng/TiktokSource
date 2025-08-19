package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0HRT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRT {
    public static boolean LIZ;
    public static String LIZIZ;

    public static File LIZ(Context context, String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            LIZ = true;
            LIZIZ = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getApplicationInfo().dataDir);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("databases");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getApplicationInfo().dataDir);
        sb2.append(str2);
        sb2.append("dbFiles");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(str2);
        sb3.append("/tmp");
        String strRelease3 = StringBuilderCache.release(sb3);
        File file = new File(strRelease);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (name.endsWith(".db") && !LIZ && !C0HRZ.LIZJ(file2.getAbsolutePath(), strRelease3, name)) {
                    return null;
                }
                if (LIZ && !TextUtils.isEmpty(LIZIZ) && LIZIZ.equals(name) && !C0HRZ.LIZJ(file2.getAbsolutePath(), strRelease3, name)) {
                    return null;
                }
            }
        }
        try {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            String str3 = File.separator;
            sb4.append(str3);
            sb4.append("db.zip");
            C0HRZ.LIZIZ(StringBuilderCache.release(sb4), strRelease3);
            C0HRZ.LJI(strRelease3);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append(str3);
            sb5.append("db.zip");
            return new File(StringBuilderCache.release(sb5));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
