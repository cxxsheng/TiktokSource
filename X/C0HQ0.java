package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;

/* renamed from: X.0HQ0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQ0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((File) obj).exists()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((File) it.next()).getAbsolutePath());
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(new File(str))));
        Throwable th = null;
        try {
            try {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (new File((String) next).exists()) {
                        arrayList3.add(next);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    File file = new File((String) it3.next());
                    zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                    zipOutputStream.setLevel(9);
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        ByteStreamsKt.copyTo(fileInputStream, zipOutputStream, 20480);
                        CloseableKt.closeFinally(fileInputStream, null);
                        zipOutputStream.flush();
                        zipOutputStream.closeEntry();
                    } finally {
                        th = th;
                    }
                }
                CloseableKt.closeFinally(zipOutputStream, null);
                return true;
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.fil.zip", "zipFilePathList", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("outputPath: ");
            sb.append(str);
            sb.append(' ');
            sb.append(e);
            LLog.LIZJ("ZipUtil", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }
}
