package com.bytedance.android.gamecp.business.downloadopt;

import X.C11QV;
import X.C11U6;
import X.C11XO;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19616311iA;
import X.InterfaceC19541411Qr;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.GameStatusCacheHelper;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteDownloaderOpt {
    public static final GamePromoteDownloaderOpt LIZ = new GamePromoteDownloaderOpt();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(49));
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Runnable> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, C19545211Sd>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C19545211Sd> LJFF = new ConcurrentHashMap<>();
    public static final TransmitHandler LJI;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GamePromoteDownloaderOpt_<clinit>_mMainHandler");
        LJI = transmitHandler;
    }

    public final void LJFF(C19545211Sd c19545211Sd) {
        String str;
        int iIntValue;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJLIIIJLLLLLLLZ;
            Integer num = c19545211Sd.LJIJI;
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (TextUtils.isEmpty(str) && c19545211Sd != null) {
                ConcurrentHashMap<String, ConcurrentHashMap<Integer, C19545211Sd>> concurrentHashMap = LJ;
                ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap2 = concurrentHashMap.get(str);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap<>();
                    Intrinsics.checkNotNull(str);
                    concurrentHashMap.put(str, concurrentHashMap2);
                }
                concurrentHashMap2.put(Integer.valueOf(iIntValue), c19545211Sd);
                return;
            }
        }
        str = null;
        iIntValue = 0;
        if (TextUtils.isEmpty(str)) {
        }
    }

    public static void LIZ(Context context) {
        try {
            if (C11XO.LIZ() == null) {
                if ((context != null || (context = HostProxy.getHostService().getHostContext().getAppContext()) != null) && context.getApplicationContext() != null) {
                    C11XO.LIZIZ = context.getApplicationContext();
                } else {
                    throw new IllegalArgumentException("Context is null");
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadopt.GamePromoteDownloaderOpt", "initContext", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LIZIZ(Context context, C19545211Sd c19545211Sd) {
        if (context != null && c19545211Sd != null) {
            if (!C11U6.LJII(c19545211Sd.LJJJIL)) {
                GameCPLogger.LIZIZ("GamePromoteDownloader", "error not support android");
                return false;
            }
            String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
            if (str != null && str.length() != 0) {
                if (c19545211Sd.LJIJI != null) {
                    return true;
                }
                GameCPLogger.LIZIZ("GamePromoteDownloader", "error token is null");
                return false;
            }
            GameCPLogger.LIZIZ("GamePromoteDownloader", "error taskGroup is null or empty");
            return false;
        }
        GameCPLogger.LIZIZ("GamePromoteDownloader", "error params is null");
        return false;
    }

    public final void LIZLLL(Context context, final C19545211Sd c19545211Sd) {
        LIZ(context);
        ConcurrentHashMap<String, C19545211Sd> concurrentHashMap = LJFF;
        String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str);
        C19545211Sd c19545211Sd2 = concurrentHashMap.get(str);
        if (c19545211Sd2 != null) {
            LJ(context, c19545211Sd2);
        }
        String str2 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str2);
        concurrentHashMap.put(str2, c19545211Sd);
        ((InterfaceC19541411Qr) LIZIZ.getValue()).LIZLLL(context, c19545211Sd, new C11QV() { // from class: X.11Qt
            @Override // X.C11QV
            public final void onDownloadStart() {
                ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap3.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ)) && (concurrentHashMap2 = concurrentHashMap3.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) != null) {
                        Iterator<Map.Entry<Integer, IGameDownloadListener>> it = concurrentHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            IGameDownloadListener value = it.next().getValue();
                            if (value instanceof C11QV) {
                                ((C11QV) value).onDownloadStart();
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() {
                C19545211Sd c19545211Sd3;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 7, null, false, 12);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.onUpdate();
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() {
                String str3;
                Integer num;
                C19545211Sd c19545211Sd3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCancel: taskGroup:");
                C19545211Sd c19545211Sd4 = c19545211Sd;
                if (c19545211Sd4 != null) {
                    str3 = c19545211Sd4.LJJLIIIJLLLLLLLZ;
                } else {
                    str3 = null;
                }
                sb.append(str3);
                sb.append(", token:");
                C19545211Sd c19545211Sd5 = c19545211Sd;
                if (c19545211Sd5 != null) {
                    num = c19545211Sd5.LJIJI;
                } else {
                    num = null;
                }
                sb.append(num);
                GameCPLogger.LIZIZ("GamePromoteDownloader", StringBuilderCache.release(sb));
                String str4 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str4 != null && str4.length() > 0) {
                    LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                    GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 4, null, false, 12);
                    String strValueOf = String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ);
                    GamePromoteDownloaderOpt.LJFF.remove(strValueOf);
                    ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ.get(strValueOf);
                    if (concurrentHashMap2 != null) {
                        C19545211Sd c19545211Sd6 = c19545211Sd;
                        ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap3 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd6.LJJLIIIJLLLLLLLZ));
                        for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap2.entrySet()) {
                            if (concurrentHashMap3 != null && (c19545211Sd3 = concurrentHashMap3.get(entry.getKey())) != null) {
                                c19545211Sd3.LJJZZIII = c19545211Sd6.LJJZZIII;
                            }
                            IGameDownloadListener value = entry.getValue();
                            if (value != null) {
                                value.onCancel();
                            }
                        }
                    }
                    ConcurrentHashMap<String, Runnable> concurrentHashMap4 = GamePromoteDownloaderOpt.LIZLLL;
                    Runnable runnable = concurrentHashMap4.get(strValueOf);
                    if (runnable != null) {
                        DisasterRecoveryManager.LIZJ.post(runnable);
                    }
                    concurrentHashMap4.remove(strValueOf);
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() {
                ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2;
                C19545211Sd c19545211Sd3;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap3.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ)) && (concurrentHashMap2 = concurrentHashMap3.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) != null) {
                        C19545211Sd c19545211Sd4 = c19545211Sd;
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd4.LJIIJ, 0, null, false, 12);
                        ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                        for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap2.entrySet()) {
                            if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                C19542011Qx c19542011Qx = c19545211Sd3.LJLJJLL;
                                C19542011Qx c19542011Qx2 = c19545211Sd4.LJLJJLL;
                                c19542011Qx.LIZLLL = c19542011Qx2.LIZLLL;
                                c19542011Qx.LJ = c19542011Qx2.LJ;
                            }
                            IGameDownloadListener value = entry.getValue();
                            if (value != null) {
                                value.onReady();
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str3) {
                C19545211Sd c19545211Sd3;
                String str4 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str4 != null && str4.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 3, str3, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.LJJI(str3);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i) {
                ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap3.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ)) && (concurrentHashMap2 = concurrentHashMap3.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) != null) {
                        Iterator<Map.Entry<Integer, IGameDownloadListener>> it = concurrentHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            IGameDownloadListener value = it.next().getValue();
                            if (value != null) {
                                value.LLJJ(i);
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i) {
                ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap3.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ)) && (concurrentHashMap2 = concurrentHashMap3.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) != null) {
                        Iterator<Map.Entry<Integer, IGameDownloadListener>> it = concurrentHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            IGameDownloadListener value = it.next().getValue();
                            if (value != null) {
                                value.R(i);
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIJJ(int r12) {
                /*
                    r11 = this;
                    X.11Sd r0 = r1
                    java.lang.String r0 = r0.LJJLIIIJLLLLLLLZ
                    if (r0 == 0) goto L9b
                    int r0 = r0.length()
                    if (r0 <= 0) goto L9b
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener>> r1 = com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt.LIZJ
                    X.11Sd r0 = r1
                    java.lang.String r0 = r0.LJJLIIIJLLLLLLLZ
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = r1.containsKey(r0)
                    if (r0 == 0) goto L9b
                    X.11Sd r0 = r1
                    java.lang.String r0 = r0.LJJLIIIJLLLLLLLZ
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    java.lang.Object r2 = r1.get(r0)
                    java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
                    if (r2 == 0) goto L9b
                    X.11Sd r6 = r1
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.Integer, X.11Sd>> r1 = com.bytedance.android.gamecp.business.downloadopt.GamePromoteDownloaderOpt.LJ
                    java.lang.String r0 = r6.LJJLIIIJLLLLLLLZ
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    java.lang.Object r5 = r1.get(r0)
                    java.util.concurrent.ConcurrentHashMap r5 = (java.util.concurrent.ConcurrentHashMap) r5
                    java.util.Set r0 = r2.entrySet()
                    java.util.Iterator r10 = r0.iterator()
                L44:
                    boolean r0 = r10.hasNext()
                    if (r0 == 0) goto L9b
                    java.lang.Object r7 = r10.next()
                    java.util.Map$Entry r7 = (java.util.Map.Entry) r7
                    if (r5 == 0) goto L99
                    java.lang.Object r0 = r7.getKey()
                    java.lang.Object r8 = r5.get(r0)
                    X.11Sd r8 = (X.C19545211Sd) r8
                    if (r8 == 0) goto L68
                    X.11Qx r2 = r8.LJLJJLL
                    if (r2 == 0) goto L68
                    X.11Qx r0 = r6.LJLJJLL
                    long r0 = r0.LIZIZ
                    r2.LIZIZ = r0
                L68:
                    X.11Qx r9 = r6.LJLJJLL
                    long r3 = r9.LJIIL
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L96
                    if (r8 == 0) goto L8a
                    X.11Qx r0 = r8.LJLJJLL
                    if (r0 == 0) goto L7a
                    r0.LJIIL = r3
                L7a:
                    X.11Qx r1 = r8.LJLJJLL
                    if (r1 == 0) goto L82
                    com.bytedance.android.gamecp.base.core.service.depend.ProgressData r0 = r9.LJIIJ
                    r1.LJIIJ = r0
                L82:
                    X.11Qx r2 = r8.LJLJJLL
                    if (r2 == 0) goto L8a
                    long r0 = r9.LJIILIIL
                    r2.LJIILIIL = r0
                L8a:
                    java.lang.Object r0 = r7.getValue()
                    com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener r0 = (com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener) r0
                    if (r0 == 0) goto L44
                    r0.LJIJJ(r12)
                    goto L44
                L96:
                    if (r8 == 0) goto L8a
                    goto L82
                L99:
                    r8 = 0
                    goto L68
                L9b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19541611Qt.LJIJJ(int):void");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) {
                C19545211Sd c19545211Sd3;
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 2, progressData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                    C19542011Qx c19542011Qx = c19545211Sd3.LJLJJLL;
                                    C19542011Qx c19542011Qx2 = c19545211Sd4.LJLJJLL;
                                    c19542011Qx.LIZLLL = c19542011Qx2.LIZLLL;
                                    c19542011Qx.LJ = c19542011Qx2.LJ;
                                    c19542011Qx.LJIIJ = progressData;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.LJJLIIIIJ(progressData);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) {
                C19545211Sd c19545211Sd3;
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 1, progressData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                    C19542011Qx c19542011Qx = c19545211Sd3.LJLJJLL;
                                    C19542011Qx c19542011Qx2 = c19545211Sd4.LJLJJLL;
                                    c19542011Qx.LIZLLL = c19542011Qx2.LIZLLL;
                                    c19542011Qx.LJ = c19542011Qx2.LJ;
                                    c19542011Qx.LJIIJ = progressData;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.LJJLIIIJJI(progressData);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i) {
                C19545211Sd c19545211Sd3;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 5, null, false, 12);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                    C19542011Qx c19542011Qx = c19545211Sd3.LJLJJLL;
                                    C19542011Qx c19542011Qx2 = c19545211Sd4.LJLJJLL;
                                    c19542011Qx.LJFF = c19542011Qx2.LJFF;
                                    c19542011Qx.LIZLLL = c19542011Qx2.LIZLLL;
                                    c19542011Qx.LJ = c19542011Qx2.LJ;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.onError(i);
                                }
                            }
                        }
                        DisasterRecoveryManager disasterRecoveryManager = DisasterRecoveryManager.LIZ;
                        DisasterRecoveryManager.LIZ(i, c19545211Sd);
                    }
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) {
                C19545211Sd c19545211Sd3;
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOpt.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 6, installedFinishData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOpt.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
                            for (Map.Entry<Integer, IGameDownloadListener> entry : concurrentHashMap3.entrySet()) {
                                if (concurrentHashMap4 != null && (c19545211Sd3 = concurrentHashMap4.get(entry.getKey())) != null) {
                                    c19545211Sd3.LJJZZIII = c19545211Sd4.LJJZZIII;
                                }
                                IGameDownloadListener value = entry.getValue();
                                if (value != null) {
                                    value.onInstalled(installedFinishData);
                                }
                            }
                        }
                    }
                }
            }
        });
        Lazy lazy = GameApkMd5Manager.LIZ;
        GameApkMd5Manager.LIZIZ(c19545211Sd.LJIIJ, c19545211Sd.LJJLIIIJJIZ, "game_downloader_subscribe", null);
    }

    public final void LJ(Context context, C19545211Sd c19545211Sd) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSubscribeInner: ");
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJJZI;
        } else {
            str = null;
        }
        sb.append(str);
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
        if (context != null && c19545211Sd != null) {
            ConcurrentHashMap<String, C19545211Sd> concurrentHashMap = LJFF;
            TypeIntrinsics.asMutableMap(concurrentHashMap).remove(c19545211Sd.LJJLIIIJLLLLLLLZ);
            LIZ(context);
            ((InterfaceC19541411Qr) LIZIZ.getValue()).LIZIZ(context, c19545211Sd);
        }
    }

    public final void LIZJ(Context context, C19545211Sd c19545211Sd, IGameDownloadListener iGameDownloadListener, boolean z) {
        if (!LIZIZ(context, c19545211Sd)) {
            return;
        }
        Intrinsics.checkNotNull(c19545211Sd);
        if (Intrinsics.areEqual("search", c19545211Sd.LJFF)) {
            C19616311iA c19616311iALIZ = C19616311iA.h.LIZ();
            String str = c19545211Sd.LJIIJ;
            if (str != null) {
                c19616311iALIZ.e.put(str, c19545211Sd.LIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribe: ");
        sb.append(c19545211Sd.LJJJJZI);
        sb.append(", token:");
        sb.append(c19545211Sd.LJIJI);
        sb.append(", page:");
        sb.append(c19545211Sd.LJFF);
        sb.append(" allChannelPkgList ");
        sb.append(c19545211Sd.LIZ);
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
        if (iGameDownloadListener == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribe error: taskGroup:");
            sb2.append(c19545211Sd.LJJLIIIJLLLLLLLZ);
            GameCPLogger.LIZIZ("GamePromoteDownloader", StringBuilderCache.release(sb2));
            return;
        }
        ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(c19545211Sd.LJJLIIIJLLLLLLLZ)) {
            ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2 = concurrentHashMap.get(c19545211Sd.LJJLIIIJLLLLLLLZ);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>();
            }
            Integer num = c19545211Sd.LJIJI;
            Intrinsics.checkNotNull(num);
            if (!concurrentHashMap2.containsKey(num)) {
                Integer num2 = c19545211Sd.LJIJI;
                Intrinsics.checkNotNull(num2);
                concurrentHashMap2.put(num2, iGameDownloadListener);
            }
            LJFF(c19545211Sd);
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("subscribe completed : taskGroup:");
                sb3.append(c19545211Sd.LJJLIIIJLLLLLLLZ);
                GameCPLogger.LIZIZ("GamePromoteDownloader", StringBuilderCache.release(sb3));
                return;
            }
            ConcurrentHashMap<String, C19545211Sd> concurrentHashMap3 = LJFF;
            String str2 = c19545211Sd.LJJLIIIJLLLLLLLZ;
            Intrinsics.checkNotNull(str2);
            C19545211Sd c19545211Sd2 = concurrentHashMap3.get(str2);
            if (c19545211Sd2 != null) {
                LJ(context, c19545211Sd2);
                C19542011Qx c19542011Qx = c19545211Sd2.LJLJJLL;
                float f = c19542011Qx.LJIIIIZZ;
                if (f > 0.0f) {
                    c19545211Sd.LJLJJLL.LJIIIIZZ = f;
                }
                long j = c19542011Qx.LJIIL;
                if (j > 0) {
                    c19545211Sd.LJLJJLL.LJIIL = j;
                }
                long j2 = c19542011Qx.LJIILIIL;
                if (j2 > 0) {
                    c19545211Sd.LJLJJLL.LJIILIIL = j2;
                }
            }
            Intrinsics.checkNotNull(context);
            LIZLLL(context, c19545211Sd);
            return;
        }
        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap4 = new ConcurrentHashMap<>();
        Integer num3 = c19545211Sd.LJIJI;
        Intrinsics.checkNotNull(num3);
        concurrentHashMap4.put(num3, iGameDownloadListener);
        String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str3);
        concurrentHashMap.put(str3, concurrentHashMap4);
        LJFF(c19545211Sd);
        Intrinsics.checkNotNull(context);
        LIZLLL(context, c19545211Sd);
    }
}
