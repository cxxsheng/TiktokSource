package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473780IbF {
    public static void LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    Intrinsics.checkNotNull(file2);
                    LIZ(file2);
                }
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static long LIZIZ(File file) {
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(file);
            while (linkedList.size() > 0) {
                File file2 = (File) linkedList.pollLast();
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles != null) {
                            Collections.addAll(linkedList, Arrays.copyOf(fileArrListFiles, fileArrListFiles.length));
                        }
                    } else {
                        length += file2.length();
                    }
                }
            }
            return length;
        }
        return file.length();
    }
}
