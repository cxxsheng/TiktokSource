package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0H8L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8L {
    public final Map<String, List<Integer>> LIZ;
    public final ReentrantReadWriteLock LIZIZ;
    public final int LIZJ;

    public final Map<String, List<Integer>> LIZIZ() {
        File file = new File("/proc/" + this.LIZJ + "/task");
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                C1261240ioh.LIZIZ("Cannot list thread directories", new Object[0]);
                return null;
            }
            HashMap map = new HashMap(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                if (file2 != null) {
                    try {
                        int iLIZ = C0H8N.LIZ(file2.getName(), 0);
                        String strLIZ = C0H8G.LIZ(new File(file2, "comm"));
                        if (iLIZ > 0 && strLIZ != null && !strLIZ.startsWith("#")) {
                            if (!TextUtils.isEmpty(strLIZ)) {
                                strLIZ = strLIZ.replaceAll("\\d+", "*");
                            }
                            List list = (List) map.get(strLIZ);
                            if (list != null) {
                                list.add(Integer.valueOf(iLIZ));
                            } else {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Integer.valueOf(iLIZ));
                                map.put(strLIZ, arrayList);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.thr2.ThreadIdFetcher", "parseThreadDirectory", "java/lang/Exception", ProfileManager.VERSION);
                        C1261240ioh.LIZIZ("Failed to read thread name for dir: " + file2, new Object[0]);
                    }
                }
            }
            return map;
        }
        C1261240ioh.LIZIZ("Thread directory not found for pid: " + this.LIZJ, new Object[0]);
        return null;
    }

    public final List<Integer> LIZ(String str) {
        List<Integer> listEmptyList;
        if (str == null) {
            return Collections.emptyList();
        }
        this.LIZIZ.readLock().lock();
        try {
            List list = (List) ((HashMap) this.LIZ).get(str);
            if (list != null) {
                listEmptyList = new ArrayList<>(list);
            } else {
                listEmptyList = Collections.emptyList();
            }
            return listEmptyList;
        } finally {
            this.LIZIZ.readLock().unlock();
        }
    }

    public C0H8L(int i) {
        ReentrantReadWriteLock.WriteLock writeLock;
        Map<String, List<Integer>> mapLIZIZ;
        HashMap map = new HashMap();
        this.LIZ = map;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZIZ = reentrantReadWriteLock;
        this.LIZJ = i;
        reentrantReadWriteLock.writeLock().lock();
        try {
            try {
                mapLIZIZ = LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.thr2.ThreadIdFetcher", "refreshCache", "java/lang/Exception", ProfileManager.VERSION);
                C1261240ioh.LIZIZ(O.C("Refresh failed: ", e.getMessage()), new Object[0]);
            }
            if (mapLIZIZ != null) {
                map.clear();
                map.putAll(mapLIZIZ);
                System.currentTimeMillis();
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                writeLock = this.LIZIZ.writeLock();
            }
            writeLock.unlock();
        } catch (Throwable th) {
            this.LIZIZ.writeLock().unlock();
            throw th;
        }
    }
}
