package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPS {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(File fileOrDirectory) {
        long length;
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        long j = 0;
        if (!fileOrDirectory.exists()) {
            return 0L;
        }
        if (fileOrDirectory.isDirectory()) {
            File[] fileArrListFiles = fileOrDirectory.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    Intrinsics.checkNotNull(file);
                    length = LIZ(file);
                } else {
                    length = file.length();
                }
                j += length;
            }
            return j;
        }
        return fileOrDirectory.length();
    }

    public static boolean LIZIZ(File fileOrDirectory) {
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        if (fileOrDirectory.isDirectory()) {
            File[] fileArrListFiles = fileOrDirectory.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file.isDirectory()) {
                        Intrinsics.checkNotNull(file);
                        LIZIZ(file);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileOrDirectory);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileOrDirectory);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileOrDirectory);
    }
}
