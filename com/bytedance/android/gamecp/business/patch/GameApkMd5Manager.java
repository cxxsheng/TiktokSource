package com.bytedance.android.gamecp.business.patch;

import X.C11NB;
import X.C1921370zzQ;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.KevaLRUCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameApkMd5Manager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(146));
    public static final TransmitHandler LIZIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZJ;
    public static final ConcurrentHashMap<String, Long> LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameApkMd5Manager_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = new ConcurrentHashMap<>();
        LIZLLL = new ConcurrentHashMap<>();
    }

    public static void LJFF(String str) {
        Object next;
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZLLL;
        concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCalculatedTimestamp() pkgName: ");
        sb.append(str);
        sb.append(", timestamp: ");
        sb.append(concurrentHashMap.get(str));
        GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb));
        if (concurrentHashMap.size() > 32) {
            Iterator<T> it = concurrentHashMap.entrySet().iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long jLongValue = ((Number) ((Map.Entry) next).getValue()).longValue();
                    do {
                        Object next2 = it.next();
                        long jLongValue2 = ((Number) ((Map.Entry) next2).getValue()).longValue();
                        if (jLongValue > jLongValue2) {
                            next = next2;
                            jLongValue = jLongValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", "calculateGameApkMd5Async() calculatedMap remove oldestKey: " + ((String) entry.getKey()));
                LIZLLL.remove(entry.getKey());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.content.pm.PackageInfo r11, java.lang.String r12) {
        /*
            r7 = r11
            java.lang.String r2 = r7.versionName
            r3 = 101326(0x18bce, float:1.41988E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L7c
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L7c
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "J"
            r10.<init>(r1, r0)
            r0 = -1609945259(0xffffffffa00a2f55, float:-1.1704716E-19)
            r10.setHashTokenValue(r0)
            r0 = 1
            r10.psm = r0
            r4 = 101326(0x18bce, float:1.41988E-40)
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "lastUpdateTime"
            java.lang.String r9 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6d
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "lastUpdateTime"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L53:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r12)
            r3 = 95
            r4.append(r3)
            r4.append(r2)
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            return r0
        L6d:
            long r0 = r7.lastUpdateTime
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "lastUpdateTime"
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L53
        L7c:
            long r0 = r7.lastUpdateTime
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.patch.GameApkMd5Manager.LIZJ(android.content.pm.PackageInfo, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZLLL(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "sourceFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r5 == 0) goto L12
            int r0 = r5.length()
            if (r0 == 0) goto L12
            r0 = 0
        Le:
            r4 = 0
            if (r0 == 0) goto L14
            return r4
        L12:
            r0 = 1
            goto Le
        L14:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C11TE.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getPkgName() gameId: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IncrementPkgUtils"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r0, r1)
            if (r5 == 0) goto L9a
            int r0 = r5.length()
            if (r0 == 0) goto L9a
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C11TE.LIZ
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
        L3b:
            boolean r1 = com.bytedance.android.gamecp.common.utils.UtilsKt.LIZIZ(r0)
            if (r1 == 0) goto L75
            if (r0 == 0) goto L98
            kotlin.Pair r3 = LJ(r5, r0, r6)
        L47:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = " localApkMd5: "
            r2.append(r1)
            if (r3 == 0) goto L58
            java.lang.Object r4 = r3.getFirst()
            java.lang.String r4 = (java.lang.String) r4
        L58:
            r2.append(r4)
            java.lang.String r1 = " gameId:"
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = " pkgName:"
            r2.append(r1)
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "game_apk_md5_GameApkMd5Manager"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r0, r1)
            return r3
        L75:
            com.bytedance.android.gamecp.business.compress.AirCompressReport r1 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ
            java.lang.String r1 = "gameId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r1 = "source_from"
            r3.put(r1, r6)
            java.lang.String r1 = "game_id"
            r3.put(r1, r5)
            com.bytedance.android.gamecp.host_api.service.IHostService r1 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLogService r2 = r1.getLogService()
            java.lang.String r1 = "patch_calculate_md5_get_pkg_fail"
            r2.logV3(r1, r3)
        L98:
            r3 = r4
            goto L47
        L9a:
            java.lang.String r0 = ""
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.patch.GameApkMd5Manager.LIZLLL(java.lang.String, java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00c2: INVOKE (r1v3 ?? I:java.lang.StringBuilder), (r7 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:50725058), block:B:20:0x00af */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00e5: INVOKE (r1v2 ?? I:java.lang.StringBuilder), (r7 I:java.lang.String) VIRTUAL call: java.lang.StringBuilder.append(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (c)] (LINE:50725093), block:B:22:0x00d2 */
    public static Pair LJ(String str, String str2, String from) {
        boolean z;
        String strAppend;
        String strAppend2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            PackageManager packageManager = C11NB.LIZ().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str2, 0);
            int i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            Intrinsics.checkNotNull(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
            String strLIZJ = LIZJ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, str2);
            String strLIZ = KevaLRUCache.LIZ(strLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGameApkMd5() key:");
            sb.append(strLIZJ);
            sb.append(" ,md5:");
            sb.append(strLIZ);
            sb.append(" ,versionCode:");
            sb.append(i);
            sb.append(", from:");
            sb.append(from);
            sb.append(" ,gameId:");
            sb.append(str);
            GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb));
            boolean zLIZIZ = UtilsKt.LIZIZ(strLIZ);
            AirCompressReport airCompressReport = AirCompressReport.LIZ;
            AirCompressReport.LJIIJ(str, str2, i, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, zLIZIZ, from, strLIZ);
            if (zLIZIZ) {
                Intrinsics.checkNotNull(strLIZ);
                return new Pair(strLIZ, Integer.valueOf(i));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGameApkMd5()_");
            sb2.append(from);
            LIZIZ(str, str2, StringBuilderCache.release(sb2), null);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.patch.GameApkMd5Manager", "getGameApkMd5", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof PackageManager.NameNotFoundException) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getGameApkMd5() from:");
                sb3.append(from);
                sb3.append(", pkg:");
                sb3.append(str2);
                sb3.append(", gameId:");
                sb3.append(strAppend2);
                sb3.append(" not found, this package not install");
                GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb3));
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getGameApkMd5() from:");
            sb4.append(from);
            sb4.append(", pkg:");
            sb4.append(str2);
            sb4.append(", gameId:");
            sb4.append(strAppend);
            sb4.append(" has no md5");
            GameCPLogger.e("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb4), e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C11TJ LIZ(java.lang.String r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.patch.GameApkMd5Manager.LIZ(java.lang.String, java.lang.String, java.lang.String):X.11TJ");
    }

    public static void LIZIZ(final String str, final String str2, final String from, final Function1 function1) {
        Long l;
        Intrinsics.checkNotNullParameter(from, "from");
        C1921370zzQ c1921370zzQ = C1921370zzQ.LIZ;
        Boolean boolLIZ = c1921370zzQ.getValue().LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            if (function1 != null) {
                function1.invoke(null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateGameApkMd5Async() called from ");
            sb.append(from);
            sb.append(", calculateGameApkMd5Enable is false, return");
            GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual("game_anchor", from) && !Intrinsics.areEqual(c1921370zzQ.getValue().LIZJ(), bool)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("calculateGameApkMd5Async() from is ");
            sb2.append(from);
            sb2.append(" ,calculateMd5FromAnchorEnable is false, return");
            GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb2));
            return;
        }
        if (Intrinsics.areEqual("game_toolbar", from) && !Intrinsics.areEqual(c1921370zzQ.getValue().LJI(), bool)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("calculateGameApkMd5Async() from is ");
            sb3.append(from);
            sb3.append(", calculateMd5FromToolbarEnable is false, return");
            GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb3));
            return;
        }
        if (Intrinsics.areEqual("game_downloader_subscribe", from) && !Intrinsics.areEqual(c1921370zzQ.getValue().LJFF(), bool)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("calculateGameApkMd5Async() from is ");
            sb4.append(from);
            sb4.append(", calculateMd5FromToolbarEnable is false, return");
            GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb4));
            return;
        }
        if (Intrinsics.areEqual("game_installed_callback", from) && !Intrinsics.areEqual(c1921370zzQ.getValue().LJ(), bool)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("calculateGameApkMd5Async() from is ");
            sb5.append(from);
            sb5.append(", calculateMd5FromInstalledEnable is false, return");
            GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb5));
            return;
        }
        if (str2 != null && str2.length() != 0) {
            ConcurrentHashMap<String, Long> concurrentHashMap = LIZLLL;
            if (concurrentHashMap.containsKey(str2) && !Intrinsics.areEqual(from, "game_installed_callback") && (l = concurrentHashMap.get(str2)) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                Long lLIZIZ = c1921370zzQ.getValue().LIZIZ();
                if (lLIZIZ == null) {
                    lLIZIZ = 60000L;
                }
                if (jCurrentTimeMillis < lLIZIZ.longValue()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("calculateGameApkMd5Async() called from ");
                    sb6.append(from);
                    sb6.append(", ");
                    sb6.append(str2);
                    sb6.append(" has calculated, duration: ");
                    sb6.append(jCurrentTimeMillis);
                    sb6.append(" ms, configInterval:");
                    sb6.append(lLIZIZ);
                    sb6.append(" skip");
                    GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb6));
                    return;
                }
            }
            if (Intrinsics.areEqual(LIZJ.putIfAbsent(str2, bool), bool)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("calculateGameApkMd5Async() called from ");
                sb7.append(from);
                sb7.append(", ");
                sb7.append(str2);
                sb7.append(" is already calculating, skip.");
                GameCPLogger.LIZIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb7));
                return;
            }
            ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.11TH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        try {
                            Lazy lazy = GameApkMd5Manager.LIZ;
                            final C11TJ c11tjLIZ = GameApkMd5Manager.LIZ(str, str2, from);
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("calculateGameApkMd5Async() called from ");
                            sb8.append(from);
                            sb8.append(" , pkgName:");
                            sb8.append(str2);
                            sb8.append(", result: ");
                            sb8.append(c11tjLIZ);
                            sb8.append(" *****");
                            GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb8));
                            final Function1<Pair<String, Integer>, Unit> function12 = function1;
                            if (function12 != null) {
                                GameApkMd5Manager.LIZIZ.post(new Runnable() { // from class: X.11TI
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C11TJ c11tj = c11tjLIZ;
                                        if (c11tj.LJ && UtilsKt.LIZIZ(c11tj.LIZIZ)) {
                                            Function1<Pair<String, Integer>, Unit> function13 = function12;
                                            String str3 = c11tjLIZ.LIZIZ;
                                            Intrinsics.checkNotNull(str3);
                                            function13.invoke(new Pair<>(str3, Integer.valueOf(c11tjLIZ.LIZLLL)));
                                            return;
                                        }
                                        function12.invoke(null);
                                    }
                                });
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.patch.GameApkMd5Manager$calculateGameApkMd5Async$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("calculateGameApkMd5Async() called from ");
                            sb9.append(from);
                            sb9.append(", ");
                            sb9.append(str2);
                            sb9.append(" throws exception");
                            GameCPLogger.e("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb9), e);
                        }
                    } finally {
                        GameApkMd5Manager.LIZJ.remove(str2);
                    }
                }
            });
            return;
        }
        if (function1 != null) {
            function1.invoke(null);
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("calculateGameApkMd5Async() called from ");
        sb8.append(from);
        sb8.append(", pkgName is empty, return");
        GameCPLogger.LIZ("game_apk_md5_GameApkMd5Manager", StringBuilderCache.release(sb8));
    }
}
