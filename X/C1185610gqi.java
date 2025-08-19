package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185610gqi {
    public static final Map<Long, C1185580gqf> LJFF = new LinkedHashMap();
    public static final MemoryInfo LJI = new MemoryInfo();
    public C1185580gqf LIZ;
    public final TransmitHandler LIZIZ;
    public String LIZJ;
    public final RunnableC1178610gfQ LIZLLL;
    public boolean LJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0gfQ] */
    public C1185610gqi() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchMemoryMonitorHelper_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = "";
        this.LIZLLL = new Runnable() { // from class: X.0gfQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                final C1185610gqi c1185610gqi = this.a;
                defaultExecutor.execute(new Runnable() { // from class: X.0gqh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MemoryInfo memoryInfo;
                        String string;
                        Object obj;
                        float fFloatValue;
                        C1185580gqf c1185580gqf = c1185610gqi.LIZ;
                        if (c1185580gqf != null && (memoryInfo = c1185580gqf.LIZ) != null && memoryInfo != C1185610gqi.LJI) {
                            Context context = AppContextManager.INSTANCE.getApplicationContext();
                            Intrinsics.checkNotNullParameter(context, "context");
                            MemoryInfo memory = PerfCollectUtils.getMemory(context);
                            Intrinsics.checkNotNullExpressionValue(memory, "getMemory(...)");
                            C1185580gqf c1185580gqf2 = new C1185580gqf(memory);
                            C1185610gqi c1185610gqi2 = c1185610gqi;
                            C1185580gqf c1185580gqf3 = c1185610gqi2.LIZ;
                            String str = ProfileManager.VERSION;
                            if (c1185580gqf3 != null) {
                                MemoryInfo memoryInfo2 = c1185580gqf2.LIZ;
                                long j = memoryInfo2.javaUsedMemory;
                                MemoryInfo memoryInfo3 = c1185580gqf3.LIZ;
                                if (j - memoryInfo3.javaUsedMemory < 0) {
                                    memoryInfo3.javaUsedMemory = j;
                                    memoryInfo3.javaFreeMemory = memoryInfo2.javaFreeMemory;
                                    memoryInfo3.javaTotalMemory = memoryInfo2.javaTotalMemory;
                                    memoryInfo3.javaHeap = memoryInfo2.javaHeap;
                                } else {
                                    Map mapLIZIZ = C1185610gqi.LIZIZ(memoryInfo2);
                                    Map mapLIZIZ2 = C1185610gqi.LIZIZ(c1185580gqf3.LIZ);
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapLIZIZ;
                                    for (Object obj2 : linkedHashMap2.keySet()) {
                                        Float f = (Float) linkedHashMap2.get(obj2);
                                        float fFloatValue2 = 0.0f;
                                        if (f != null) {
                                            fFloatValue = f.floatValue();
                                        } else {
                                            fFloatValue = 0.0f;
                                        }
                                        Float f2 = (Float) ((LinkedHashMap) mapLIZIZ2).get(obj2);
                                        if (f2 != null) {
                                            fFloatValue2 = f2.floatValue();
                                        }
                                        linkedHashMap.put(obj2, String.valueOf(fFloatValue - fFloatValue2));
                                    }
                                    if (!c1185610gqi2.LJ) {
                                        obj = "0";
                                    } else {
                                        obj = ProfileManager.VERSION;
                                    }
                                    linkedHashMap.put("first_enter", obj);
                                    linkedHashMap.put("page_name", c1185610gqi2.LIZJ);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_memory_info_of_activity", linkedHashMap, "com.ss.android.ugc.aweme.helper.mermory.monitor.SearchMemoryMonitorHelper", "com.ss.android.ugc.aweme.helper.mermory.monitor.SearchMemoryMonitorHelper", "reportSearchMemoryInfoOfActivity", "(Lcom/ss/android/ugc/aweme/helper/mermory/monitor/SearchMemoryInfo;)V", "0");
                                }
                            }
                            C1185610gqi c1185610gqi3 = c1185610gqi;
                            c1185610gqi3.getClass();
                            Map mapLIZIZ3 = C1185610gqi.LIZIZ(c1185580gqf2.LIZ);
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            LinkedHashMap linkedHashMap4 = (LinkedHashMap) mapLIZIZ3;
                            for (Object obj3 : linkedHashMap4.keySet()) {
                                Float f3 = (Float) linkedHashMap4.get(obj3);
                                if (f3 == null || (string = f3.toString()) == null) {
                                    string = "0";
                                }
                                linkedHashMap3.put(obj3, string);
                            }
                            if (!c1185610gqi3.LJ) {
                                str = "0";
                            }
                            linkedHashMap3.put("first_enter", str);
                            linkedHashMap3.put("page_name", c1185610gqi3.LIZJ);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_memory_info_of_app", linkedHashMap3, "com.ss.android.ugc.aweme.helper.mermory.monitor.SearchMemoryMonitorHelper", "com.ss.android.ugc.aweme.helper.mermory.monitor.SearchMemoryMonitorHelper", "reportSearchMemoryInfoOfApp", "(Lcom/ss/android/ugc/aweme/helper/mermory/monitor/SearchMemoryInfo;)V", "0");
                        }
                    }
                });
                this.a.LIZIZ.postDelayed(this, 20000L);
            }
        };
        this.LJ = true;
    }

    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        long longExtra = activity.getIntent().getLongExtra("record_memory_timestamp", -1L);
        Map<Long, C1185580gqf> map = LJFF;
        this.LIZ = (C1185580gqf) ((LinkedHashMap) map).get(Long.valueOf(longExtra));
        map.remove(Long.valueOf(longExtra));
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LIZJ = simpleName;
    }

    public static Map LIZIZ(MemoryInfo memoryInfo) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("java_used_memory", Float.valueOf(memoryInfo.javaUsedMemory / 1048576.0f));
        linkedHashMap.put("pss_dalvik", Float.valueOf(memoryInfo.pssDalvik / 1048576.0f));
        linkedHashMap.put("pss_native", Float.valueOf(memoryInfo.pssNative / 1048576.0f));
        linkedHashMap.put("pss_total", Float.valueOf(memoryInfo.pssTotal / 1048576.0f));
        linkedHashMap.put("graphics", Float.valueOf(memoryInfo.graphics / 1048576.0f));
        linkedHashMap.put("vm_size", Float.valueOf(memoryInfo.vmSize / 1048576.0f));
        linkedHashMap.put("java_heap", Float.valueOf(memoryInfo.javaHeap / 1048576.0f));
        linkedHashMap.put("native_heap", Float.valueOf(memoryInfo.nativeHeap / 1048576.0f));
        linkedHashMap.put("code", Float.valueOf(memoryInfo.code / 1048576.0f));
        linkedHashMap.put("stack", Float.valueOf(memoryInfo.stack / 1048576.0f));
        linkedHashMap.put("system", Float.valueOf(memoryInfo.system / 1048576.0f));
        return linkedHashMap;
    }
}
