package Y;

import X.C1261960ipr;
import X.C1262180iqD;
import X.C1263030ira;
import X.C1263040irb;
import X.C1273070j7m;
import X.C1273090j7o;
import X.C1273100j7p;
import X.InterfaceC1274010j9I;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigManager;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class ARunnableS41S1000000_27 implements Runnable {
    public final int $t;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS41S1000000_27 aRunnableS41S1000000_27) {
        String str = aRunnableS41S1000000_27.s0;
        C1262180iqD c1262180iqD = C1261960ipr.LIZ;
        if ((c1262180iqD.LIZIZ != null || c1262180iqD.LIZ != null) && c1262180iqD.LJIIJ()) {
            if (str == null) {
                str = "unknown";
            }
            MonitorJni.startOrStopAllocatedMonitor(true, str);
        }
    }

    public static final void run$2(ARunnableS41S1000000_27 aRunnableS41S1000000_27) {
        String str = aRunnableS41S1000000_27.s0;
        C1262180iqD c1262180iqD = C1261960ipr.LIZ;
        if ((c1262180iqD.LIZIZ != null || c1262180iqD.LIZ != null) && c1262180iqD.LJIIJ()) {
            if (str == null) {
                str = "unknown";
            }
            MonitorJni.startOrStopAllocatedMonitor(true, str);
        }
    }

    public static final void run$1(ARunnableS41S1000000_27 aRunnableS41S1000000_27) {
        File fileLJFF;
        String absolutePath;
        String collectType = aRunnableS41S1000000_27.s0;
        C1263030ira c1263030ira = C1263030ira.LJII;
        c1263030ira.getClass();
        Intrinsics.checkNotNullParameter(collectType, "collectType");
        if (BaseManager.LJIIJ() && (fileLJFF = c1263030ira.LJFF()) != null && (absolutePath = fileLJFF.getAbsolutePath()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append('/');
            sb.append(collectType);
            sb.append('-');
            sb.append(System.currentTimeMillis());
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                FilesKt__UtilsKt.deleteRecursively(file);
            }
            file.mkdir();
            C1263040irb.LIZ().start(c1263030ira.LJFF, file.getAbsolutePath());
            c1263030ira.LIZJ = true;
        }
    }

    public static final void run$3(ARunnableS41S1000000_27 aRunnableS41S1000000_27) {
        String jsonStr = aRunnableS41S1000000_27.s0;
        Intrinsics.checkNotNullParameter(jsonStr, "$jsonStr");
        try {
            HashMap map = (HashMap) ((Gson) SAppContext.LIZJ.getValue()).fromJson(jsonStr, new TypeToken<HashMap<String, ScalpelPerfDataConfig>>() { // from class: X.0j9H
            }.getType());
            Lazy lazy = ScalpelPerfConfigManager.LIZ;
            ((ConcurrentHashMap) lazy.getValue()).clear();
            ((ConcurrentHashMap) lazy.getValue()).putAll(map);
            Iterator it = ((CopyOnWriteArrayList) ScalpelPerfConfigManager.LIZIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1274010j9I) it.next()).LIZ((ConcurrentHashMap) ScalpelPerfConfigManager.LIZ.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.per45.sca34", "ucon73", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$4(ARunnableS41S1000000_27 aRunnableS41S1000000_27) {
        int[] iArrLIZIZ;
        String data = aRunnableS41S1000000_27.s0;
        Intrinsics.checkNotNullParameter(data, "$data");
        try {
            C1273090j7o c1273090j7o = (C1273090j7o) new Gson().fromJson(data, C1273090j7o.class);
            if (c1273090j7o.LIZ() == 1 && (iArrLIZIZ = c1273090j7o.LIZIZ()) != null) {
                for (int i : iArrLIZIZ) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                C1273070j7m.LIZIZ(c1273090j7o.LIZJ());
                            }
                        } else {
                            C1273070j7m.LIZ(c1273090j7o.LIZJ());
                        }
                    } else {
                        C1273070j7m.LIZ(c1273090j7o.LIZJ());
                        C1273070j7m.LIZIZ(c1273090j7o.LIZJ());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.sca9", "uprecdat5", "java/lang/Exception", ProfileManager.VERSION);
            C1273100j7p.LIZ("ScalpelRemoteDataUpload", Intrinsics.stringPlus("uploadRecordData error : ", e));
        }
    }

    public ARunnableS41S1000000_27(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
