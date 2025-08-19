package X;

import Y.AComparatorS86S0000000_35;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipInputStream;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0wH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778600wH9 {
    public final C1778610wHA LIZ;
    public final C1778550wH4 LIZIZ;

    public final File LIZLLL() {
        C1778570wH6 c1778570wH6;
        try {
            synchronized (C1778600wH9.class) {
                C1778550wH4 c1778550wH4 = this.LIZIZ;
                C1778560wH5 c1778560wH5LIZ = c1778550wH4.LIZ;
                if (c1778560wH5LIZ == null) {
                    c1778560wH5LIZ = C1778550wH4.LIZ(c1778550wH4.LIZIZ);
                    c1778550wH4.LIZ = c1778560wH5LIZ;
                }
                if (c1778560wH5LIZ != null) {
                    c1778570wH6 = c1778560wH5LIZ.LIZ;
                } else {
                    c1778570wH6 = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.met3.act8.MetaActiveManager", "getAvailableDir", "java/lang/Exception", ProfileManager.VERSION);
            c1778570wH6 = null;
        }
        if (c1778570wH6 != null) {
            File fileResolve = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(this.LIZ.LIZ(), c1778570wH6.LIZ), MiPushMessage.KEY_CONTENT);
            if (fileResolve.exists() && fileResolve.isDirectory()) {
                return fileResolve;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.0wH5] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final void LIZIZ() {
        String str;
        synchronized (C1778600wH9.class) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C1778550wH4 c1778550wH4 = this.LIZIZ;
            C1778560wH5 c1778560wH5 = c1778550wH4.LIZ;
            ?? r2 = c1778560wH5;
            if (c1778560wH5 == null) {
                C1778560wH5 c1778560wH5LIZ = C1778550wH4.LIZ(c1778550wH4.LIZIZ);
                c1778550wH4.LIZ = c1778560wH5LIZ;
                r2 = c1778560wH5LIZ;
            }
            objectRef.element = r2;
            if (r2 == 0) {
                FilesKt__UtilsKt.deleteRecursively(this.LIZ.LIZ());
                return;
            }
            C1778570wH6 c1778570wH6 = r2.LIZ;
            ArrayList arrayList = null;
            if (c1778570wH6 != null) {
                str = c1778570wH6.LIZ;
            } else {
                str = null;
            }
            List<C1778570wH6> listLIZJ = LIZJ(str, r2.LIZIZ);
            if (listLIZJ != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                Iterator it = ((ArrayList) listLIZJ).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1778570wH6) it.next()).LIZ);
                }
            }
            File fileLIZ = this.LIZ.LIZ();
            if (fileLIZ.isDirectory()) {
                File[] files = fileLIZ.listFiles();
                Intrinsics.checkExpressionValueIsNotNull(files, "files");
                for (File it2 : files) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    if (it2.isDirectory() && (arrayList == null || !arrayList.contains(it2.getName()))) {
                        FilesKt__UtilsKt.deleteRecursively(it2);
                    }
                }
            }
            if (listLIZJ != null) {
                ((C1778560wH5) objectRef.element).LIZIZ = listLIZJ;
            }
            this.LIZIZ.LIZIZ((C1778560wH5) objectRef.element);
        }
    }

    public final File LIZ(String str) throws Throwable {
        File fileResolve = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(this.LIZ.LIZ(), str), MiPushMessage.KEY_CONTENT);
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(this.LIZ.LIZ(), str), "package.zip")));
        Throwable th = null;
        try {
            C0HPK.LIZ(fileResolve, zipInputStream);
            CloseableKt.closeFinally(zipInputStream, null);
            synchronized (C1778600wH9.class) {
                this.LIZIZ.LIZJ(str);
            }
            return fileResolve;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.bd.l.livecontainer.met3.dec2.MetaDecompress", "decompressZipInputStream", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public C1778600wH9(C1778610wHA c1778610wHA, C1778550wH4 c1778550wH4) {
        this.LIZ = c1778610wHA;
        this.LIZIZ = c1778550wH4;
    }

    public static List LIZJ(String str, List list) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS86S0000000_35(0));
        Iterator it = listSortedWith.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1778570wH6) next).LIZ, str)) {
                obj = next;
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (obj != null) {
            arrayList.add(obj);
        }
        for (Object obj2 : listSortedWith) {
            if (arrayList.size() >= 4) {
                break;
            }
            if (!arrayList.contains(obj2)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
