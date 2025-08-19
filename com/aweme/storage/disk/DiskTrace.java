package com.aweme.storage.disk;

import X.C1296120jix;
import X.C1296150jj0;
import X.C1296170jj2;
import X.InterfaceC1296180jj3;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import android.text.TextUtils;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.aweme.storage.disk.DiskTrace;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.disktracing.DiskMonitor;
import com.bytedance.ies.ugc.disktracing.DiskMonitorDB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DiskTrace {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static volatile boolean LJFF;
    public static final DiskTrace LIZ = new DiskTrace();
    public static long LIZLLL = -1;
    public static final Map<String, String> LJ = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r7v1, types: [X.0jiz] */
    public static void LIZ(final Context context) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) DiskTraceABConfig.LIZ.getValue()).booleanValue() || LIZIZ) {
            return;
        }
        final AtomicLong atomicLong = new AtomicLong(-1L);
        File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParentFile();
        Intrinsics.checkNotNull(parentFile);
        String absolutePath2 = parentFile.getAbsolutePath();
        String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
        String absolutePath4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        String absolutePath5 = "";
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            absolutePath = "";
        } else {
            File parentFile2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getParentFile();
            Intrinsics.checkNotNull(parentFile2);
            absolutePath = parentFile2.getAbsolutePath();
            absolutePath5 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(absolutePath2, absolutePath));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath3);
        sb.append("/offlineX");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath3);
        sb2.append("/luckycat_gecko_root_dir");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath3);
        sb3.append("/keva/repo");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absolutePath4);
        sb4.append("/cjpayWebData");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(absolutePath4);
        sb5.append("/cachev2");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(absolutePath5);
        sb6.append("/picture/fresco_cache");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(absolutePath2);
        sb7.append("/app_webviewbytedance_com.ss.android.ugc.aweme");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(absolutePath2);
        sb8.append("/databases");
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(absolutePath2);
        sb9.append("/shared_prefs");
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(absolutePath3);
        sb10.append("/dflsof.db");
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(absolutePath3);
        sb11.append("/logs");
        ArrayList arrayList2 = new ArrayList(Arrays.asList(StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5), StringBuilderCache.release(sb6), StringBuilderCache.release(sb7), StringBuilderCache.release(sb8), StringBuilderCache.release(sb9), StringBuilderCache.release(sb10), StringBuilderCache.release(sb11)));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(absolutePath3);
        sb12.append("/npth");
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append(absolutePath3);
        sb13.append("/.msdata");
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append(absolutePath3);
        sb14.append("/apm6");
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append(absolutePath3);
        sb15.append("/apm6_sdk");
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append(absolutePath4);
        sb16.append("/picture");
        ArrayList arrayList3 = new ArrayList(Arrays.asList(StringBuilderCache.release(sb12), StringBuilderCache.release(sb13), StringBuilderCache.release(sb14), StringBuilderCache.release(sb15), StringBuilderCache.release(sb16)));
        StringBuilder sb17 = StringBuilderCache.get();
        sb17.append(absolutePath2);
        sb17.append("/databases");
        ArrayList arrayList4 = new ArrayList(Arrays.asList(absolutePath2, StringBuilderCache.release(sb17), absolutePath3, absolutePath4, absolutePath, absolutePath5));
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append(absolutePath2);
        sb18.append("/files/plugins");
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append(absolutePath2);
        sb19.append("/files/shortvideo");
        StringBuilder sb20 = StringBuilderCache.get();
        sb20.append(absolutePath2);
        sb20.append("/files/effect");
        StringBuilder sb21 = StringBuilderCache.get();
        sb21.append(absolutePath2);
        sb21.append("/files/bdp");
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append(absolutePath2);
        sb22.append("/files/StarkContainer");
        StringBuilder sb23 = StringBuilderCache.get();
        sb23.append(absolutePath2);
        sb23.append("/files/cutsame");
        StringBuilder sb24 = StringBuilderCache.get();
        sb24.append(absolutePath2);
        sb24.append("/app_assets");
        StringBuilder sb25 = StringBuilderCache.get();
        sb25.append(absolutePath2);
        sb25.append("/files/Pitaya");
        StringBuilder sb26 = StringBuilderCache.get();
        sb26.append(absolutePath2);
        sb26.append("/files/filters");
        StringBuilder sb27 = StringBuilderCache.get();
        sb27.append(absolutePath2);
        sb27.append("/files/im");
        StringBuilder sb28 = StringBuilderCache.get();
        sb28.append(absolutePath2);
        sb28.append("/files/unisus");
        StringBuilder sb29 = StringBuilderCache.get();
        sb29.append(absolutePath2);
        sb29.append("/cache/webviewbytedance_com.ss.android.ugc.aweme");
        StringBuilder sb30 = StringBuilderCache.get();
        sb30.append(absolutePath);
        sb30.append("/files/Download");
        StringBuilder sb31 = StringBuilderCache.get();
        sb31.append(absolutePath);
        sb31.append("/cache/bdp");
        final C1296170jj2 c1296170jj2 = new C1296170jj2(arrayList, arrayList2, arrayList3, arrayList4, new ArrayList(Arrays.asList(StringBuilderCache.release(sb18), StringBuilderCache.release(sb19), StringBuilderCache.release(sb20), StringBuilderCache.release(sb21), StringBuilderCache.release(sb22), StringBuilderCache.release(sb23), StringBuilderCache.release(sb24), StringBuilderCache.release(sb25), StringBuilderCache.release(sb26), StringBuilderCache.release(sb27), StringBuilderCache.release(sb28), StringBuilderCache.release(sb29), StringBuilderCache.release(sb30), StringBuilderCache.release(sb31))));
        final ?? r7 = new InterfaceC1296180jj3() { // from class: X.0jiz
            @Override // X.InterfaceC1296180jj3
            public final void onSuccess(long j) {
                atomicLong.set(j);
            }

            @Override // X.InterfaceC1296180jj3
            public final void onFailure(String str) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("error", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("expire_data_fail", eventMapBuilderNewBuilder.builder(), "com.aweme.storage.disk.DiskTrace", "com.aweme.storage.disk.DiskTrace$init$1", "onFailure", "(Ljava/lang/String;)V", "0");
            }
        };
        final boolean zBooleanValue = ((Boolean) DiskTraceABConfig.LJFF.getValue()).booleanValue();
        synchronized (C1296150jj0.class) {
            if (!C1296150jj0.LIZ) {
                C1296150jj0.LIZJ = c1296170jj2;
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0jj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        List<String> list;
                        String str;
                        C1296170jj2 c1296170jj22 = c1296170jj2;
                        InterfaceC1296180jj3 interfaceC1296180jj3 = r7;
                        Context context2 = context;
                        boolean z = zBooleanValue;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (c1296170jj22 != null && (list = c1296170jj22.LIZ) != null && list.size() != 0) {
                            C1296150jj0.LIZIZ = new DiskMonitor(context2, c1296170jj22.LIZ.get(0), c1296170jj22.LJFF, c1296170jj22);
                            if (c1296170jj22.LIZ.size() > 1) {
                                for (int i = 1; i < c1296170jj22.LIZ.size(); i++) {
                                    C1296150jj0.LIZIZ.LIZ(c1296170jj22.LIZ.get(i), c1296170jj22.LJFF);
                                }
                            }
                            interfaceC1296180jj3.onSuccess(System.currentTimeMillis() - jCurrentTimeMillis);
                            C1296150jj0.LIZIZ.LJFF(z);
                            if (DiskMonitorDB.LIZ(context2).LIZIZ()) {
                                str = "fm error";
                            } else {
                                str = "db error";
                            }
                            interfaceC1296180jj3.onFailure(str);
                            return;
                        }
                        interfaceC1296180jj3.onFailure("config is null");
                    }
                }, "lsof"));
                C1296150jj0.LIZ = true;
            }
        }
        GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.0jj4
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onChannelAccess(GeckoUpdateListener.GeckoParams params) {
                String str;
                Intrinsics.checkNotNullParameter(params, "params");
                super.onChannelAccess(params);
                if (!TextUtils.isEmpty(params.channel) && !TextUtils.isEmpty(params.accessKey)) {
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append(params.accessKey);
                    sb32.append(':');
                    sb32.append(params.channel);
                    String strRelease = StringBuilderCache.release(sb32);
                    Map<String, String> map = DiskTrace.LJ;
                    String absolutePath6 = (String) ((LinkedHashMap) map).get(strRelease);
                    if (absolutePath6 == null) {
                        Map<String, String> accessKeyDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
                        if (accessKeyDirs != null) {
                            str = accessKeyDirs.get(params.accessKey);
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        File file = new File(str, params.accessKey);
                        if (file.exists() && !file.isFile()) {
                            BdFile bdFile = new BdFile(file, params.channel);
                            if (bdFile.exists() && !bdFile.isFile()) {
                                absolutePath6 = bdFile.getAbsolutePath();
                                Intrinsics.checkNotNull(absolutePath6);
                                map.put(strRelease, absolutePath6);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    new BdFile(absolutePath6);
                }
            }
        });
        AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS500S0200000_27(atomicLong, context, 0), 1));
        LIZIZ = true;
    }

    public final void LIZIZ(int i, List list, long j, long j2) {
        long j3;
        if (!LJFF) {
            synchronized (this) {
                if (!LJFF) {
                    int size = list.size();
                    String strLJI = C1296120jix.LJI();
                    Iterator it = list.iterator();
                    int i2 = 0;
                    boolean z = true;
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("emit_id", strLJI);
                        eventMapBuilderNewBuilder.appendParam("expired_files", str);
                        eventMapBuilderNewBuilder.appendParam("segment_path_count", str.length());
                        eventMapBuilderNewBuilder.appendParam("segemnt_count", size);
                        eventMapBuilderNewBuilder.appendParam("segment_index", i2);
                        eventMapBuilderNewBuilder.appendParam("version", i);
                        long j4 = -1;
                        if (z) {
                            j3 = j;
                        } else {
                            j3 = -1;
                        }
                        eventMapBuilderNewBuilder.appendParam("init_duration", j3);
                        if (z) {
                            j4 = j2;
                        }
                        eventMapBuilderNewBuilder.appendParam("check_duration", j4);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("expire_data", eventMapBuilderNewBuilder.builder(), "com.aweme.storage.disk.DiskTrace", "com.aweme.storage.disk.DiskTrace", "report", "(Ljava/util/List;JJI)V", "0");
                        i2++;
                        z = false;
                    }
                    LJFF = true;
                }
            }
        }
    }
}
