package X;

import com.bytedance.ies.cutsame.util.FileUtils;
import java.io.File;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098990eb0 {
    public static final C1098990eb0 LIZ = new C1098990eb0();
    public static boolean LIZIZ;
    public static List<File> LIZJ;
    public static long LIZLLL;

    public final synchronized void LIZIZ() {
        File file = new File(C1097480eYZ.LIZ);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "file.listFiles()");
            List<File> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: X.02QM
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                }
            }));
            LIZJ = mutableList;
            if (mutableList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("files");
                mutableList = null;
            }
            Iterator<T> it = mutableList.iterator();
            while (it.hasNext()) {
                LIZLLL += ((File) it.next()).length();
            }
            LIZIZ = true;
        }
    }

    public final synchronized void LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!LIZIZ) {
            LIZIZ();
        }
        File file = new File(path);
        if (file.exists()) {
            List<File> list = LIZJ;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("files");
                list = null;
            }
            list.add(file);
            LIZLLL += file.length();
            while (LIZLLL > 1048576000) {
                List<File> list2 = LIZJ;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("files");
                    list2 = null;
                }
                File file2 = list2.get(0);
                long length = file2.length();
                FileUtils.LIZ.getClass();
                FileUtils.LJIIIZ(file2);
                LIZLLL -= length;
                List<File> list3 = LIZJ;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("files");
                    list3 = null;
                }
                list3.remove(0);
            }
        }
    }

    public final synchronized boolean LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!LIZIZ) {
            LIZIZ();
        }
        List<File> list = LIZJ;
        List<File> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("files");
            list = null;
        }
        for (File file : list) {
            if (Intrinsics.areEqual(file.getPath(), path) && file.exists()) {
                file.setLastModified(System.currentTimeMillis());
                List<File> list3 = LIZJ;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("files");
                    list3 = null;
                }
                list3.remove(file);
                List<File> list4 = LIZJ;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("files");
                } else {
                    list2 = list4;
                }
                list2.add(file);
                return true;
            }
        }
        return false;
    }
}
