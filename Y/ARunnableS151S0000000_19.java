package Y;

import X.AbstractC791160Utz;
import X.C0H9K;
import X.C0VMC;
import X.C1270150j34;
import Y.AComparatorS64S0000000_10;
import android.os.Process;
import com.bytedance.common.jato.threads.ThreadCore;
import com.bytedance.common.jato.threads.ThreadInfo;
import com.bytedance.common.jato.threads.ThreadStats;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import org.json.JSONArray;

/* loaded from: classes13.dex */
public class ARunnableS151S0000000_19 implements Runnable {
    public final int $t;

    public static final void run$0(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
    }

    public static final void run$2(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS151S0000000_19(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
        EventBusWrapper.post(new Object() { // from class: X.0UFT
        });
    }

    public static final void run$4(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
        if (!C0VMC.LIZJ) {
            C0VMC.LIZIZ(false);
        }
    }

    public static final void run$3(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
        Npth.addTag("oom_java", "true");
        Npth.addTag("oom_java_time", String.valueOf(System.currentTimeMillis()));
    }

    public static final void run$5(ARunnableS151S0000000_19 aRunnableS151S0000000_19) {
        if (C1270150j34.LIZ().LIZ() == 1) {
            C0H9K.LIZ = new AbstractC791160Utz() { // from class: X.0jAJ
                public C1281950jM6 LIZ;

                @Override // X.AbstractC791160Utz
                public final void LIZ() {
                    C1281950jM6 c1281950jM6 = this.LIZ;
                    if (c1281950jM6 == null) {
                        C1281970jM8 c1281970jM8 = new C1281970jM8();
                        c1281970jM8.LIZJ = true;
                        c1281970jM8.LJFF = true;
                        C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), c1281970jM8);
                        this.LIZ = c1281950jM6LIZIZ;
                        c1281950jM6LIZIZ.start();
                        return;
                    }
                    c1281950jM6.LJIIJJI();
                }

                @Override // X.AbstractC791160Utz
                public final JSONArray LIZIZ() {
                    boolean z;
                    C1281950jM6 c1281950jM6 = this.LIZ;
                    if (c1281950jM6 == null) {
                        return null;
                    }
                    try {
                        c1281950jM6.LJIIJJI();
                        z = true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fp.at.cpu5.wat14", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(th);
                        z = false;
                    }
                    if (!z) {
                        return null;
                    }
                    List<C1282000jMB> listLJ = this.LIZ.LJ(10);
                    HashMap map = new HashMap();
                    for (C1282000jMB c1282000jMB : listLJ) {
                        map.put(c1282000jMB.LIZ, Double.valueOf(c1282000jMB.LJIILJJIL));
                    }
                    return C0H9K.LIZ(map);
                }
            };
        } else if (C1270150j34.LIZ().LIZ() == 2) {
            C0H9K.LIZ = new AbstractC791160Utz() { // from class: X.0Uu0
                public List<ThreadStats> LIZ;

                @Override // X.AbstractC791160Utz
                public final void LIZ() {
                    this.LIZ = ThreadCore.getAllThreadStats();
                }

                @Override // X.AbstractC791160Utz
                public final JSONArray LIZIZ() throws IOException {
                    List<ThreadStats> allThreadStats;
                    BufferedReader bufferedReader;
                    String line;
                    String[] strArrSplit;
                    ThreadStats next;
                    int utime;
                    List<ThreadStats> list = this.LIZ;
                    if (list != null && list.size() != 0 && (allThreadStats = ThreadCore.getAllThreadStats()) != null && allThreadStats.size() != 0) {
                        HashMap map = new HashMap();
                        long j = 0;
                        for (ThreadStats threadStats : allThreadStats) {
                            int tid = threadStats.getTid();
                            Iterator<ThreadStats> it = this.LIZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next.getTid() == tid) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (next != null) {
                                utime = next.getUtime() + next.getStime();
                            } else {
                                utime = 0;
                            }
                            int stime = (threadStats.getStime() + threadStats.getUtime()) - utime;
                            j += stime;
                            map.put(Integer.valueOf(tid), Integer.valueOf(stime));
                        }
                        PriorityQueue priorityQueue = new PriorityQueue(map.size(), new AComparatorS64S0000000_10(23));
                        priorityQueue.addAll(map.entrySet());
                        LinkedHashMap linkedHashMap = new LinkedHashMap(10);
                        int i = 0;
                        while (true) {
                            Map.Entry entry = (Map.Entry) priorityQueue.poll();
                            if (entry == null) {
                                break;
                            }
                            i++;
                            if (i <= 10) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
                        int iMyPid = Process.myPid();
                        for (Object obj : linkedHashMap.keySet()) {
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("/proc/");
                                sb.append(iMyPid);
                                sb.append("/task/");
                                sb.append(obj);
                                sb.append("/stat");
                                bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
                                try {
                                    line = bufferedReader.readLine();
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.fps", "gthusama", "java/io/IOException", ProfileManager.VERSION);
                                        CrashlyticsWrapper.logException(e);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fp.at.fps", "gthusama", "java/lang/Throwable", ProfileManager.VERSION);
                                        CrashlyticsWrapper.logException(th);
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fp.at.fps", "gthusama", "java/io/IOException", ProfileManager.VERSION);
                                                CrashlyticsWrapper.logException(e2);
                                            }
                                        }
                                        line = "";
                                        if (line.isEmpty()) {
                                        }
                                    } catch (Throwable th2) {
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                                throw th2;
                                            } catch (IOException e3) {
                                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fp.at.fps", "gthusama", "java/io/IOException", ProfileManager.VERSION);
                                                CrashlyticsWrapper.logException(e3);
                                                throw th2;
                                            }
                                        }
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedReader = null;
                            }
                            if (line.isEmpty() && (strArrSplit = line.split("\\)")[0].split("\\(")) != null && strArrSplit.length >= 2) {
                                linkedHashMap2.put(strArrSplit[1].trim(), Double.valueOf(((Integer) linkedHashMap.get(obj)).intValue() / (j * 1.0d)));
                            }
                        }
                        return C0H9K.LIZ(linkedHashMap2);
                    }
                    return null;
                }
            };
        } else if (C1270150j34.LIZ().LIZ() == 3) {
            C0H9K.LIZ = new AbstractC791160Utz() { // from class: X.0Uty
                public List<ThreadStats> LIZ;

                @Override // X.AbstractC791160Utz
                public final void LIZ() {
                    this.LIZ = ThreadCore.getAllThreadStats();
                }

                @Override // X.AbstractC791160Utz
                public final JSONArray LIZIZ() {
                    ThreadInfo[] allThreadInfo;
                    int utime;
                    List<ThreadStats> list = this.LIZ;
                    if (list == null || list.size() == 0 || (allThreadInfo = ThreadCore.getAllThreadInfo(true)) == null || allThreadInfo.length == 0) {
                        return null;
                    }
                    HashMap map = new HashMap();
                    int i = 0;
                    long j = 0;
                    for (ThreadInfo threadInfo : allThreadInfo) {
                        int tid = threadInfo.getTid();
                        Iterator<ThreadStats> it = this.LIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ThreadStats next = it.next();
                                if (next.getTid() == tid) {
                                    utime = next.getUtime() + next.getStime();
                                    break;
                                }
                            } else {
                                utime = 0;
                                break;
                            }
                        }
                        int stm = (threadInfo.getStm() + threadInfo.getUtm()) - utime;
                        j += stm;
                        map.put(threadInfo.getThreadName(), Integer.valueOf(stm));
                    }
                    PriorityQueue priorityQueue = new PriorityQueue(map.size(), new AComparatorS64S0000000_10(24));
                    priorityQueue.addAll(map.entrySet());
                    LinkedHashMap linkedHashMap = new LinkedHashMap(10);
                    while (true) {
                        Map.Entry entry = (Map.Entry) priorityQueue.poll();
                        if (entry == null) {
                            break;
                        }
                        i++;
                        if (i <= 10) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    HashMap map2 = new HashMap();
                    Iterator it2 = linkedHashMap.keySet().iterator();
                    while (it2.hasNext()) {
                        map2.put(it2.next(), Double.valueOf(((Integer) linkedHashMap.get(r8)).intValue() / (j * 1.0d)));
                    }
                    return C0H9K.LIZ(map2);
                }
            };
        }
        AbstractC791160Utz abstractC791160Utz = C0H9K.LIZ;
        if (abstractC791160Utz != null) {
            abstractC791160Utz.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startStat");
        sb.append(C1270150j34.LIZ().LIZ());
        StringBuilderCache.release(sb);
    }
}
