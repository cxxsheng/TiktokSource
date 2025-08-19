package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.exception.JavaPatchParseException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1G7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331301G7h extends C1FFO {
    public final File LIZIZ;
    public final C2331311G7i LIZJ;
    public final C1G7F LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2331301G7h)) {
            return false;
        }
        return C0HT2.LJFF(this.LIZIZ, ((C2331301G7h) obj).LIZIZ);
    }

    public final void LIZ(C1G7H c1g7h) {
        if (!this.LIZJ.LJFF) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2331311G7i c2331311G7i = this.LIZJ;
            c2331311G7i.getClass();
            c1g7h.LIZIZ("parse_patch_io");
            if (!C0HT2.LJI(c2331311G7i.LJ)) {
                File file = new File(c2331311G7i.LJ, "patch_classes_methods.txt");
                if (C0HT2.LJII(file)) {
                    try {
                        Map<String, Map<String, Set<String>>> mapLIZIZ = C2331311G7i.LIZIZ(file);
                        Map<String, Map<String, Set<String>>> mapLIZIZ2 = C2331311G7i.LIZIZ(c2331311G7i.LIZ());
                        ArrayList arrayList = null;
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(c2331311G7i.LJ, "added_classes.txt")));
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else if (!TextUtils.isEmpty(line)) {
                                        arrayList2.add(line);
                                    }
                                }
                                arrayList = arrayList2;
                            } catch (Throwable th) {
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.reparo.co.com.ut.FileUtils", "readAsArray", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.reparo.co.com.ut.FileUtils", "readAsArray", "java/lang/Throwable", ProfileManager.VERSION);
                                            th.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } finally {
                                    bufferedReader.close();
                                }
                            }
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.reparo.co.com.ut.FileUtils", "readAsArray", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        c2331311G7i.LIZJ = arrayList;
                        c1g7h.LIZ("parse_patch_io");
                        c1g7h.LIZIZ("parse_patch_load");
                        C19518311Hu c19518311HuLIZJ = c2331311G7i.LIZJ(mapLIZIZ, true);
                        ((HashMap) c2331311G7i.LIZ).putAll(c19518311HuLIZJ.LIZ);
                        ((ArrayList) c2331311G7i.LIZIZ).addAll(c19518311HuLIZJ.LIZIZ);
                        List<Object> list = c2331311G7i.LIZLLL;
                        ArrayList arrayList3 = new ArrayList();
                        for (C1G80 c1g80 : ((HashMap) c2331311G7i.LIZJ(mapLIZIZ2, false).LIZ).values()) {
                            if (c1g80 != null) {
                                List<Method> list2 = c1g80.LIZJ;
                                if (list2 != null && !((ArrayList) list2).isEmpty()) {
                                    arrayList3.addAll(list2);
                                }
                                List<Constructor> list3 = c1g80.LIZIZ;
                                if (list3 != null && !((ArrayList) list3).isEmpty()) {
                                    arrayList3.addAll(list3);
                                }
                            }
                        }
                        ((ArrayList) list).addAll(arrayList3);
                        c2331311G7i.LJFF = true;
                        c1g7h.LIZ("parse_patch_load");
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (C21750819xf.LJ && jCurrentTimeMillis2 >= 300) {
                            C21750819xf.LJ = false;
                            return;
                        }
                        return;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.JavaPatchInfoParser", "pa", "java/io/IOException", ProfileManager.VERSION);
                        throw new JavaPatchParseException("loadPatchConfig failed", e, 111);
                    }
                }
                throw new JavaPatchParseException("Failed to parse java patch, patch_classes_methods.txt not exist", 107);
            }
            throw new JavaPatchParseException("Failed to parse java patch, java patch root dir is empty", 106);
        }
    }

    public C2331301G7h(File file, C1G7F c1g7f) {
        this.LIZIZ = file;
        this.LIZJ = new C2331311G7i(file);
        this.LIZLLL = c1g7f;
    }
}
