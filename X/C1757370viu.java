package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.FilesKt__UtilsKt;

/* renamed from: X.0viu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757370viu {
    public static InputStream LIZ(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                try {
                    return new FileInputStream(file);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.tem.tem7", "ginpstr1bpat", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.w("TemplateLoader", "getInputStreamByPath: create fis fail");
                    return null;
                }
            }
            BdpLogger.w("TemplateLoader", "file is not a file, delete whatever");
            try {
                FilesKt__UtilsKt.deleteRecursively(file);
                return null;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.one1.met3.bas1.tem.tem7", "ginpstr1bpat", "java/io/IOException", ProfileManager.VERSION);
                return null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInputStreamByPath: file ");
        sb.append(str);
        sb.append(" is not exist");
        BdpLogger.w("TemplateLoader", StringBuilderCache.release(sb));
        return null;
    }
}
