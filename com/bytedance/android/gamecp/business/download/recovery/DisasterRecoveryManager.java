package com.bytedance.android.gamecp.business.download.recovery;

import X.C0ISK;
import X.C19545211Sd;
import X.C19547911Te;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class DisasterRecoveryManager implements DownloadCompletedListener {
    public static final DisasterRecoveryManager LIZ = new DisasterRecoveryManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(48));
    public static final TransmitHandler LIZJ;
    public static final ConcurrentHashMap<Integer, ConcurrentHashMap<String, Runnable>> LIZLLL;
    public static final ConcurrentHashMap<String, Integer> LJ;
    public static final Lazy LJFF;
    public static boolean LJI;
    public static final AtomicInteger LJII;
    public static final Lazy LJIIIIZZ;

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DisasterRecoveryManager_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = new ConcurrentHashMap<>();
        LJ = new ConcurrentHashMap<>();
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(46));
        LJII = new AtomicInteger(0);
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(47));
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
    }

    public static void LIZ(final int i, final C19545211Sd c19545211Sd) {
        List<C19547911Te> listLIZ;
        String str;
        List listSplit$default;
        final String str2;
        Lazy lazy = LJFF;
        if (((C0ISK) lazy.getValue()).LIZIZ() && (listLIZ = ((C0ISK) lazy.getValue()).LIZ()) != null && !listLIZ.isEmpty() && c19545211Sd != null && (str = c19545211Sd.LJJJLL) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null)) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check error: ");
            sb.append(i);
            sb.append(' ');
            sb.append(SystemClock.elapsedRealtime());
            GameCPLogger.LIZ("DisasterRecoveryManager", StringBuilderCache.release(sb));
            ConcurrentHashMap<Integer, ConcurrentHashMap<String, Runnable>> concurrentHashMap = LIZLLL;
            ConcurrentHashMap<String, Runnable> concurrentHashMap2 = concurrentHashMap.get(Integer.valueOf(i));
            if (concurrentHashMap2 != null && concurrentHashMap2.get(str2) != null) {
                GameCPLogger.LIZ("DisasterRecoveryManager", "recovery tasking");
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.11TZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DisasterRecoveryStrategy next;
                    ConcurrentHashMap<String, Runnable> concurrentHashMap3 = DisasterRecoveryManager.LIZLLL.get(Integer.valueOf(i));
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(str2);
                    }
                    ConcurrentHashMap<String, Integer> concurrentHashMap4 = DisasterRecoveryManager.LJ;
                    if (concurrentHashMap4.get(str2) == null) {
                        GameCPLogger.LIZ("DisasterRecoveryManager", "fake error");
                        return;
                    }
                    concurrentHashMap4.remove(str2);
                    DisasterRecoveryManager disasterRecoveryManager = DisasterRecoveryManager.LIZ;
                    C19547611Tb c19547611Tb = (C19547611Tb) ((HashMap) DisasterRecoveryManager.LJIIIIZZ.getValue()).get(Integer.valueOf(i));
                    if (c19547611Tb != null) {
                        C19545211Sd downloadInfo = c19545211Sd;
                        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                        Iterator<DisasterRecoveryStrategy> it = c19547611Tb.LIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                DisasterRecoveryStrategy disasterRecoveryStrategy = next;
                                disasterRecoveryStrategy.getClass();
                                C19547511Ta c19547511TaLIZIZ = disasterRecoveryStrategy.LIZIZ(downloadInfo);
                                if (c19547511TaLIZIZ.LIZIZ) {
                                    GameCPLogger.LIZ("DisasterRecoveryManager", "已经执行过一次了");
                                } else if (c19547511TaLIZIZ.LIZ.LIZJ() <= 0) {
                                    GameCPLogger.LIZ("DisasterRecoveryManager", "count <= 0");
                                } else {
                                    if (c19547511TaLIZIZ.LIZ.LIZJ() == 1) {
                                        GameCPLogger.LIZ("DisasterRecoveryManager", "count == 0");
                                        break;
                                    }
                                    if (c19547511TaLIZIZ.LIZ.LJIIJJI() <= 0) {
                                        GameCPLogger.LIZ("DisasterRecoveryManager", "timeWindow <= 0");
                                    } else {
                                        int iLIZJ = c19547511TaLIZIZ.LIZ.LIZJ();
                                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        if (c19547511TaLIZIZ.LIZJ.size() < iLIZJ) {
                                            c19547511TaLIZIZ.LIZJ.add(0, Long.valueOf(jElapsedRealtime));
                                        }
                                        if (c19547511TaLIZIZ.LIZJ.size() < iLIZJ) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("频次：");
                                            sb2.append(c19547511TaLIZIZ.LIZJ.size());
                                            sb2.append(", 不满足");
                                            GameCPLogger.LIZ("DisasterRecoveryManager", StringBuilderCache.release(sb2));
                                        } else {
                                            int i2 = iLIZJ - 1;
                                            Long l = c19547511TaLIZIZ.LIZJ.get(i2);
                                            Intrinsics.checkNotNullExpressionValue(l, "get(...)");
                                            if (jElapsedRealtime - l.longValue() <= c19547511TaLIZIZ.LIZ.LJIIJJI() * 1000) {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("频次：");
                                                sb3.append(c19547511TaLIZIZ.LIZJ.size());
                                                sb3.append(", 满足时间窗口");
                                                GameCPLogger.LIZ("DisasterRecoveryManager", StringBuilderCache.release(sb3));
                                                break;
                                            }
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("频次：");
                                            sb4.append(c19547511TaLIZIZ.LIZJ.size());
                                            sb4.append(", 不满足时间窗口");
                                            GameCPLogger.LIZ("DisasterRecoveryManager", StringBuilderCache.release(sb4));
                                            c19547511TaLIZIZ.LIZJ.remove(i2);
                                            c19547511TaLIZIZ.LIZJ.add(0, Long.valueOf(jElapsedRealtime));
                                        }
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        DisasterRecoveryStrategy disasterRecoveryStrategy2 = next;
                        if (disasterRecoveryStrategy2 != null) {
                            C19547511Ta c19547511TaLIZIZ2 = disasterRecoveryStrategy2.LIZIZ(downloadInfo);
                            if (!c19547511TaLIZIZ2.LIZIZ) {
                                if (disasterRecoveryStrategy2.LIZ.LIZ() == 1) {
                                    disasterRecoveryStrategy2.LIZ(downloadInfo, c19547511TaLIZIZ2);
                                } else {
                                    if (!DisasterRecoveryManager.LJI && DisasterRecoveryManager.LJII.get() < 0) {
                                        return;
                                    }
                                    disasterRecoveryStrategy2.LIZ(downloadInfo, c19547511TaLIZIZ2);
                                }
                            }
                        }
                    }
                }
            };
            ConcurrentHashMap<String, Runnable> concurrentHashMap3 = concurrentHashMap.get(Integer.valueOf(i));
            if (concurrentHashMap3 == null) {
                concurrentHashMap3 = new ConcurrentHashMap<>();
                concurrentHashMap.put(Integer.valueOf(i), concurrentHashMap3);
            }
            concurrentHashMap3.put(str2, runnable);
            LIZJ.post(runnable);
        }
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
        String url;
        List listSplit$default;
        Object orNull;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        if (baseException != null && (url = downloadInfo.getUrl()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null)) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) != null) {
            LJ.put(orNull, Integer.valueOf(baseException.getErrorCode()));
        }
    }
}
