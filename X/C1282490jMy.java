package X;

import Y.AComparatorS80S0000000_27;
import android.os.Process;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.apm6.cpu.exception.StateType;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282490jMy extends AbstractC1282450jMu {
    public final List<Double> LIZIZ;
    public final List<C1282530jN2> LIZJ;
    public final List<C1282530jN2> LIZLLL;
    public final C1282500jMz LJ;
    public C1282330jMi LJFF;
    public long LJI;
    public boolean LJII;

    @Override // X.InterfaceC1282470jMw
    public final StateType provideType() {
        return StateType.THREAD_DETECT;
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZJ() {
        super.LIZJ();
        LJFF();
    }

    public final void LJFF() {
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
        ((CopyOnWriteArrayList) this.LIZLLL).clear();
        ((CopyOnWriteArrayList) this.LIZJ).clear();
        this.LJI = 0L;
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZJ(this.LJ);
    }

    public final void LJ() {
        String str;
        StringBuilder sb;
        String str2;
        String[] strArrSplit;
        long j;
        int i = 1000;
        if (((CopyOnWriteArrayList) this.LIZJ).isEmpty()) {
            int iMyPid = Process.myPid();
            List<C1282530jN2> list = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("/proc/");
            sb2.append(iMyPid);
            sb2.append("/task/");
            File[] fileArrListFiles = new File(StringBuilderCache.release(sb2)).listFiles();
            long jLIZ = C714102jo.LIZ();
            int length = fileArrListFiles.length;
            int i2 = 0;
            BufferedReader bufferedReader = null;
            while (i2 < length) {
                try {
                    String path = fileArrListFiles[i2].getPath();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(path);
                    sb3.append("/stat");
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb3))), i);
                    try {
                        String line = bufferedReader2.readLine();
                        int iLastIndexOf = line.lastIndexOf(41);
                        String strSubstring = line.substring(0, iLastIndexOf);
                        String strSubstring2 = line.substring(iLastIndexOf + 4);
                        int iIndexOf = strSubstring.indexOf(40);
                        int iIntValue = Integer.valueOf(strSubstring.substring(0, iIndexOf - 1)).intValue();
                        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                        String[] strArrSplit2 = strSubstring2.split(" ");
                        long j2 = Long.parseLong(strArrSplit2[10]) + Long.parseLong(strArrSplit2[11]);
                        if (iIntValue != 0) {
                            try {
                                if (!strSubstring3.isEmpty() && j2 != 0) {
                                    try {
                                        if (!ThreadMethodProxy.currentThread().getName().contains(strSubstring3)) {
                                            C1282530jN2 c1282530jN2 = new C1282530jN2();
                                            c1282530jN2.LIZIZ = strSubstring3;
                                            c1282530jN2.LIZ = iIntValue;
                                            c1282530jN2.LIZJ = j2;
                                            c1282530jN2.LJI = jLIZ;
                                            c1282530jN2.LJII = Integer.parseInt(strArrSplit2[14]);
                                            ((CopyOnWriteArrayList) list).add(c1282530jN2);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        try {
                                            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", "getThreadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                            i2++;
                                            i = 1000;
                                        } finally {
                                            C0HPT.LIZ(bufferedReader);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        C0HPT.LIZ(bufferedReader2);
                        bufferedReader = bufferedReader2;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException e) {
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", "getThreadInfo", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    } catch (Throwable th4) {
                        th = th4;
                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", "getThreadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        i2++;
                        i = 1000;
                    }
                    i2++;
                    i = 1000;
                } catch (Throwable th5) {
                    th = th5;
                }
                i2++;
                i = 1000;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("over process threshold, first collect thread info, list size: ");
            sb4.append(((CopyOnWriteArrayList) this.LIZJ).size());
            LIZLLL(StringBuilderCache.release(sb4));
            return;
        }
        int iMyPid2 = Process.myPid();
        List<C1282530jN2> list2 = this.LIZJ;
        double d = this.LJFF.LJ;
        LinkedList linkedList = new LinkedList();
        String str3 = "java/lang/Throwable";
        String str4 = "filterThreads";
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("/proc/");
        sb5.append(iMyPid2);
        sb5.append("/task/");
        String strRelease = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("size: ");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list2;
        sb6.append(copyOnWriteArrayList.size());
        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb6));
        long jLIZ2 = C714102jo.LIZ();
        Iterator it = copyOnWriteArrayList.iterator();
        BufferedReader bufferedReader3 = null;
        while (it.hasNext()) {
            C1282530jN2 c1282530jN22 = (C1282530jN2) it.next();
            if (c1282530jN22 != null) {
                try {
                    try {
                        try {
                            sb = StringBuilderCache.get();
                            sb.append(strRelease);
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
                try {
                    sb.append(c1282530jN22.LIZ);
                    sb.append("/stat");
                    BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
                    try {
                        String line2 = bufferedReader4.readLine();
                        strArrSplit = line2.substring(line2.lastIndexOf(41) + 4).split(" ");
                        j = Long.parseLong(strArrSplit[10]) + Long.parseLong(strArrSplit[11]);
                        str = str3;
                    } catch (Throwable th9) {
                        th = th9;
                        str = str3;
                    }
                    try {
                        str2 = str4;
                    } catch (Throwable th10) {
                        th = th10;
                        str2 = str4;
                        bufferedReader3 = bufferedReader4;
                        str3 = str;
                        str4 = str2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", str4, str, ProfileManager.VERSION);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("error: ");
                            sb7.append(th.getLocalizedMessage());
                            C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb7));
                        } finally {
                            IOUtils.close(bufferedReader3);
                        }
                    }
                    try {
                        float f = (j - c1282530jN22.LIZJ) / (jLIZ2 - c1282530jN22.LJI);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(c1282530jN22.LIZIZ);
                        sb8.append(" judge: ");
                        sb8.append(j);
                        sb8.append(" ");
                        sb8.append(c1282530jN22.LIZJ);
                        sb8.append(" ");
                        sb8.append(f);
                        sb8.append(" ");
                        sb8.append(d);
                        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb8));
                        double d2 = f;
                        if (d2 < d) {
                            linkedList.add(c1282530jN22);
                        } else {
                            c1282530jN22.LIZLLL = d2;
                            c1282530jN22.LJII = Integer.parseInt(strArrSplit[18]);
                        }
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("after item: ");
                        sb9.append(c1282530jN22);
                        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb9));
                        IOUtils.close(bufferedReader4);
                        bufferedReader3 = bufferedReader4;
                        str3 = str;
                        str4 = str2;
                    } catch (Throwable th11) {
                        th = th11;
                        bufferedReader3 = bufferedReader4;
                        str3 = str;
                        str4 = str2;
                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", str4, str, ProfileManager.VERSION);
                        StringBuilder sb72 = StringBuilderCache.get();
                        sb72.append("error: ");
                        sb72.append(th.getLocalizedMessage());
                        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb72));
                    }
                } catch (Throwable th12) {
                    th = th12;
                    str = str3;
                    str4 = str4;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", str4, str3, ProfileManager.VERSION);
                        linkedList.add(c1282530jN22);
                    } catch (Throwable th13) {
                        th = th13;
                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.ThreadCpuExceptionUtils", str4, str, ProfileManager.VERSION);
                        StringBuilder sb722 = StringBuilderCache.get();
                        sb722.append("error: ");
                        sb722.append(th.getLocalizedMessage());
                        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb722));
                    }
                }
            }
        }
        copyOnWriteArrayList.removeAll(linkedList);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("after size: ");
        sb10.append(copyOnWriteArrayList.size());
        C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("over process threshold, second collect thread info, list size after filter is: ");
        sb11.append(((CopyOnWriteArrayList) this.LIZJ).size());
        LIZLLL(StringBuilderCache.release(sb11));
        if (((CopyOnWriteArrayList) this.LIZJ).isEmpty()) {
            return;
        }
        if (((CopyOnWriteArrayList) this.LIZJ).size() > 10) {
            ((CopyOnWriteArrayList) this.LIZJ).clear();
            return;
        }
        if (C1282480jMx.LIZ.LIZ()) {
            ThreadGroup threadGroup = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getThreadGroup();
            int iActiveCount = threadGroup.activeCount();
            int i3 = iActiveCount + (iActiveCount / 2);
            Thread[] threadArr = new Thread[i3];
            threadGroup.enumerate(threadArr);
            StringBuilder sb12 = new StringBuilder();
            for (int i4 = 0; i4 < i3; i4++) {
                Thread thread = threadArr[i4];
                if (thread == null) {
                    break;
                }
                if (thread != ThreadMethodProxy.currentThread()) {
                    ListIterator listIterator = ((CopyOnWriteArrayList) this.LIZJ).listIterator();
                    while (listIterator.hasNext()) {
                        C1282530jN2 c1282530jN23 = (C1282530jN2) listIterator.next();
                        if (c1282530jN23 != null && (c1282530jN23.LIZIZ.equals(thread.getName()) || (thread.getName().length() > 15 && c1282530jN23.LIZIZ.equals(thread.getName().substring(0, 15))))) {
                            if (c1282530jN23.LIZ != Process.myPid() || this.LJFF.LIZIZ) {
                                int i5 = 0;
                                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                                    i5++;
                                    sb12.append("\tat ");
                                    sb12.append(stackTraceElement.getClassName());
                                    sb12.append(".");
                                    sb12.append(stackTraceElement.getMethodName());
                                    sb12.append("(");
                                    sb12.append(stackTraceElement.getFileName());
                                    sb12.append(Constants.COLON_SEPARATOR);
                                    sb12.append(stackTraceElement.getLineNumber());
                                    sb12.append(")\n");
                                    if (i5 > 40) {
                                        break;
                                    }
                                }
                                c1282530jN23.LJFF = sb12.toString();
                                c1282530jN23.LJ = c1282530jN23.LIZLLL / this.LJFF.LJ;
                                ((CopyOnWriteArrayList) this.LIZLLL).add(c1282530jN23);
                                sb12.setLength(0);
                            }
                        }
                    }
                }
            }
        }
        Collections.sort(this.LIZJ, new AComparatorS80S0000000_27(0));
        LinkedList linkedList2 = new LinkedList();
        Iterator it2 = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            C1282530jN2 c1282530jN24 = (C1282530jN2) it2.next();
            linkedList2.add(new C1270200j39(c1282530jN24.LIZIZ, c1282530jN24.LIZLLL));
        }
        C1282580jN7 c1282580jN7 = C1282570jN6.LIZ;
        synchronized (c1282580jN7) {
            c1282580jN7.LIZLLL = new Pair<>(Long.valueOf(System.currentTimeMillis()), linkedList2);
        }
        ((CopyOnWriteArrayList) this.LIZJ).clear();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0jMz] */
    public C1282490jMy(C1282520jN1 c1282520jN1) {
        super(c1282520jN1);
        this.LIZIZ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LIZJ = new CopyOnWriteArrayList();
        this.LJ = new AbstractRunnableC1267520iyp() { // from class: X.0jMz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1282490jMy c1282490jMy = this.a;
                c1282490jMy.getClass();
                String cpuSceneString = ApmCpuManager.getInstance().getCpuSceneString();
                boolean z = !cpuSceneString.equals(C1282320jMh.LIZ);
                C1282320jMh.LIZ = cpuSceneString;
                if (z) {
                    c1282490jMy.LJFF();
                    c1282490jMy.LIZ.LIZIZ();
                    return;
                }
                double dLIZ = C1282680jNH.LIZ();
                ((CopyOnWriteArrayList) c1282490jMy.LIZIZ).add(Double.valueOf(dLIZ));
                boolean zLIZ = C1282320jMh.LIZ(c1282490jMy.LJFF, dLIZ, c1282490jMy.LJII);
                if (System.currentTimeMillis() - c1282490jMy.LJI >= 30000) {
                    if (!((CopyOnWriteArrayList) c1282490jMy.LIZIZ).isEmpty() && !((CopyOnWriteArrayList) c1282490jMy.LIZLLL).isEmpty()) {
                        Iterator it = ((CopyOnWriteArrayList) c1282490jMy.LIZIZ).iterator();
                        double d = 0.0d;
                        final double d2 = 0.0d;
                        while (it.hasNext()) {
                            double dDoubleValue = ((Double) it.next()).doubleValue();
                            if (d2 < dDoubleValue) {
                                d2 = dDoubleValue;
                            }
                            d += dDoubleValue;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("report exception data, exception thread size is: ");
                        sb.append(((CopyOnWriteArrayList) c1282490jMy.LIZLLL).size());
                        c1282490jMy.LIZLLL(StringBuilderCache.release(sb));
                        final double size = d / ((CopyOnWriteArrayList) c1282490jMy.LIZIZ).size();
                        LinkedList linkedList = new LinkedList();
                        String[] strArrSplit = C1282320jMh.LIZ.split("#");
                        int i = 0;
                        if (c1282490jMy.LJII) {
                            if (!c1282490jMy.LJFF.LJI.isEmpty()) {
                                int length = strArrSplit.length;
                                while (i < length) {
                                    String str = strArrSplit[i];
                                    if (c1282490jMy.LJFF.LJI.containsKey(str)) {
                                        double dDoubleValue2 = c1282490jMy.LJFF.LJI.get(str).doubleValue();
                                        if (dDoubleValue2 >= 0.0d && size > dDoubleValue2) {
                                            linkedList.add(str);
                                        }
                                    }
                                    i++;
                                }
                            }
                        } else if (!c1282490jMy.LJFF.LJII.isEmpty()) {
                            int length2 = strArrSplit.length;
                            while (i < length2) {
                                String str2 = strArrSplit[i];
                                if (c1282490jMy.LJFF.LJII.containsKey(str2)) {
                                    double dDoubleValue3 = c1282490jMy.LJFF.LJII.get(str2).doubleValue();
                                    if (dDoubleValue3 >= 0.0d && size > dDoubleValue3) {
                                        linkedList.add(str2);
                                    }
                                }
                                i++;
                            }
                        }
                        C1282550jN4 c1282550jN4 = C1282480jMx.LIZ;
                        if (c1282550jN4.LIZ() && (!linkedList.isEmpty() || (!c1282490jMy.LJII ? size > c1282490jMy.LJFF.LIZLLL : size > c1282490jMy.LJFF.LIZJ))) {
                            c1282550jN4.LJ = System.currentTimeMillis();
                            String strLIZ = "";
                            if (linkedList.isEmpty()) {
                                if (c1282490jMy.LJII) {
                                    if (size > c1282490jMy.LJFF.LIZJ) {
                                        strLIZ = "apm_max_background";
                                    }
                                } else if (size > c1282490jMy.LJFF.LIZLLL) {
                                    strLIZ = "apm_max_foreground";
                                }
                            } else {
                                strLIZ = ListUtils.LIZ(linkedList.toArray());
                                if (c1282490jMy.LJII) {
                                    if (size > c1282490jMy.LJFF.LIZJ) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strLIZ);
                                        sb2.append("#");
                                        sb2.append("apm_max_background");
                                        strLIZ = StringBuilderCache.release(sb2);
                                    }
                                } else if (size > c1282490jMy.LJFF.LIZLLL) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strLIZ);
                                    sb3.append("#");
                                    sb3.append("apm_max_foreground");
                                    strLIZ = StringBuilderCache.release(sb3);
                                }
                            }
                            final List<C1282530jN2> list = c1282490jMy.LIZLLL;
                            final boolean z2 = c1282490jMy.LJII;
                            final String str3 = strLIZ;
                            C1283930jPI.LIZ(new InterfaceC1283950jPK(size, d2, list, str3, z2) { // from class: X.0jN8
                                public final double LIZ;
                                public final double LIZIZ;
                                public final String LIZJ;
                                public final boolean LIZLLL;
                                public final List<C1282530jN2> LJ;

                                @Override // X.InterfaceC1283950jPK
                                public final String getLogType() {
                                    return "cpu_exception_trace";
                                }

                                @Override // X.InterfaceC1283950jPK
                                public final boolean isValid() {
                                    List<C1282530jN2> list2 = this.LJ;
                                    if (list2 != null && !((ArrayList) list2).isEmpty() && this.LIZ > 0.0d && this.LIZIZ > 0.0d) {
                                        return true;
                                    }
                                    return false;
                                }

                                @Override // X.InterfaceC1283950jPK
                                public final JSONObject toJsonObject() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("event_type", "cpu_exception_trace");
                                        jSONObject.put("log_type", "cpu_exception_trace");
                                        jSONObject.put("timestamp", System.currentTimeMillis());
                                        jSONObject.put("crash_time", System.currentTimeMillis());
                                        jSONObject.put("is_main_process", ApmContext.isMainProcess());
                                        jSONObject.put("process_name", ApmContext.getCurrentProcessName());
                                        if (this.LIZLLL) {
                                            jSONObject.put("data_type", "back");
                                        } else {
                                            jSONObject.put("data_type", "front");
                                        }
                                        jSONObject.put(Scene.SCENE_SERVICE, this.LIZJ);
                                        jSONObject.put("report_scene", this.LIZJ);
                                        if (ApmContext.getAppLaunchStartTimestamp() <= ApmContext.getStartId() && ApmContext.getAppLaunchStartTimestamp() != 0) {
                                            jSONObject.put("app_launch_start_time", ApmContext.getAppLaunchStartTimestamp());
                                        } else {
                                            jSONObject.put("app_launch_start_time", ApmContext.getStartId());
                                        }
                                        jSONObject.put("process_speed_avg", this.LIZ);
                                        jSONObject.put("process_speed_max", this.LIZIZ);
                                        C0H0G c0h0g = C0H0H.LIZ;
                                        jSONObject.put("battery_temperature", c0h0g.LIZLLL);
                                        jSONObject.put("battery_recharge_state", c0h0g.LJ);
                                        JSONArray jSONArray = new JSONArray();
                                        Iterator it2 = ((ArrayList) this.LJ).iterator();
                                        while (it2.hasNext()) {
                                            C1282530jN2 c1282530jN2 = (C1282530jN2) it2.next();
                                            if (c1282530jN2 != null && c1282530jN2.LJ != 0.0d) {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("nice", c1282530jN2.LJII);
                                                jSONObject2.put("weight", BigDecimal.valueOf(c1282530jN2.LJ).setScale(2, 4).doubleValue());
                                                jSONObject2.put("cpu_usage", c1282530jN2.LIZLLL);
                                                jSONObject2.put("thread_name", c1282530jN2.LIZIZ);
                                                jSONObject2.put("thread_back_trace", c1282530jN2.LJFF);
                                                jSONObject2.put("thread_id", c1282530jN2.LIZ);
                                                jSONArray.put(jSONObject2);
                                            }
                                        }
                                        jSONObject.put("threads_info", jSONArray);
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.nor.CpuNormalExceptionEvent", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
                                        C1284320jPv.LIZJ("APM-CPU", "cpu_exception_data_assemble", th);
                                        try {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, th.getLocalizedMessage());
                                            C1284060jPV.LJ(new C1284030jPS("cpu_exception_no_stack", 0, jSONObject3, null, null, null));
                                            return jSONObject;
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.apm6.cpu5.exc8.nor.CpuNormalExceptionEvent", "tjob", "java/lang/Throwable", ProfileManager.VERSION);
                                            return jSONObject;
                                        }
                                    }
                                }

                                {
                                    this.LIZ = size;
                                    this.LIZIZ = d2;
                                    this.LIZJ = str3;
                                    this.LIZLLL = z2;
                                    this.LJ = new ArrayList(list);
                                }
                            });
                        }
                        c1282490jMy.LJFF();
                        C1282520jN1 c1282520jN12 = c1282490jMy.LIZ;
                        synchronized (c1282520jN12) {
                            c1282520jN12.LIZ(c1282520jN12.LJIIJ);
                        }
                        return;
                    }
                    c1282490jMy.LIZLLL("finish collect, but no exception thread is found");
                    c1282490jMy.LJFF();
                    c1282490jMy.LIZ.LIZIZ();
                    return;
                }
                if (!zLIZ) {
                    c1282490jMy.LIZLLL("not over process threshold");
                    ((CopyOnWriteArrayList) c1282490jMy.LIZJ).clear();
                } else {
                    c1282490jMy.LJ();
                }
            }

            {
                super(0L, 1000L);
            }
        };
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZ(boolean z) {
        super.LIZ(z);
        LJFF();
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            c1282520jN1.LIZ(c1282520jN1.LJIIJJI);
        }
    }

    @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
    public final void LIZIZ(C1282330jMi c1282330jMi, boolean z) {
        super.LIZIZ(c1282330jMi, z);
        this.LJFF = c1282330jMi;
        this.LJI = System.currentTimeMillis();
        this.LJII = z;
        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LJ(this.LJ);
    }
}
