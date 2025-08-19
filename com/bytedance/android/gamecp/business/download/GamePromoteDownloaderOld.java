package com.bytedance.android.gamecp.business.download;

import X.C11QV;
import X.C11U6;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19616311iA;
import X.InterfaceC19541411Qr;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld;
import com.bytedance.android.gamecp.business.download.GameStatusCacheHelper;
import com.bytedance.android.gamecp.business.download.recovery.DisasterRecoveryManager;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class GamePromoteDownloaderOld {
    public static final GamePromoteDownloaderOld LIZ = new GamePromoteDownloaderOld();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(37));
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Runnable> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, C19545211Sd>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C19545211Sd> LJFF = new ConcurrentHashMap<>();

    public final void LJII(C19545211Sd c19545211Sd) {
        int iIntValue;
        String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Integer num = c19545211Sd.LJIJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ConcurrentHashMap<String, ConcurrentHashMap<Integer, C19545211Sd>> concurrentHashMap = LJ;
        ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap2 = concurrentHashMap.get(str);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            Intrinsics.checkNotNull(str);
            concurrentHashMap.put(str, concurrentHashMap2);
        }
        concurrentHashMap2.put(Integer.valueOf(iIntValue), c19545211Sd);
    }

    public final void LIZIZ(Context context, C19545211Sd c19545211Sd) {
        if (!LIZJ(context, c19545211Sd)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelDownload: ");
        Intrinsics.checkNotNull(c19545211Sd);
        sb.append(c19545211Sd.LJJJJZI);
        GameCPLogger.LIZJ("GamePromoteDownloader", StringBuilderCache.release(sb));
        InterfaceC19541411Qr interfaceC19541411Qr = (InterfaceC19541411Qr) LIZIZ.getValue();
        Intrinsics.checkNotNull(context);
        interfaceC19541411Qr.LIZ(context, c19545211Sd);
    }

    public final boolean LIZJ(Context context, C19545211Sd c19545211Sd) {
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

    public final void LJFF(Context context, final C19545211Sd c19545211Sd) {
        ConcurrentHashMap<String, C19545211Sd> concurrentHashMap = LJFF;
        String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str);
        C19545211Sd c19545211Sd2 = concurrentHashMap.get(str);
        if (c19545211Sd2 != null) {
            LJI(context, c19545211Sd2);
        }
        String str2 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str2);
        concurrentHashMap.put(str2, c19545211Sd);
        LIZLLL(1030, c19545211Sd);
        ((InterfaceC19541411Qr) LIZIZ.getValue()).LIZLLL(context, c19545211Sd, new C11QV() { // from class: X.11Qu
            @Override // X.C11QV
            public final void onDownloadStart() {
                ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2;
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOld.LIZJ;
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 7, null, false, 12);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    GamePromoteDownloaderOld.LJFF.remove(strValueOf);
                    ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ.get(strValueOf);
                    if (concurrentHashMap2 != null) {
                        C19545211Sd c19545211Sd6 = c19545211Sd;
                        ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap3 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd6.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, Runnable> concurrentHashMap4 = GamePromoteDownloaderOld.LIZLLL;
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap3.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ)) && (concurrentHashMap2 = concurrentHashMap3.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) != null) {
                        C19545211Sd c19545211Sd4 = c19545211Sd;
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd4.LJIIJ, 0, null, false, 12);
                        ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 3, str3, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOld.LIZJ;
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap3 = GamePromoteDownloaderOld.LIZJ;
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
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener>> r1 = com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LIZJ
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
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.Integer, X.11Sd>> r1 = com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LJ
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
                throw new UnsupportedOperationException("Method not decompiled: X.C19541711Qu.LJIJJ(int):void");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) {
                C19545211Sd c19545211Sd3;
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
                if (str3 != null && str3.length() > 0) {
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 2, progressData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 1, progressData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 5, null, false, 12);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
                    ConcurrentHashMap<String, ConcurrentHashMap<Integer, IGameDownloadListener>> concurrentHashMap2 = GamePromoteDownloaderOld.LIZJ;
                    if (concurrentHashMap2.containsKey(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ))) {
                        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
                        GameStatusCacheHelper.LIZLLL(c19545211Sd.LJIIJ, 6, installedFinishData, false, 8);
                        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap3 = concurrentHashMap2.get(String.valueOf(c19545211Sd.LJJLIIIJLLLLLLLZ));
                        if (concurrentHashMap3 != null) {
                            C19545211Sd c19545211Sd4 = c19545211Sd;
                            ConcurrentHashMap<Integer, C19545211Sd> concurrentHashMap4 = GamePromoteDownloaderOld.LJ.get(String.valueOf(c19545211Sd4.LJJLIIIJLLLLLLLZ));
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
        GameApkMd5Manager.LIZIZ(c19545211Sd.LJIIJ, c19545211Sd.LJJLIIIJJIZ, "tt_downloader_subscribe", null);
    }

    public final void LJI(Context context, C19545211Sd c19545211Sd) throws JSONException {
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
            LIZLLL(1031, c19545211Sd);
            ((InterfaceC19541411Qr) LIZIZ.getValue()).LIZIZ(context, c19545211Sd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r8, X.C19545211Sd r9) throws org.json.JSONException {
        /*
            java.lang.String r3 = "gamecp_no_attribution"
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            r6 = 0
            if (r9 == 0) goto La2
            java.lang.String r1 = r9.LJJJJZI
        Lc:
            java.lang.String r0 = "game_name"
            r4.put(r0, r1)
            if (r9 == 0) goto L9f
            java.lang.String r1 = r9.LJIIJ
        L15:
            java.lang.String r0 = "game_id"
            r4.put(r0, r1)
            if (r9 == 0) goto L9d
            java.lang.String r1 = r9.LJJJLL
        L1e:
            java.lang.String r0 = "url"
            r4.put(r0, r1)
            if (r9 == 0) goto L9b
            java.lang.String r1 = r9.LJJLIIIJLLLLLLLZ
        L27:
            java.lang.String r0 = "task_group"
            r4.put(r0, r1)
            if (r9 == 0) goto L99
            java.lang.String r1 = r9.LJFF
        L30:
            java.lang.String r0 = "page"
            r4.put(r0, r1)
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r8 != r0) goto Lcd
            if (r9 == 0) goto L97
            int r0 = r9.LJJZZIII
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L41:
            java.lang.String r0 = "cur_status"
            r4.put(r0, r1)
            r2 = 0
            if (r9 == 0) goto L95
            java.lang.String r5 = r9.LJJJLL
            if (r5 == 0) goto L95
            java.lang.String r1 = "append"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.contains$default(r5, r1, r2, r0, r6)
            r0 = 1
            if (r1 != r0) goto L95
        L57:
            java.lang.String r5 = "1"
            java.lang.String r7 = "0"
            if (r0 == 0) goto L93
            r1 = r5
        L5e:
            java.lang.String r0 = "has_append"
            r4.put(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 == 0) goto Lcd
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostUserService r0 = r0.getUserService()
            if (r0 == 0) goto L91
            X.11mL r0 = r0.user()
            if (r0 == 0) goto L91
            java.lang.String r1 = r0.getCurrentUserId()
            if (r1 == 0) goto L91
        L7f:
            java.lang.String r0 = "no_channel_uid"
            r4.put(r0, r1)
            if (r9 == 0) goto L8f
            java.lang.String r0 = r9.LJJLIIIJLJLI
        L88:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lcd
            goto La5
        L8f:
            r0 = r6
            goto L88
        L91:
            r1 = r6
            goto L7f
        L93:
            r1 = r7
            goto L5e
        L95:
            r0 = 0
            goto L57
        L97:
            r1 = r6
            goto L41
        L99:
            r1 = r6
            goto L30
        L9b:
            r1 = r6
            goto L27
        L9d:
            r1 = r6
            goto L1e
        L9f:
            r1 = r6
            goto L15
        La2:
            r1 = r6
            goto Lc
        La5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb6
            if (r9 == 0) goto Lab
            java.lang.String r6 = r9.LJJLIIIJLJLI     // Catch: java.lang.Exception -> Lb6
        Lab:
            r0.<init>(r6)     // Catch: java.lang.Exception -> Lb6
            int r0 = r0.optInt(r3, r2)     // Catch: java.lang.Exception -> Lb6
            r4.put(r3, r0)     // Catch: java.lang.Exception -> Lb6
            goto Lcd
        Lb6:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.b.a.g.bu.do.GamePromoteDownloaderOld"
            java.lang.String r0 = "modowsta"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "GamePromoteDownloader"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZIZ(r0, r1)
        Lcd:
            X.C19610911hI.LIZIZ(r8, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LIZLLL(int, X.11Sd):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r9, X.C19545211Sd r10) {
        /*
            r8 = this;
            boolean r0 = r8.LIZJ(r9, r10)
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "action: "
            r1.append(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            java.lang.String r0 = r10.LJJJJZI
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GamePromoteDownloader"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZJ(r0, r1)
            java.lang.String r0 = r10.LJJLIIIJLLLLLLLZ
            r6 = 0
            if (r0 == 0) goto La0
            int r0 = r0.length()
            if (r0 <= 0) goto La0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.11Sd> r1 = com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LJFF
            java.lang.String r0 = r10.LJJLIIIJLLLLLLLZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto La0
            java.lang.String r0 = r10.LJJLIIIJLLLLLLLZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r7 = r1.get(r0)
            X.11Sd r7 = (X.C19545211Sd) r7
            if (r7 == 0) goto Lc2
            java.lang.String r1 = r7.LJJJLL
        L4a:
            java.lang.String r0 = r10.LJJJLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L55
            r8.LJI(r9, r7)
        L55:
            r2 = 0
            if (r7 == 0) goto La0
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto L6e
            float r0 = r0.LJIIIIZZ
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L6e
            X.11Qx r1 = r10.LJLJJLL
            if (r7 == 0) goto L6c
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto L6c
            float r2 = r0.LJIIIIZZ
        L6c:
            r1.LJIIIIZZ = r2
        L6e:
            r2 = 0
            if (r7 == 0) goto La0
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto L8a
            long r0 = r0.LJIIL
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L88
            X.11Qx r4 = r10.LJLJJLL
            if (r7 == 0) goto Lbf
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto Lbf
            long r0 = r0.LJIIL
        L86:
            r4.LJIIL = r0
        L88:
            if (r7 == 0) goto La0
        L8a:
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto La0
            long r4 = r0.LJIILIIL
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto La0
            X.11Qx r1 = r10.LJLJJLL
            if (r7 == 0) goto L9e
            X.11Qx r0 = r7.LJLJJLL
            if (r0 == 0) goto L9e
            long r2 = r0.LJIILIIL
        L9e:
            r1.LJIILIIL = r2
        La0:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r8.LJFF(r9, r10)
            r0 = 1001(0x3e9, float:1.403E-42)
            LIZLLL(r0, r10)
            com.bytedance.android.gamecp.business.GamePromoteTrack.LJIIJ(r10)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.android.gamecp.business.download.DownloadListManager.LIZ
            com.bytedance.android.gamecp.business.download.DownloadListManager.LIZ(r9, r10, r6)
            kotlin.Lazy r0 = com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.11Qr r0 = (X.InterfaceC19541411Qr) r0
            r0.LIZJ(r9, r10)
            return
        Lbf:
            r0 = 0
            goto L86
        Lc2:
            r1 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld.LIZ(android.content.Context, X.11Sd):void");
    }

    public final void LJ(Context context, C19545211Sd c19545211Sd, IGameDownloadListener iGameDownloadListener, boolean z) {
        if (!LIZJ(context, c19545211Sd)) {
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
            sb2.append(" listener is null");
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
            LJII(c19545211Sd);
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
                LJI(context, c19545211Sd2);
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
            LJFF(context, c19545211Sd);
            return;
        }
        ConcurrentHashMap<Integer, IGameDownloadListener> concurrentHashMap4 = new ConcurrentHashMap<>();
        Integer num3 = c19545211Sd.LJIJI;
        Intrinsics.checkNotNull(num3);
        concurrentHashMap4.put(num3, iGameDownloadListener);
        String str3 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNull(str3);
        concurrentHashMap.put(str3, concurrentHashMap4);
        LJII(c19545211Sd);
        Intrinsics.checkNotNull(context);
        LJFF(context, c19545211Sd);
    }
}
