package X;

import Y.ARunnableS160S0200000_27;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS83S0300000_27;
import android.app.Activity;
import android.content.Context;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.tools.collector.BaseCollector;
import com.bytedance.sweep.tools.collector.BaseRaphaelCollector;
import com.bytedance.sweep.tools.collector.JavaAllocCollector;
import com.bytedance.sysmonitor.monitors.GLBufferMonitor;
import com.bytedance.sysmonitor.monitors.GLMonitor;
import com.bytedance.sysmonitor.raphael.Raphael;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0irQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262930irQ {
    public static final Map<Integer, InterfaceC1262660iqz> LIZ = new LinkedHashMap();

    public static void LIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map<Integer, InterfaceC1262660iqz> map = LIZ;
        C1262870irK c1262870irK = new C1262870irK();
        c1262870irK.LJ(config);
        map.put(2, c1262870irK);
        BaseRaphaelCollector baseRaphaelCollector = new BaseRaphaelCollector() { // from class: X.0irX
            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIIZ() {
                return "native_alloc";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIJJI() {
                return "report";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final int LJIIL() {
                return 4;
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIILIIL() {
                return "raphael.zip";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILL() {
                C1263040irb.LIZ().stop();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final boolean LJI() {
                try {
                    long j = 1024;
                    if ((Raphael.getMallocInfo().LIZ / j) / j <= this.LJ) {
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sw.t.collector.NativeAllocCollector", "activateDump", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILJJIL(String str) {
                String strLJFF;
                long jLIZ;
                File fileLJIIJ = LJIIJ();
                if (fileLJIIJ != null) {
                    C1263040irb c1263040irbLIZ = C1263040irb.LIZ();
                    int i = this.LIZLLL;
                    String absolutePath = fileLJIIJ.getAbsolutePath();
                    C1262940irR c1262940irR = this.LJFF;
                    if (c1262940irR == null) {
                        strLJFF = null;
                    } else {
                        strLJFF = c1262940irR.LJFF();
                    }
                    C1262940irR c1262940irR2 = this.LJFF;
                    if (c1262940irR2 == null) {
                        jLIZ = 0;
                    } else {
                        jLIZ = c1262940irR2.LIZ();
                    }
                    c1263040irbLIZ.LIZIZ(i, absolutePath, strLJFF, jLIZ);
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJII(String dir, List files) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(dir, "dir");
                ArrayList arrayList = (ArrayList) files;
                arrayList.add(Intrinsics.stringPlus(dir, "/maps"));
                arrayList.add(Intrinsics.stringPlus(dir, "/build_ids"));
                arrayList.add(Intrinsics.stringPlus(dir, "/leak_mem"));
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                boolean z2;
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                String str = (String) map2.get("force_dump");
                if (str == null) {
                    z2 = false;
                } else {
                    z2 = Boolean.parseBoolean(str);
                }
                if (LJI() || z2) {
                    C1263040irb.LIZ().print(null);
                    LJIJ(map2);
                }
            }
        };
        baseRaphaelCollector.LJ(config);
        map.put(4, baseRaphaelCollector);
        BaseRaphaelCollector baseRaphaelCollector2 = new BaseRaphaelCollector() { // from class: X.0irY
            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final boolean LJI() {
                return true;
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIIZ() {
                return "fast_alloc";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIJJI() {
                return "report";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final int LJIIL() {
                return 1001;
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIILIIL() {
                return "fast_raphael.zip";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILL() {
                C1263040irb.LIZ().stop();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILJJIL(String str) {
                String absolutePath;
                File fileLJIIJ = LJIIJ();
                if (fileLJIIJ != null && (absolutePath = fileLJIIJ.getAbsolutePath()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append('/');
                    sb.append((Object) str);
                    sb.append('-');
                    sb.append(System.currentTimeMillis());
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.exists()) {
                        FilesKt__UtilsKt.deleteRecursively(file);
                    }
                    file.mkdir();
                    C1263040irb.LIZ().start(this.LIZLLL, file.getAbsolutePath());
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJII(String dir, List files) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(dir, "dir");
                ArrayList arrayList = (ArrayList) files;
                arrayList.add(Intrinsics.stringPlus(dir, "/maps"));
                arrayList.add(Intrinsics.stringPlus(dir, "/build_ids"));
                arrayList.add(Intrinsics.stringPlus(dir, "/leak_mem"));
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                C1263040irb.LIZ().print(null);
                LJIJ(map2);
            }
        };
        baseRaphaelCollector2.LJ(config);
        map.put(1001, baseRaphaelCollector2);
        BaseRaphaelCollector baseRaphaelCollector3 = new BaseRaphaelCollector() { // from class: X.0irf
            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIIZ() {
                return "gl_buffer";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final int LJIIL() {
                return 5;
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIILIIL() {
                return "glbuffer_raphael";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILL() {
                GLBufferMonitor.getInstance().stop();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIJJI() {
                return Intrinsics.stringPlus("report_", "gl_buffer");
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final boolean LJI() {
                try {
                    Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                    Debug.getMemoryInfo(memoryInfo);
                    String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
                    Intrinsics.checkNotNullExpressionValue(memoryStat, "memoryInfo.getMemoryStat(\"summary.graphics\")");
                    if (Long.parseLong(memoryStat) / 1024 <= this.LJ) {
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sw.t.collector.NativeGLBufferCollector", "activateDump", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILJJIL(String str) {
                File fileLJIIJ = LJIIJ();
                if (fileLJIIJ != null) {
                    GLBufferMonitor.getInstance().start(this.LIZLLL, fileLJIIJ.getAbsolutePath());
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJII(String dir, List files) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(dir, "dir");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dir);
                sb.append("/maps_");
                sb.append("gl_buffer");
                ArrayList arrayList = (ArrayList) files;
                arrayList.add(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dir);
                sb2.append("/build_ids_");
                sb2.append("gl_buffer");
                arrayList.add(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(dir);
                sb3.append("/leak_mem_");
                sb3.append("gl_buffer");
                arrayList.add(StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                try {
                    if (LJI()) {
                        GLBufferMonitor.getInstance().print("gl_buffer");
                        LJIJ(map2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.NativeGLBufferCollector", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        baseRaphaelCollector3.LJ(config);
        map.put(5, baseRaphaelCollector3);
        BaseRaphaelCollector baseRaphaelCollector4 = new BaseRaphaelCollector() { // from class: X.0irg
            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIIZ() {
                return "gl_memory";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final int LJIIL() {
                return 6;
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIILIIL() {
                return "glmemory_raphael";
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILL() {
                GLMonitor.LIZ().stop();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final String LJIIJJI() {
                return Intrinsics.stringPlus("report_", "gl_memory");
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final boolean LJI() {
                try {
                    Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                    Debug.getMemoryInfo(memoryInfo);
                    String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
                    Intrinsics.checkNotNullExpressionValue(memoryStat, "memoryInfo.getMemoryStat(\"summary.graphics\")");
                    if (Long.parseLong(memoryStat) / 1024 <= this.LJ) {
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sw.t.collector.NativeGLMemoryCollector", "activateDump", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJIILJJIL(String str) {
                File fileLJIIJ = LJIIJ();
                if (fileLJIIJ != null) {
                    GLMonitor.LIZ().start(this.LIZLLL, fileLJIIJ.getAbsolutePath());
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseRaphaelCollector
            public final void LJII(String dir, List files) {
                Intrinsics.checkNotNullParameter(files, "files");
                Intrinsics.checkNotNullParameter(dir, "dir");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dir);
                sb.append("/maps_");
                sb.append("gl_memory");
                ArrayList arrayList = (ArrayList) files;
                arrayList.add(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dir);
                sb2.append("/build_ids_");
                sb2.append("gl_memory");
                arrayList.add(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(dir);
                sb3.append("/leak_mem_");
                sb3.append("gl_memory");
                arrayList.add(StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                try {
                    if (LJI()) {
                        GLMonitor.LIZ().print("gl_memory");
                        LJIJ(map2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.NativeGLMemoryCollector", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        baseRaphaelCollector4.LJ(config);
        map.put(6, baseRaphaelCollector4);
        BaseCollector baseCollector = new BaseCollector() { // from class: X.0irM
            public C1261820ipd LIZLLL;

            public final void LJI() {
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb == null) {
                    return;
                }
                Intrinsics.checkNotNull(c1261800ipb);
                if (!c1261800ipb.LJI.containsKey(1003)) {
                    return;
                }
                C1261800ipb c1261800ipb2 = this.LIZIZ;
                Intrinsics.checkNotNull(c1261800ipb2);
                String str = (String) ((LinkedHashMap) c1261800ipb2.LJI).get(1003);
                if (str != null) {
                    Gson gson = C1261760ipX.LIZ;
                    this.LIZLLL = (C1261820ipd) GsonProtectorUtils.fromJson(C1261760ipX.LIZ, str, C1261820ipd.class);
                }
                C1261820ipd c1261820ipd = this.LIZLLL;
                if (c1261820ipd != null) {
                    this.LIZ = c1261820ipd.LIZ();
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final List<C1262700ir3> LIZLLL() {
                File[] fileArrListFiles;
                ArrayList arrayList = new ArrayList();
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb == null) {
                    return arrayList;
                }
                try {
                    String str = C1262920irP.LIZ;
                    Intrinsics.checkNotNull(c1261800ipb);
                    File fileLIZLLL = C1262920irP.LIZLLL(c1261800ipb.LIZ, "meminfo");
                    Unit unit = null;
                    if (fileLIZLLL != null && (fileArrListFiles = fileLIZLLL.listFiles()) != null) {
                        for (File dumpDir : fileArrListFiles) {
                            String text$default = "{}";
                            String str2 = C1262920irP.LIZ;
                            Intrinsics.checkNotNullExpressionValue(dumpDir, "dumpDir");
                            File fileLJ = C1262920irP.LJ(dumpDir);
                            if (fileLJ.exists()) {
                                try {
                                    text$default = FilesKt__FileReadWriteKt.readText$default(fileLJ, null, 1, null);
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.MemoryInfoCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            File file = new File(dumpDir, "mem_info.json");
                            if (file.exists()) {
                                arrayList.add(new C1262700ir3(1003, file, text$default, dumpDir));
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return arrayList;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sw.t.collector.MemoryInfoCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return arrayList;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZ(C1261800ipb config2) {
                Intrinsics.checkNotNullParameter(config2, "config");
                super.LIZ(config2);
                LJI();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1262920irP.LIZ(context, "meminfo");
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector
            public final void LJ(C1261800ipb config2) {
                Intrinsics.checkNotNullParameter(config2, "config");
                super.LJ(config2);
                LJI();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                ARunnableS83S0300000_27 aRunnableS83S0300000_27 = new ARunnableS83S0300000_27(context, new Ref.ObjectRef(), map2, 0);
                if (z) {
                    aRunnableS83S0300000_27.run();
                } else {
                    ((ExecutorService) this.LIZJ.getValue()).execute(aRunnableS83S0300000_27);
                }
            }
        };
        baseCollector.LJ(config);
        map.put(1003, baseCollector);
        BaseCollector baseCollector2 = new BaseCollector() { // from class: X.0irN
            public C1261750ipW LIZLLL;

            public final void LJII() throws InterruptedException {
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb == null) {
                    return;
                }
                Intrinsics.checkNotNull(c1261800ipb);
                if (!c1261800ipb.LJI.containsKey(1004)) {
                    return;
                }
                C1261800ipb c1261800ipb2 = this.LIZIZ;
                Intrinsics.checkNotNull(c1261800ipb2);
                String str = (String) ((LinkedHashMap) c1261800ipb2.LJI).get(1004);
                if (str != null) {
                    Gson gson = C1261760ipX.LIZ;
                    C1261750ipW lightLeakSettings = (C1261750ipW) GsonProtectorUtils.fromJson(C1261760ipX.LIZ, str, C1261750ipW.class);
                    Intrinsics.checkNotNullExpressionValue(lightLeakSettings, "lightLeakSettings");
                    this.LIZLLL = lightLeakSettings;
                    if (lightLeakSettings.LIZ() && !this.LIZ) {
                        this.LIZ = true;
                        ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(this, 27);
                        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                            aRunnableS363S0100000_27.run();
                            return;
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "LightLeakCollector_startLightLeakWithConfig");
                        transmitHandler.post(aRunnableS363S0100000_27);
                    }
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final List<C1262700ir3> LIZLLL() {
                File[] fileArrListFiles;
                ArrayList arrayList = new ArrayList();
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb == null) {
                    return arrayList;
                }
                try {
                    String str = C1262920irP.LIZ;
                    Intrinsics.checkNotNull(c1261800ipb);
                    File fileLIZLLL = C1262920irP.LIZLLL(c1261800ipb.LIZ, "lightleak");
                    Unit unit = null;
                    if (fileLIZLLL != null && (fileArrListFiles = fileLIZLLL.listFiles()) != null) {
                        for (File dumpDir : fileArrListFiles) {
                            String text$default = "{}";
                            String str2 = C1262920irP.LIZ;
                            Intrinsics.checkNotNullExpressionValue(dumpDir, "dumpDir");
                            File fileLJ = C1262920irP.LJ(dumpDir);
                            if (fileLJ.exists()) {
                                try {
                                    text$default = FilesKt__FileReadWriteKt.readText$default(fileLJ, null, 1, null);
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.LightLeakCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            File file = new File(dumpDir, "light_leak.json");
                            if (file.exists()) {
                                arrayList.add(new C1262700ir3(1004, file, text$default, dumpDir));
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return arrayList;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sw.t.collector.LightLeakCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return arrayList;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZ(C1261800ipb config2) throws InterruptedException {
                Intrinsics.checkNotNullParameter(config2, "config");
                super.LIZ(config2);
                LJII();
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1262920irP.LIZ(context, "lightleak");
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector
            public final void LJ(C1261800ipb config2) throws InterruptedException {
                Intrinsics.checkNotNullParameter(config2, "config");
                super.LJ(config2);
                LJII();
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.07yC, java.lang.Object] */
            public static void LJI(File file) {
                ?? r3 = new Object(System.currentTimeMillis(), new ArrayList()) { // from class: X.07yC

                    @SerializedName("dump_timestamp")
                    public long LIZ;

                    @SerializedName("leak_info_list")
                    public final List<C2077407yD> LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C2077307yC)) {
                            return false;
                        }
                        C2077307yC c2077307yC = (C2077307yC) obj;
                        return this.LIZ == c2077307yC.LIZ && Intrinsics.areEqual(this.LIZIZ, c2077307yC.LIZIZ);
                    }

                    public final int hashCode() {
                        long j = this.LIZ;
                        int i = ((int) (j ^ (j >>> 32))) * 31;
                        List<C2077407yD> list = this.LIZIZ;
                        return i + (list == null ? 0 : list.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("LightLeakInfo(dumpTimestamp=");
                        sb.append(this.LIZ);
                        sb.append(", leakInfoList=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    public final List<C2077407yD> LIZ() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = j;
                        this.LIZIZ = list;
                    }
                };
                boolean z = LightLeakCanary.LIZ;
                List listLJI = LightLeakCanary.LJI();
                if (listLJI != null) {
                    Iterator it = ((ArrayList) listLJI).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof Activity) {
                            Activity activity = (Activity) next;
                            if (activity.isFinishing() || activity.isDestroyed()) {
                                List<C2077407yD> listLIZ = r3.LIZ();
                                if (listLIZ != null) {
                                    listLIZ.add(new C2077407yD(next.getClass().getName(), 1L, 0L));
                                }
                            }
                        }
                    }
                }
                String json = GsonProtectorUtils.toJson(C1261760ipX.LIZ, (Object) r3);
                Intrinsics.checkNotNullExpressionValue(json, "GsonUtil.getGson().toJson(leakInfo)");
                FilesKt__FileReadWriteKt.writeText$default(file, json, null, 2, null);
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) {
                C1261750ipW c1261750ipW;
                Intrinsics.checkNotNullParameter(context, "context");
                if (this.LIZIZ != null && (c1261750ipW = this.LIZLLL) != null && c1261750ipW.LIZ()) {
                    try {
                        File fileLIZIZ = C1262920irP.LIZIZ(context, "lightleak");
                        Unit unit = null;
                        if (fileLIZIZ != null) {
                            File file = new File(fileLIZIZ, "light_leak.json");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            LJI(file);
                            String infoJson = C1261760ipX.LIZ.toJson(C1262850irI.LIZ(context, map2));
                            String absolutePath = C1262920irP.LJ(fileLIZIZ).getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "MemoryFileUtils.parseInfoFile(it).absolutePath");
                            File fileLIZ = C444910HPy.LIZ(absolutePath, true);
                            if (fileLIZ != null) {
                                Intrinsics.checkNotNullExpressionValue(infoJson, "infoJson");
                                FilesKt__FileReadWriteKt.writeText$default(fileLIZ, infoJson, null, 2, null);
                                unit = Unit.INSTANCE;
                            }
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.LightLeakCollector", "dum", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
        baseCollector2.LJ(config);
        map.put(1004, baseCollector2);
        BaseCollector baseCollector3 = new BaseCollector() { // from class: X.0irL
            @Override // com.bytedance.sweep.tools.collector.BaseCollector
            public final void LJFF() {
                String str;
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb != null && c1261800ipb.LJI.containsKey(1005) && (str = (String) ((LinkedHashMap) c1261800ipb.LJI).get(1005)) != null) {
                    Gson gson = C1261760ipX.LIZ;
                    C1262990irW c1262990irW = (C1262990irW) GsonProtectorUtils.fromJson(C1261760ipX.LIZ, str, C1262990irW.class);
                    if (c1262990irW != null) {
                        this.LIZ = c1262990irW.LIZ();
                    }
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final List<C1262700ir3> LIZLLL() {
                File[] fileArrListFiles;
                ArrayList arrayList = new ArrayList();
                C1261800ipb c1261800ipb = this.LIZIZ;
                if (c1261800ipb == null) {
                    return arrayList;
                }
                try {
                    String str = C1262920irP.LIZ;
                    Intrinsics.checkNotNull(c1261800ipb);
                    File fileLIZLLL = C1262920irP.LIZLLL(c1261800ipb.LIZ, "rig_pthread_dump");
                    Unit unit = null;
                    if (fileLIZLLL != null && (fileArrListFiles = fileLIZLLL.listFiles()) != null) {
                        for (File file : fileArrListFiles) {
                            if (file.isDirectory()) {
                                String str2 = C1262920irP.LIZ;
                                List listLJFF = C1262920irP.LJFF(file);
                                if (((ArrayList) listLJFF).size() == 3) {
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it = ((ArrayList) listLJFF).iterator();
                                    while (it.hasNext()) {
                                        File file2 = (File) it.next();
                                        if (!file2.exists()) {
                                            file2 = null;
                                        }
                                        if (file2 != null) {
                                            arrayList2.add(file2);
                                        }
                                    }
                                    if (arrayList2.size() == 3) {
                                        File file3 = new File(file, "pthread_dump.zip");
                                        if (file3.exists()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                        }
                                        String absolutePath = file.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "dumpDir.absolutePath");
                                        String name = file3.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "zipFile.name");
                                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                        Iterator it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            arrayList3.add(((File) it2.next()).getAbsolutePath());
                                        }
                                        C444900HPx.LIZIZ(absolutePath, name, arrayList3);
                                        if (file3.exists() && file3.length() > 0) {
                                            arrayList.add(new C1262700ir3(1005, file3, C1262850irI.LIZLLL(file), file));
                                        }
                                    }
                                }
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                    return arrayList;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.ThreadCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return arrayList;
                }
            }

            @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
            public final void LIZJ(Context context, Map map2, boolean z) throws JSONException {
                Intrinsics.checkNotNullParameter(context, "context");
                if (!this.LIZ) {
                    return;
                }
                ARunnableS160S0200000_27 aRunnableS160S0200000_27 = new ARunnableS160S0200000_27(context, map2, 3);
                if (z) {
                    aRunnableS160S0200000_27.run();
                } else {
                    ((ExecutorService) this.LIZJ.getValue()).execute(aRunnableS160S0200000_27);
                }
            }
        };
        baseCollector3.LJ(config);
        map.put(1005, baseCollector3);
        JavaAllocCollector javaAllocCollector = new JavaAllocCollector();
        javaAllocCollector.LJ(config);
        map.put(-1, javaAllocCollector);
        BaseCollector baseCollector4 = new BaseCollector() { // from class: X.0irV
        };
        baseCollector4.LJ(config);
        map.put(-2, baseCollector4);
    }
}
