package X;

import Y.AObjectS184S0100000_49;
import android.util.SparseArray;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.ss.android.ugc.aweme.IPluginAutoCleanService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderKeeper;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PrepareTriggerTask;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.setting.IPluginGradleSettingService;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.config.PluginDownloadStateExt;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.plugin.v2.service.PluginExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319331Fjk {
    public volatile C2319341Fjl[] LIZ;
    public final ExecutorService LIZIZ;
    public final ExecutorService LIZJ;
    public volatile boolean LIZLLL;
    public volatile ConcurrentHashSet<String> LJ;
    public volatile boolean LJFF;
    public final Object LJI;
    public volatile boolean LJII;
    public final AObjectS184S0100000_49 LJIIIIZZ;

    public C2319331Fjk() {
        ThreadPoolType threadPoolType = ThreadPoolType.SERIAL;
        this.LIZIZ = ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(threadPoolType).build());
        this.LIZJ = ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(threadPoolType).build());
        this.LJ = new ConcurrentHashSet<>();
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1Fje
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C533500KpN.LIZIZ.observeForever(this.a.LJIIIIZZ);
            }
        }, 3L, TimeUnit.SECONDS);
        this.LJI = new Object();
        this.LJIIIIZZ = new AObjectS184S0100000_49(this, 0);
    }

    /* JADX WARN: Type inference failed for: r0v62, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v73, types: [T, kotlin.Unit] */
    public final void LIZ() {
        PluginDownloadStateExt pluginDownloadStateExt;
        C2319521Fk3 c2319521Fk3;
        C2319501Fk1 c2319501Fk1;
        C2319721FkN.LJI("AutoPluginManagerV2 triggerAutoPluginPrepare", true);
        if (this.LJFF) {
            C2319721FkN.LJI("AutoPluginManagerV2 triggerAutoPluginPrepare is triggering, skip", true);
            return;
        }
        synchronized (this.LJI) {
            if (this.LJFF) {
                C2319721FkN.LJI("AutoPluginManagerV2 triggerAutoPluginPrepare is triggering, skip", true);
                return;
            }
            this.LJFF = true;
            HashSet hashSet = new HashSet();
            HashMap map = new HashMap();
            C2319531Fk4.LIZ().getClass();
            Map<String, C2319521Fk3> map2 = C2319531Fk4.LIZLLL;
            if (map2 != null) {
                C2319341Fjl[] defaultPluginGradle = this.LIZ;
                if (defaultPluginGradle == null) {
                    if (AppContextManager.INSTANCE.isPreinstall()) {
                        defaultPluginGradle = C2320381FlR.LIZIZ;
                    } else {
                        defaultPluginGradle = (C2319341Fjl[]) ABManager.getInstance().getValueSafely(true, "plugin_preload_grade_setting", 31744, C2319341Fjl[].class, C2320381FlR.LIZ);
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        if (defaultPluginGradle != null && defaultPluginGradle.length != 0) {
                            if (ABManager.getInstance().getBooleanValue(true, "plugin_miniapp_predownload", 31744, false) && !MiniAppServiceProxy.inst().getService().hasUsedMiniAppWithinNDays(7)) {
                                Iterator it = ArrayIteratorKt.iterator(defaultPluginGradle);
                                while (it.hasNext()) {
                                    C2319341Fjl c2319341Fjl = (C2319341Fjl) it.next();
                                    String[] strArrLJ = c2319341Fjl.LJ();
                                    Intrinsics.checkNotNullExpressionValue(strArrLJ, "getPlugins(...)");
                                    if (ArraysKt___ArraysKt.contains(strArrLJ, "com.ss.android.ugc.aweme.miniapp")) {
                                        String[] strArrLJ2 = c2319341Fjl.LJ();
                                        Intrinsics.checkNotNullExpressionValue(strArrLJ2, "getPlugins(...)");
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : strArrLJ2) {
                                            if (!Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.miniapp")) {
                                                arrayList.add(str);
                                            }
                                        }
                                        c2319341Fjl.LJFF((String[]) arrayList.toArray(new String[0]));
                                    }
                                }
                            }
                        } else {
                            defaultPluginGradle = ((IPluginGradleSettingService) ServiceManager.get().getService(IPluginGradleSettingService.class)).getDefaultPluginGradle();
                        }
                    }
                    if (defaultPluginGradle == null || defaultPluginGradle.length == 0) {
                        C2319721FkN.LJI("AutoPluginManagerV2 presetQueue is null or empty, use default", true);
                        defaultPluginGradle = C2320381FlR.LIZ;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AutoPluginManagerV2 presetQueue:");
                    String string = Arrays.toString(defaultPluginGradle);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    C2319721FkN.LJI(StringBuilderCache.release(sb), true);
                    ArraysKt___ArraysJvmKt.sortWith(defaultPluginGradle, new Comparator() { // from class: X.1Fjm
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            int iLIZIZ;
                            int iLIZIZ2;
                            C2319341Fjl c2319341Fjl2 = (C2319341Fjl) obj;
                            C2319341Fjl c2319341Fjl3 = (C2319341Fjl) obj2;
                            if (c2319341Fjl2.LIZIZ() == c2319341Fjl3.LIZIZ()) {
                                iLIZIZ = c2319341Fjl2.LIZ();
                                iLIZIZ2 = c2319341Fjl3.LIZ();
                            } else {
                                iLIZIZ = c2319341Fjl2.LIZIZ();
                                iLIZIZ2 = c2319341Fjl3.LIZIZ();
                            }
                            return iLIZIZ - iLIZIZ2;
                        }
                    });
                    Iterator it2 = ArrayIteratorKt.iterator(defaultPluginGradle);
                    while (it2.hasNext()) {
                        C2319341Fjl c2319341Fjl2 = (C2319341Fjl) it2.next();
                        PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
                        String[] strArrLJ3 = c2319341Fjl2.LJ();
                        Intrinsics.checkNotNullExpressionValue(strArrLJ3, "getPlugins(...)");
                        pluginOrderAlgo.getClass();
                        List list = ArraysKt___ArraysKt.toList(strArrLJ3);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list) {
                            String str2 = (String) obj;
                            PluginOrderAlgo.LIZ.getClass();
                            boolean zLIZIZ = ((IPluginAutoCleanService) PluginOrderAlgo.LJII.getValue()).LIZIZ(str2);
                            if (zLIZIZ) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PluginOrderAlog 过期插件 ");
                                sb2.append(str2);
                                sb2.append(" ，屏蔽预加载");
                                C21320018Ot.LIZ(StringBuilderCache.release(sb2));
                                if (!zLIZIZ) {
                                }
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("PluginOrderAlog 正常插件 ");
                                sb3.append(str2);
                                sb3.append(" ，启动预加载");
                                C21320018Ot.LIZ(StringBuilderCache.release(sb3));
                            }
                            arrayList2.add(obj);
                        }
                        c2319341Fjl2.LJFF((String[]) PluginOrderAlgo.LJI(arrayList2).toArray(new String[0]));
                    }
                    IPluginExperiment.LIZ.getClass();
                    PluginExperiment.LJIIJJI().LIZJ();
                    PluginLogger.LIZJ("PluginMonitor", "PluginSolariaManager isUnAvailable");
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    this.LIZ = defaultPluginGradle;
                }
                for (C2319341Fjl c2319341Fjl3 : defaultPluginGradle) {
                    int iLIZLLL = c2319341Fjl3.LIZLLL();
                    if (iLIZLLL != 6) {
                        int iLIZJ = c2319341Fjl3.LIZJ();
                        Iterator it3 = ArrayIteratorKt.iterator(c2319341Fjl3.LJ());
                        while (it3.hasNext()) {
                            String str3 = (String) it3.next();
                            Intrinsics.checkNotNull(str3);
                            if (!C2319651FkG.LJFF(str3) && (c2319521Fk3 = (C2319521Fk3) ((ConcurrentHashMap) map2).get(str3)) != null && (c2319501Fk1 = c2319521Fk3.LJFF) != null) {
                                c2319501Fk1.LIZIZ = true;
                                c2319501Fk1.LIZJ = true;
                                SparseArray sparseArray = (SparseArray) map.get(Integer.valueOf(iLIZLLL));
                                if (sparseArray == null) {
                                    sparseArray = new SparseArray();
                                    map.put(Integer.valueOf(iLIZLLL), sparseArray);
                                }
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(iLIZJ);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    sparseArray.put(iLIZJ, arrayList3);
                                }
                                arrayList3.add(c2319501Fk1);
                                hashSet.add(c2319501Fk1.LIZ);
                            }
                        }
                    }
                }
            }
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            Set setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Integer num : CollectionsKt___CollectionsKt.sortedWith(setKeySet, new Comparator() { // from class: X.02Ch
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) t2, (Integer) t3);
                }
            })) {
                SparseArray sparseArray2 = (SparseArray) map.get(num);
                if (sparseArray2 != null && sparseArray2.size() != 0) {
                    int iIntValue = num.intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 20000) {
                            if (iIntValue != 20030) {
                                pluginDownloadStateExt = PluginDownloadStateExt.UNKNOWN;
                            } else {
                                pluginDownloadStateExt = PluginDownloadStateExt.PRE_DOWNLOAD_TASK_COMMIT_BOOT_FINISH_DELAY;
                            }
                        } else {
                            pluginDownloadStateExt = PluginDownloadStateExt.PRE_DOWNLOAD_TASK_COMMIT_BOOT_FINISH;
                        }
                    } else {
                        pluginDownloadStateExt = PluginDownloadStateExt.PRE_DOWNLOAD_TASK_COMMIT_APP_LAUNCH;
                    }
                    C1289440jYB.LIZIZ(null, pluginDownloadStateExt);
                    Intrinsics.checkNotNull(num);
                    int iIntValue2 = num.intValue();
                    ExecutorService preDownloadExecutor = this.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(preDownloadExecutor, "preDownloadExecutor");
                    ExecutorService preLoadExecutor = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(preLoadExecutor, "preLoadExecutor");
                    transaction.add((LegoTask) new PrepareTriggerTask(iIntValue2, sparseArray2, preDownloadExecutor, preLoadExecutor));
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("AutoPluginManagerV2 automatically trigger plugins: ");
            sb4.append(map);
            C2319721FkN.LJI(StringBuilderCache.release(sb4), true);
            transaction.commit();
            ConcurrentHashSet<String> concurrentHashSet = new ConcurrentHashSet<>();
            concurrentHashSet.addAll(hashSet);
            this.LJ = concurrentHashSet;
            if (!this.LJ.isEmpty()) {
                final String[] strArr = (String[]) this.LJ.toArray(new String[0]);
                PluginOrderKeeper.LIZ(new Runnable() { // from class: X.1Fjg
                    public CallbackRunnable _d_p;
                    public int a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = this.a + 1;
                        this.a = i;
                        String[] strArr2 = strArr;
                        if (i >= strArr2.length) {
                            this.LIZIZ.execute(new Runnable() { // from class: X.1Fjf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (PluginPreDownloadBeforeHostOptV2.LIZ().LJ()) {
                                        PreDownloadManager.getInstance().tryPreDownloadPlugins();
                                    }
                                }
                            });
                        } else {
                            PluginOrderKeeper.LIZ(this, strArr2[i]);
                        }
                    }
                }, strArr[0]);
            }
            C2319721FkN.LJI("AutoPluginManagerV2 triggerAutoPluginPrepare finished", true);
            this.LJFF = false;
            this.LJII = true;
        }
    }
}
