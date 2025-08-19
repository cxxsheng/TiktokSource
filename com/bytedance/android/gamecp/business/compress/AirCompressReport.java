package com.bytedance.android.gamecp.business.compress;

import O.O;
import X.C11RP;
import X.C19545211Sd;
import X.C19547411Sz;
import X.C19551111Uk;
import X.C637502Ty;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressResult;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AirCompressReport {
    public static final AirCompressReport LIZ = new AirCompressReport();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, Double> LIZJ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(30));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(31));

    public static void LJIIIZ(final C11RP c11rp) {
        if (Intrinsics.areEqual(LIZLLL.getValue(), Boolean.TRUE)) {
            ((ExecutorService) LJ.getValue()).submit(new Runnable() { // from class: X.11VP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    C11RP c11rp2 = c11rp;
                    if (c11rp2 != null) {
                        str = c11rp2.LIZJ;
                    } else {
                        str = null;
                    }
                    AirCompressManager airCompressManager = AirCompressManager.LIZ;
                    if (!AirCompressManager.LJJIIJ(null, str)) {
                        GameCPLogger.LIZ("AirCompressReport", "sendFileMd5 not compress file, return");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("file_path", str);
                        jSONObject.putOpt("file_size", Double.valueOf(AirCompressManager.LJIIJJI(str)));
                        if (str == null) {
                            str = "";
                        }
                        jSONObject.putOpt("file_md5", Integer.valueOf(C1791840wcV.LIZ(str)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.AirCompressReport$sendFileMd5$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendFileMd5 exception = ");
                        sb.append(GameCPLogger.getStack(th));
                        GameCPLogger.LIZ("AirCompressReport", StringBuilderCache.release(sb));
                    }
                    AirCompressReport airCompressReport = AirCompressReport.LIZ;
                    AirCompressReport.LJIIIIZZ("ac_download_finish_md5", jSONObject, c11rp);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[PHI: r7
      0x004d: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:19:0x004b, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(org.json.JSONObject r8) {
        /*
            r5 = 0
            if (r8 == 0) goto L3c
            java.lang.String r0 = "download_url"
            java.lang.String r1 = r8.optString(r0)
        L9:
            android.content.Context r0 = X.C826900WPd.LIZLLL()
            com.ss.android.downloadlib.TTDownloader r0 = com.ss.android.downloadlib.TTDownloader.inst(r0)
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r0.getDownloadInfo(r1)
            if (r0 == 0) goto L3a
            java.lang.String r2 = r0.getTargetFilePath()
        L1b:
            boolean r0 = com.bytedance.android.gamecp.common.utils.UtilsKt.LIZIZ(r2)
            java.lang.String r4 = "AirCompressReport"
            if (r0 == 0) goto L3e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AirCompressReport filePath = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L3a:
            r2 = r5
            goto L1b
        L3c:
            r1 = r5
            goto L9
        L3e:
            java.lang.String r2 = ""
            if (r8 == 0) goto L4a
            java.lang.String r0 = "unified_game_id"
            java.lang.String r7 = r8.optString(r0)
            if (r7 != 0) goto L4d
        L4a:
            r7 = r2
            if (r8 == 0) goto L53
        L4d:
            java.lang.String r0 = "name"
            java.lang.String r5 = r8.optString(r0)
        L53:
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getSavePath gameId = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r4, r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L77
            r2 = r0
        L77:
            boolean r0 = com.bytedance.android.gamecp.common.utils.UtilsKt.LIZIZ(r2)
            if (r0 != 0) goto Lc4
            android.content.Context r1 = com.ss.android.downloadlib.addownload.GlobalInfo.getContext()
            r0 = 0
            java.io.File r0 = com.ss.android.socialbase.downloader.utils.DownloadDirUtils.getExternalFilesDir(r1, r0)
            java.lang.String r3 = r0.getAbsolutePath()
            com.bytedance.android.gamecp.business.compress.AirCompressManager r0 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LIZ
            com.bytedance.keva.Keva r2 = com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIIL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key_save_path"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = r2.getString(r0, r3)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getSavePath savePath = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", defaultSavePath = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r4, r0)
        Lc4:
            r6.append(r2)
            r0 = 47
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressReport.LIZ(org.json.JSONObject):java.lang.String");
    }

    public static void LJII(C11RP c11rp, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("fail_msg", str);
            jSONObject.putOpt("fail_status", 1011);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sencom3fier", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendCompressFileError exception = ", th.getMessage()));
        }
        LJIIIIZZ("compress_file_error", jSONObject, c11rp);
    }

    public static void LJIIL(C11RP c11rp, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sengpacist", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendGetPackageInfoStart exception = ", GameCPLogger.getStack(th)));
        }
        LJIIIIZZ("ac_get_package_info_start", jSONObject, c11rp);
    }

    public static void LJIILIIL(int i, C19545211Sd c19545211Sd) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c19545211Sd == null || (str = c19545211Sd.LJIIJ) == null) {
            str = "";
        }
        linkedHashMap.put("unified_game_id", str);
        linkedHashMap.put("status", String.valueOf(i));
        HostProxy.getHostService().getLogService().logV3("ac_install_app", linkedHashMap);
    }

    public static void LJIJ(C11RP c11rp, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("rename_result", Boolean.valueOf(z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senren3fin1", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendRenameFinish exception = ", th.getMessage()));
        }
        LJIIIIZZ("ac_rename_finish", jSONObject, c11rp);
    }

    public static String LIZIZ(AirCompressReport airCompressReport, String str) {
        boolean z;
        FileInputStream fileInputStream;
        String stack;
        airCompressReport.getClass();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "file path is null or empty";
        }
        try {
            fileInputStream = new FileInputStream(new File(str));
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            try {
                byte[] bArr = new byte[100];
                fileInputStream.read(bArr);
                stack = ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS381S0000000_23.get$arr$(6), 30, (Object) null);
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "gfipre1byt1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    stack = GameCPLogger.getStack(th);
                    if (fileInputStream == null) {
                        return stack;
                    }
                    fileInputStream.close();
                    return stack;
                } catch (Throwable th3) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.com11.air", "gfipre1byt1", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
            fileInputStream.close();
            return stack;
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.a.g.bu.com11.air", "gfipre1byt1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            return stack;
        }
    }

    public static void LJIIJJI(C11RP c11rp, int i, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("duration", Long.valueOf(j));
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sengpacifin1", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendGetPackageInfoFinish exception = ", GameCPLogger.getStack(th)));
        }
        LJIIIIZZ("ac_get_package_info_finish", jSONObject, c11rp);
    }

    public static void LJIILJJIL(int i, C11RP c11rp, IAirCompressInterceptCallback iAirCompressInterceptCallback) {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        if (iAirCompressInterceptCallback != null) {
            z = true;
        } else {
            z = false;
        }
        try {
            jSONObject.putOpt("has_callback", Boolean.valueOf(z));
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "seninv1ins2", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendInvokeInstall exception = ", GameCPLogger.getStack(th)));
        }
        LJIIIIZZ("ac_invoke_install", jSONObject, c11rp);
    }

    public static void LJIIZILJ(int i, C11RP c11rp, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("fail_msg", str);
            jSONObject.putOpt("fail_status", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senren3fai", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendRenameFail exception = ", th.getMessage()));
        }
        LJIIIIZZ("ac_rename_failed", jSONObject, c11rp);
    }

    public static void LJIIIIZZ(String str, JSONObject jSONObject, C11RP c11rp) {
        JSONObject jSONObject2;
        String str2;
        String str3;
        JSONObject jSONObject3 = null;
        if (c11rp == null) {
            jSONObject2 = null;
        } else {
            try {
                jSONObject2 = c11rp.LJFF;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendEvent exception = ");
                sb.append(th.getMessage());
                GameCPLogger.LIZ("AirCompressReport", StringBuilderCache.release(sb));
            }
        }
        String strLJ = C19547411Sz.LJ(jSONObject2);
        jSONObject.putOpt("available_space", Long.valueOf(ToolUtils.getReportableSpaceMB(ToolUtils.getExternalAvailableSpaceBytes(0L)) / 20));
        if (strLJ.length() > 0) {
            jSONObject.putOpt("download_speed", ((LinkedHashMap) LIZJ).get(strLJ));
        }
        ModelManager modelManager = ModelManager.getInstance();
        if (c11rp != null) {
            str2 = c11rp.LJI;
        } else {
            str2 = null;
        }
        NativeDownloadModel nativeModelByUrl = modelManager.getNativeModelByUrl(str2);
        if (nativeModelByUrl != null) {
            AdEventHandler.getInstance().sendEvent(str, jSONObject, nativeModelByUrl);
            return;
        }
        if (c11rp != null) {
            str3 = c11rp.LJI;
        } else {
            str3 = null;
        }
        if (C19551111Uk.LIZ(str, str3, jSONObject)) {
            return;
        }
        Map<String, String> mapLIZJ = C637502Ty.LIZJ(jSONObject);
        if (c11rp != null) {
            jSONObject3 = c11rp.LJFF;
        }
        Map<String, String> mapLIZJ2 = C637502Ty.LIZJ(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(mapLIZJ2, "jsonObjectToMap(...)");
        ((HashMap) mapLIZJ).putAll(mapLIZJ2);
        HostProxy.getHostService().getLogService().logV3(str, mapLIZJ);
    }

    public static void LJFF(C11RP c11rp, long j, String value, long j2) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("duration", Long.valueOf(j2));
            jSONObject.putOpt("override_offset", Long.valueOf(j));
            jSONObject.putOpt("override_value", value);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sencha2wrfin1", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendChannelWriteFinish exception = ", th.getMessage()));
        }
        LJIIIIZZ("channel_write_finish", jSONObject, c11rp);
    }

    public final void LJIJJLI(C11RP c11rp, int i, String msg, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("fail_status", Integer.valueOf(i));
            jSONObject.putOpt("fail_msg", msg);
            if (c11rp != null) {
                str = c11rp.LIZJ;
            } else {
                str = null;
            }
            jSONObject.putOpt("file_magic", LIZIZ(this, str));
            jSONObject.putOpt("restore_from", Integer.valueOf(i2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senres7pre1stfai", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendRestorePreStartFailed exception = ");
            sb.append(th.getMessage());
            GameCPLogger.LIZ("AirCompressReport", StringBuilderCache.release(sb));
        }
        LJIIIIZZ("restore_pre_start_failed", jSONObject, c11rp);
    }

    public static void LIZJ(int i, C11RP c11rp, String str, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
            jSONObject.putOpt("is_delete", Boolean.valueOf(z));
            jSONObject.putOpt("file_path", str);
            jSONObject.putOpt("delete_msg", str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senacfidelfin1", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendAcFileDeleteFinish exception = ", GameCPLogger.getStack(th)));
        }
        LJIIIIZZ("ac_file_delete_finish", jSONObject, c11rp);
    }

    public static void LJI(C11RP c11rp, int i, boolean z, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
            jSONObject.putOpt("checksum_result", Boolean.valueOf(z));
            jSONObject.putOpt("restored_checksum", Integer.valueOf(i2));
            jSONObject.putOpt("origin_checksum", Integer.valueOf(i3));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senchsumres", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendCheckSumResult exception = ", GameCPLogger.getStack(th)));
        }
        LJIIIIZZ("ac_checksum_result", jSONObject, c11rp);
    }

    public final void LJJ(C11RP c11rp, String sourceApk, boolean z, int i, long j) {
        Intrinsics.checkNotNullParameter(sourceApk, "sourceApk");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("check_sum", Boolean.valueOf(z));
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
            if (j != 0) {
                jSONObject.putOpt("duration", Long.valueOf(System.currentTimeMillis() - j));
            }
            jSONObject.putOpt("file_magic", LIZIZ(this, sourceApk));
            AirCompressManager airCompressManager = AirCompressManager.LIZ;
            jSONObject.putOpt("file_size", Double.valueOf(AirCompressManager.LJIIJJI(sourceApk)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senres7st", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendRestoreStart exception = ");
            sb.append(th.getMessage());
            GameCPLogger.LIZ("AirCompressReport", StringBuilderCache.release(sb));
        }
        LJIIIIZZ("restore_start", jSONObject, c11rp);
    }

    public static void LJIJJ(C11RP c11rp, boolean z, long j, int i, AirCompressResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("check_sum", Boolean.valueOf(z));
            jSONObject.putOpt("version", "2.0.73");
            jSONObject.putOpt("duration", Long.valueOf(j));
            jSONObject.putOpt("restore_from", Integer.valueOf(i));
            jSONObject.putOpt("write_cost", Integer.valueOf(result.getWriteCost()));
            jSONObject.putOpt("write_count", Integer.valueOf(result.getWriteCount()));
            jSONObject.putOpt("write_semaphore_wait", Integer.valueOf(result.getWriteSemaphoreWait()));
            jSONObject.putOpt("total_cost", Integer.valueOf(result.getTotalCost()));
            jSONObject.putOpt("stream_cost", Integer.valueOf(result.getStreamCost()));
            jSONObject.putOpt("memory_cost", Integer.valueOf(result.getMemoryCost()));
            jSONObject.putOpt("lzma_cost", Integer.valueOf(result.getLzmaCost()));
            jSONObject.putOpt("zstd_cost", Integer.valueOf(result.getZstdCost()));
            jSONObject.putOpt("deflate_cost", Integer.valueOf(result.getDeflateCost()));
            jSONObject.putOpt("half_deflate_cost", Integer.valueOf(result.getHalfDeflateCost()));
            jSONObject.putOpt("check_sum_cost", Integer.valueOf(result.getCheckSumCost()));
            jSONObject.putOpt("remain_list", result.getRemainList());
            jSONObject.putOpt("abnormal_remain_list", "");
            jSONObject.putOpt("is_downloaded", Boolean.valueOf(result.isAcpFileDownloaded()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senres7fin1", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendRestoreFinish exception = ", th.getMessage()));
        }
        LJIIIIZZ("restore_finish", jSONObject, c11rp);
    }

    public static void LJ(C11RP c11rp, long j, String value, String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("override_offset", Long.valueOf(j));
            jSONObject.putOpt("override_value", value);
            if (str == null) {
                str = "";
            }
            jSONObject.putOpt("real_override_value", str);
            jSONObject.putOpt("fail_msg", str2);
            jSONObject.putOpt("fail_status", Integer.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sencha2wrfai", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendChannelWriteFailed exception = ", th.getMessage()));
        }
        LJIIIIZZ("channel_write_failed", jSONObject, c11rp);
    }

    public static void LJIIJ(String str, String packageName, int i, String str2, boolean z, String from, String str3) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(from, "from");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("game_id", str);
        linkedHashMap.put(Constants.PACKAGE_NAME, packageName);
        linkedHashMap.put("version_code", String.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("version_name", str2);
        linkedHashMap.put("has_md5", String.valueOf(z));
        linkedHashMap.put("from", from);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("md5", str3);
        HostProxy.getHostService().getLogService().logV3("patch_get_game_apk_md5", linkedHashMap);
    }

    public static void LJIILL(int i, Integer num, String eventName, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("from", str5);
            jSONObject.putOpt("fail_status", Integer.valueOf(i));
            jSONObject.putOpt("fail_msg", str2);
            if (str == null) {
                str = "";
            }
            jSONObject.putOpt("unified_game_id", str);
            jSONObject.putOpt(Constants.PACKAGE_NAME, str4);
            jSONObject.putOpt("local_apk_md5", str3);
            jSONObject.putOpt("local_version_code", num);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senissupac", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendIsSupportAC exception = ", th.getMessage()));
        }
        LJIIIIZZ(eventName, jSONObject, null);
    }

    public static void LJIL(C11RP c11rp, int i, int i2, double d, String remainList, String thread, long j, String stack) {
        Intrinsics.checkNotNullParameter(remainList, "remainList");
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(stack, "stack");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("current", Integer.valueOf(i));
            jSONObject.putOpt("total", Integer.valueOf(i2));
            jSONObject.putOpt("progress", Double.valueOf(d));
            jSONObject.putOpt("remain_list", remainList);
            jSONObject.putOpt("thread", thread);
            jSONObject.putOpt("thread_id", Long.valueOf(j));
            jSONObject.putOpt("stack", stack);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "sendRestoreProgress", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendRestoreProgress exception = ", th.getMessage()));
        }
        LJIIIIZZ("restore_progress", jSONObject, c11rp);
    }

    public static void LIZLLL(String str, String packageName, String from, String str2, int i, String str3, Long l, long j, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(from, "from");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("game_id", str);
        linkedHashMap.put(Constants.PACKAGE_NAME, packageName);
        linkedHashMap.put("from", from);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("md5", str2);
        linkedHashMap.put("version_code", String.valueOf(i));
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("version_name", str3);
        linkedHashMap.put("file_length", String.valueOf(l));
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.put("is_success", String.valueOf(z));
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("message", str4);
        HostProxy.getHostService().getLogService().logV3("patch_calculate_game_apk_md5", linkedHashMap);
    }

    public static void LJIJI(final C11RP c11rp, final boolean z, final long j, final int i, final String str, final int i2, final String targetApk, final String str2, String str3, Boolean bool, Boolean bool2, int i3) {
        final Boolean bool3 = bool2;
        final Boolean bool4 = bool;
        final String str4 = str3;
        if ((i3 & 256) != 0) {
            str4 = "";
        }
        if ((i3 & 512) != 0) {
            bool4 = Boolean.FALSE;
        }
        if ((i3 & 1024) != 0) {
            bool3 = Boolean.FALSE;
        }
        Intrinsics.checkNotNullParameter(targetApk, "targetApk");
        ((ExecutorService) LJ.getValue()).submit(new Runnable() { // from class: X.11VL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str5;
                String str6;
                String str7;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("check_sum", Boolean.valueOf(z));
                    jSONObject.putOpt("version", "2.0.73");
                    jSONObject.putOpt("fail_msg", str);
                    jSONObject.putOpt("fail_status", Integer.valueOf(i));
                    jSONObject.putOpt("duration", Long.valueOf(j));
                    jSONObject.putOpt("restore_from", Integer.valueOf(i2));
                    C11RP c11rp2 = c11rp;
                    String str8 = null;
                    if (c11rp2 != null) {
                        str5 = c11rp2.LIZJ;
                    } else {
                        str5 = null;
                    }
                    jSONObject.putOpt("source_apk", str5);
                    jSONObject.putOpt("target_apk", targetApk);
                    AirCompressReport airCompressReport = AirCompressReport.LIZ;
                    C11RP c11rp3 = c11rp;
                    if (c11rp3 != null) {
                        str6 = c11rp3.LIZJ;
                    } else {
                        str6 = null;
                    }
                    jSONObject.putOpt("file_magic", AirCompressReport.LIZIZ(airCompressReport, str6));
                    jSONObject.putOpt("file_magic_restored", AirCompressReport.LIZIZ(airCompressReport, targetApk));
                    AirCompressManager airCompressManager = AirCompressManager.LIZ;
                    C11RP c11rp4 = c11rp;
                    if (c11rp4 != null) {
                        str8 = c11rp4.LIZJ;
                    }
                    jSONObject.putOpt("file_size", Double.valueOf(AirCompressManager.LJIIJJI(str8)));
                    jSONObject.putOpt("remain_list", str2);
                    jSONObject.putOpt("abnormal_remain_list", str4);
                    jSONObject.putOpt("has_restore_finish", bool4);
                    jSONObject.putOpt("is_downloaded", bool3);
                    C11RP c11rp5 = c11rp;
                    if (c11rp5 == null || (str7 = c11rp5.LIZJ) == null) {
                        str7 = "";
                    }
                    jSONObject.putOpt("compress_apk_md5", Integer.valueOf(C1791840wcV.LIZ(str7)));
                    jSONObject.putOpt("restored_apk_md5", Integer.valueOf(C1791840wcV.LIZ(targetApk)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.AirCompressReport$sendRestoreFailed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendRestoreFailed exception = ");
                    sb.append(th.getMessage());
                    GameCPLogger.LIZ("AirCompressReport", StringBuilderCache.release(sb));
                }
                AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
                AirCompressReport.LJIIIIZZ("restore_failed", jSONObject, c11rp);
            }
        });
    }
}
