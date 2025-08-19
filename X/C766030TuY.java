package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766030TuY {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("mvtheme");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(str);
        sb.append("contact_video");
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        return strRelease;
    }

    public static FileInputStream LIZIZ(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists()) {
            if (!file.isDirectory()) {
                if (file.canRead()) {
                    return new FileInputStream(file);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("File '");
                sb.append(file);
                sb.append("' cannot be read");
                throw new IOException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("File '");
            sb2.append(file);
            sb2.append("' exists but is a directory");
            throw new IOException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("File '");
        sb3.append(file);
        sb3.append("' does not exist");
        throw new FileNotFoundException(StringBuilderCache.release(sb3));
    }
}
