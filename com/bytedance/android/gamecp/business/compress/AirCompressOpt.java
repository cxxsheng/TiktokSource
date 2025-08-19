package com.bytedance.android.gamecp.business.compress;

import X.C11RP;
import X.C11VE;
import X.C11VF;
import X.C11VR;
import X.C19547411Sz;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AirCompressOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(29));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(27));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(26));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(28));
    public static final Map<String, Long> LJ = new LinkedHashMap();
    public static final Map<String, Long> LJFF = new LinkedHashMap();
    public static final Map<AirCompressListener, String> LJI = new LinkedHashMap();
    public static final Map<String, C11VR> LJII = new LinkedHashMap();
    public static final Map<String, Boolean> LJIIIIZZ = new LinkedHashMap();
    public static final Map<String, Boolean> LJIIIZ = new LinkedHashMap();
    public static final Map<String, Float> LJIIJ = new LinkedHashMap();
    public static final Map<String, Boolean> LJIIJJI = new LinkedHashMap();
    public static final Map<String, Boolean> LJIIL = new LinkedHashMap();
    public static final Map<String, Boolean> LJIILIIL = new LinkedHashMap();
    public static ScheduledExecutorService LJIILJJIL;
    public static ScheduledFuture<?> LJIILL;

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".ac");
        return StringBuilderCache.release(sb);
    }

    public static float LIZLLL(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRestoreProgress gameId = ");
        sb.append(gameId);
        GameCPLogger.LIZ("AirCompressOpt", StringBuilderCache.release(sb));
        Float f = (Float) ((LinkedHashMap) LJIIJ).get(gameId);
        if (f != null) {
            return f.floatValue();
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        Keva kevaLJIIL = AirCompressManager.LJIIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("keva_key_restore_progress");
        sb2.append(gameId);
        return kevaLJIIL.getFloat(StringBuilderCache.release(sb2), 0.0f);
    }

    public static void LJI(C11RP c11rp) throws JSONException {
        JSONObject jSONObject;
        long j;
        long jLongValue;
        String str;
        long jLongValue2;
        JSONObject jSONObject2 = null;
        if (c11rp != null) {
            jSONObject = c11rp.LJFF;
        } else {
            jSONObject = null;
        }
        String strLJ = C19547411Sz.LJ(jSONObject);
        if (c11rp != null) {
            jSONObject2 = c11rp.LJFF;
        }
        String gameNameFromExtra = DownloadInsideHelper.getGameNameFromExtra(jSONObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newRestore: 新还原方法 start gameId = ");
        sb.append(strLJ);
        sb.append(", nextBytesMap = ");
        Map<String, Long> map = LJ;
        sb.append(map);
        sb.append(", thread = ");
        sb.append(ThreadMethodProxy.currentThread());
        GameCPLogger.LIZJ("AirCompressOpt", StringBuilderCache.release(sb));
        if (c11rp != null) {
            j = c11rp.LIZLLL;
            jLongValue = c11rp.LIZIZ;
        } else {
            j = 0;
            jLongValue = 0;
        }
        long jLongValue3 = 73400320;
        if (j > 0 && jLongValue > 0) {
            if (c11rp == null || (str = c11rp.LIZJ) == null) {
                str = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(".tp");
            String strRelease = StringBuilderCache.release(sb2);
            float f = (j * 100.0f) / jLongValue;
            if (!LJFF(9, c11rp, strRelease, strLJ, false)) {
                GameCPLogger.LIZJ("AirCompressOpt", "newRestore 新还原方法 非空压包 下载回调不进行还原操作");
                Map<String, Boolean> map2 = LJIIJJI;
                if (Intrinsics.areEqual(((LinkedHashMap) map2).get(strLJ), Boolean.FALSE)) {
                    AirCompressManager airCompressManager = AirCompressManager.LIZ;
                    AirCompressManager.LJJJ("下载中 下载的不是空压包");
                    map2.put(strLJ, Boolean.TRUE);
                    return;
                }
                return;
            }
            Map<String, Boolean> map3 = LJIIJJI;
            if (Intrinsics.areEqual(((LinkedHashMap) map3).get(strLJ), Boolean.FALSE)) {
                AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
                AirCompressManager.LJJJ("下载中 下载的是空压包");
                map3.put(strLJ, Boolean.TRUE);
            }
            Map<String, Long> map4 = LJFF;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map4;
            if (linkedHashMap.get(strLJ) == null) {
                map4.put(strLJ, Long.valueOf(Math.min((5 * jLongValue) / 100, 73400320L)));
            }
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
            if (linkedHashMap2.get(strLJ) == null) {
                Long l = (Long) linkedHashMap.get(strLJ);
                if (l != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 73400320;
                }
                map.put(strLJ, Long.valueOf(jLongValue2 + j));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("newRestore: 新还原方法 nextBytesMap 为空 将当前进度赋值给 nextBytesMap = ");
                sb3.append(map);
                GameCPLogger.LIZJ("AirCompressOpt", StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("newRestore: 新还原方法 progress = ");
            sb4.append(f);
            sb4.append(", currentBytes = ");
            sb4.append(j);
            sb4.append(", nextBytes = ");
            sb4.append(linkedHashMap2.get(strLJ));
            sb4.append(", restoreStep = ");
            sb4.append(linkedHashMap.get(strLJ));
            GameCPLogger.LIZJ("AirCompressOpt", StringBuilderCache.release(sb4));
            Object obj = linkedHashMap2.get(strLJ);
            Intrinsics.checkNotNull(obj);
            if (j <= ((Number) obj).longValue() && f < 100.0f) {
                GameCPLogger.LIZJ("AirCompressOpt", "newRestore: 新还原方法 下载进度不足 5% 不进行还原");
                return;
            }
            Long l2 = (Long) linkedHashMap.get(strLJ);
            if (l2 != null) {
                jLongValue3 = l2.longValue();
            }
            Object obj2 = linkedHashMap2.get(strLJ);
            Intrinsics.checkNotNull(obj2);
            if (((Number) obj2).longValue() + jLongValue3 <= jLongValue) {
                Object obj3 = linkedHashMap2.get(strLJ);
                Intrinsics.checkNotNull(obj3);
                jLongValue = ((Number) obj3).longValue() + jLongValue3;
            }
            map.put(strLJ, Long.valueOf(jLongValue));
            if (!C11VF.LIZ()) {
                GameCPLogger.LIZJ("AirCompressOpt", "newRestore 新还原方法 非实验组 下载回调不进行还原操作");
                return;
            } else {
                LJ(c11rp, null, strRelease, false, ((Boolean) LIZ.getValue()).booleanValue(), false, 9);
                return;
            }
        }
        GameCPLogger.LIZJ("AirCompressOpt", "newRestore: 新还原方法 currentBytes 或者 totalBytes ≤ 0 不进行还原操作");
        Map<String, Boolean> map5 = LJIIJJI;
        Boolean bool = Boolean.FALSE;
        map5.put(strLJ, bool);
        LJIIL.put(strLJ, bool);
        LJIILIIL.put(gameNameFromExtra, bool);
        if (((LinkedHashMap) map).get(strLJ) != null) {
            Long l3 = (Long) ((LinkedHashMap) LJFF).get(strLJ);
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            }
            map.put(strLJ, Long.valueOf(jLongValue3));
        }
        LJIIIIZZ(strLJ, false);
        LJII(strLJ, false);
    }

    public static void LJII(String str, boolean z) {
        LJIIIZ.put(str, Boolean.valueOf(z));
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        Keva kevaLJIIL = AirCompressManager.LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_key_compress_file_report");
        sb.append(str);
        kevaLJIIL.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public static void LJIIIIZZ(String str, boolean z) {
        LJIIIIZZ.put(str, Boolean.valueOf(z));
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        Keva kevaLJIIL = AirCompressManager.LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keva_key_restore_start");
        sb.append(str);
        kevaLJIIL.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public static void LIZIZ(C11RP c11rp, int i) {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteRestoredFile filePath = ");
        if (c11rp != null) {
            str = c11rp.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        GameCPLogger.LIZ("AirCompressOpt", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(C11VE.LIZ.getValue().LJ(), Boolean.FALSE)) {
            GameCPLogger.LIZJ("AirCompressOpt", "deleteRestoredFile 开关关闭 不删除目标文件");
            return;
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        String strLJIILLIIL = AirCompressManager.LJIILLIIL(c11rp);
        AirCompressModel.AirCompressBuilder airCompressBuilderNewBuilder = AirCompressModel.Companion.newBuilder();
        if (c11rp == null || (str2 = c11rp.LIZJ) == null) {
            str2 = "";
        }
        airCompressBuilderNewBuilder.setSourceFilePath(str2);
        airCompressBuilderNewBuilder.setTargetFilePath(strLJIILLIIL);
        airCompressBuilderNewBuilder.setClear(true);
        HostProxy.getHostService().getHostAirCompressService().airCompress(airCompressBuilderNewBuilder.build());
        AirCompressReport airCompressReport = AirCompressReport.LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("target_apk", strLJIILLIIL);
            jSONObject.putOpt("download_status", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sendRestoredFileDelete", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", "sendRestoredFileDelete exception = " + GameCPLogger.getStack(th));
        }
        AirCompressReport.LJIIIIZZ("ac_target_apk_delete_finish", jSONObject, c11rp);
    }

    public static void LIZ(int i, C11RP c11rp, String str) {
        File file = new File(LIZJ(str));
        boolean zExists = file.exists();
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        if (zExists && zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
            AirCompressReport airCompressReport = AirCompressReport.LIZ;
            AirCompressReport.LIZJ(i, c11rp, "", "", true);
            return;
        }
        AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
        String absolutePath = file.getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExist = ");
        sb.append(zExists);
        sb.append(", isDelete = ");
        sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        AirCompressReport.LIZJ(i, c11rp, absolutePath, StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r2.getBoolean(com.bytedance.memoryx.StringBuilderCache.release(r1), false) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(int r6, X.C11RP r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            com.bytedance.android.gamecp.business.compress.AirCompressManager r0 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LIZ
            boolean r0 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LJJIIJ(r7, r8)
            r4 = 1
            if (r0 == 0) goto La
            return r4
        La:
            r3 = 0
            if (r10 != 0) goto L38
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = com.bytedance.android.gamecp.business.compress.AirCompressOpt.LJIIIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r9)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L37
            com.bytedance.keva.Keva r2 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIIL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "keva_key_compress_file_report"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r3)
            if (r0 == 0) goto L38
        L37:
            return r3
        L38:
            boolean r0 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LJJIIZI(r9)
            if (r0 == 0) goto L4b
            com.bytedance.android.gamecp.business.compress.AirCompressReport r2 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ
            r1 = 1006(0x3ee, float:1.41E-42)
            java.lang.String r0 = "retry download uncompressed apk"
            r2.LJIJJLI(r7, r1, r0, r6)
        L47:
            LJII(r9, r4)
            return r3
        L4b:
            boolean r0 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LJJIJ(r7)
            if (r0 == 0) goto L5b
            com.bytedance.android.gamecp.business.compress.AirCompressReport r2 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ
            r1 = 1012(0x3f4, float:1.418E-42)
            java.lang.String r0 = "isShield page is null"
            r2.LJIJJLI(r7, r1, r0, r6)
            goto L47
        L5b:
            if (r7 == 0) goto L75
            java.lang.String r5 = r7.LJI
            if (r5 == 0) goto L75
            r2 = 0
            java.lang.String r1 = "offset_0.apk"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r1, r3, r0, r2)
            if (r0 != r4) goto L75
            com.bytedance.android.gamecp.business.compress.AirCompressReport r2 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ
            r1 = 1016(0x3f8, float:1.424E-42)
            java.lang.String r0 = "ac finish"
            r2.LJIJJLI(r7, r1, r0, r6)
            goto L47
        L75:
            com.bytedance.android.gamecp.business.compress.AirCompressReport r2 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ
            r1 = 1005(0x3ed, float:1.408E-42)
            java.lang.String r0 = "uncompressed apk"
            r2.LJIJJLI(r7, r1, r0, r6)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressOpt.LJFF(int, X.11RP, java.lang.String, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final X.C11RP r31, final com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback r32, final java.lang.String r33, boolean r34, final boolean r35, boolean r36, final int r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressOpt.LJ(X.11RP, com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback, java.lang.String, boolean, boolean, boolean, int):void");
    }
}
