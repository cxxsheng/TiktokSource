package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0iui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264970iui {
    public static final Map<String, String> LIZ = new ConcurrentHashMap();

    public static void LIZ(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (!file2.isFile()) {
                File[] fileArrListFiles2 = file2.listFiles();
                if (fileArrListFiles2 == null) {
                    continue;
                } else if (fileArrListFiles2.length > 5) {
                    Arrays.sort(fileArrListFiles2);
                    for (int i = 0; i < fileArrListFiles2.length - 5; i++) {
                        FileUtils.deleteFile(fileArrListFiles2[i]);
                    }
                } else {
                    return;
                }
            } else {
                FileUtils.deleteFile(file2);
            }
        }
    }

    public static void LIZIZ(String str) {
        Map<String, String> map = LIZ;
        if (!((ConcurrentHashMap) map).containsKey(str)) {
            return;
        }
        ((ConcurrentHashMap) map).remove(str);
        if (!C1264620iu9.LIZLLL()) {
            return;
        }
        final HashMap map2 = new HashMap(map);
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iuj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1264970iui.LIZJ(map2);
            }
        });
    }

    public static void LIZJ(Map<String, String> map) {
        ObjectOutputStream objectOutputStream;
        String strReplaceAll;
        try {
            Application applicationLIZJ = C1264990iuk.LIZJ();
            if (applicationLIZJ == null) {
                return;
            }
            File file = new File(C1264990iuk.LJFF(), "tags");
            if (!file.exists()) {
                file.mkdirs();
            }
            if (C442860HIb.LJ(applicationLIZJ)) {
                strReplaceAll = "main";
            } else {
                strReplaceAll = C442860HIb.LIZIZ().replaceAll(Constants.COLON_SEPARATOR, "@");
            }
            File file2 = new File(file, strReplaceAll);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("import_tag_");
            sb.append(C1264990iuk.LIZIZ());
            sb.append(".txt");
            objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(file2, StringBuilderCache.release(sb))));
            try {
                objectOutputStream.writeObject(map);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.cr.TagService", "sa", "java/lang/Throwable", ProfileManager.VERSION);
                C1266030iwQ.LIZ(objectOutputStream);
            }
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream = null;
        }
    }
}
