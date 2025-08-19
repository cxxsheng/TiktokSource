package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.gkfs.io.GkFSFileInputStream;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0q5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540770q5Y {
    public final File LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C1540770q5Y(File file) {
        this.LIZ = file;
    }

    public final String LIZJ(String str) {
        return LIZIZ(this.LIZ, str).getAbsolutePath();
    }

    public final boolean LIZ(String str) {
        File file = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res");
        sb.append(File.separator);
        sb.append(str);
        return new File(file, StringBuilderCache.release(sb)).exists();
    }

    public final InputStream LIZLLL(String str) throws IOException {
        File fileLIZIZ = LIZIZ(this.LIZ, str);
        String path = fileLIZIZ.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
        if (StringsKt__StringsJVMKt.endsWith$default(path, ".gkfsf", false, 2, null)) {
            if (fileLIZIZ.exists()) {
                return new GkFSFileInputStream(fileLIZIZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileLIZIZ.getAbsolutePath());
            sb.append(" not exists!");
            throw new IOException(StringBuilderCache.release(sb));
        }
        return new FileInputStream(fileLIZIZ);
    }

    public final File LIZIZ(File file, String str) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res");
        sb.append(File.separator);
        sb.append(str);
        File file2 = new File(file, StringBuilderCache.release(sb));
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            if (AppSettingsManager.inst().isCheckFileBrokenNew() && file2.exists()) {
                try {
                    C1560420qbF.LIZ(file2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gec5.loa.FileLoader", "getBundleFile", "java/lang/Throwable", ProfileManager.VERSION);
                    C1560420qbF.LJFF(file2, this.LIZIZ, this.LIZJ, str);
                    C1560420qbF.LIZJ(file);
                    throw new IOException("file was broken");
                }
            }
            return file2.getCanonicalFile();
        }
        throw new IOException("file not found");
    }
}
