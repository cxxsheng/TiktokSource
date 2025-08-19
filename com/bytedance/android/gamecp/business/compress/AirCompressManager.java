package com.bytedance.android.gamecp.business.compress;

import O.O;
import X.C11MF;
import X.C11N9;
import X.C11RP;
import X.C11TB;
import X.C11UI;
import X.C11VC;
import X.C11VE;
import X.C11VT;
import X.C11XA;
import X.C1791840wcV;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C19547411Sz;
import X.C19781112Kw;
import X.C459490HtI;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.business.download.GamePromoteDownloaderOld;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.aircompress.IACPluginListener;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressLogger;
import com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS22S1001000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AirCompressManager {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static volatile C11VT LIZLLL;
    public static ScheduledExecutorService LJ;
    public static ScheduledFuture<?> LJFF;
    public static int LJI;
    public static int LJII;
    public static long LJIIIIZZ;
    public static final AirCompressManager LIZ = new AirCompressManager();
    public static final CopyOnWriteArraySet<C11VT> LJIIIZ = new CopyOnWriteArraySet<>();
    public static final PriorityBlockingQueue<C11VT> LJIIJ = new PriorityBlockingQueue<>();
    public static final Map<String, Integer> LJIIJJI = new LinkedHashMap();
    public static final Map<String, Integer> LJIIL = new LinkedHashMap();
    public static final Map<String, List<IAirCompressListener>> LJIILIIL = new LinkedHashMap();
    public static final Map<String, Map<Integer, IAirCompressListener>> LJIILJJIL = new ConcurrentHashMap();
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS326S0000000_28.get$arr$(4));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(23));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(25));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(24));
    public static final Map<String, String> LJIJI = new LinkedHashMap();
    public static final Map<String, Integer> LJIJJ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, Boolean> LJIJJLI = new ConcurrentHashMap<>();
    public static final Map<String, C19545211Sd> LJIL = new ConcurrentHashMap();

    public static boolean LJIIIIZZ() {
        return ((Boolean) LJIILLIIL.getValue()).booleanValue();
    }

    public static Keva LJIIL() {
        return (Keva) LJIILL.getValue();
    }

    public final void LIZLLL() {
        LIZLLL = null;
        GameCPLogger.LIZ("AirCompressManager", "取消还原超时监听");
        ScheduledFuture<?> scheduledFuture = LJFF;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        C11VT c11vtPoll = LJIIJ.poll();
        if (c11vtPoll != null) {
            GameCPLogger.LIZJ("AirCompressManager", "队列中任务不为空 执行下一个任务");
            LJIIIZ.remove(c11vtPoll);
            LJ(c11vtPoll);
            return;
        }
        GameCPLogger.LIZJ("AirCompressManager", "队列中没有任务了");
    }

    public static void LJJJ(String toastText) {
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        GameCPLogger.LIZ("AirCompressManager", "showToast is not debug env");
    }

    public static boolean LJJIIZ(String str) {
        if (str == null) {
            return false;
        }
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_air_compress_failed");
        sb.append(str);
        return kevaLJIIL.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static boolean LJJIIZI(String str) {
        if (str == null) {
            return false;
        }
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_air_compress_failed_retry");
        sb.append(str);
        return kevaLJIIL.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static void LJII(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("还原完成, downloadBtnTextUpdateForPatch gameId:");
        sb.append(gameId);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS22S1001000_28(gameId, 0, 1));
    }

    public static String LJIILL(C11RP c11rp) {
        JSONObject jSONObject;
        String strOptString;
        JSONObject jSONObject2;
        String strOptString2 = null;
        if (c11rp != null && (jSONObject2 = c11rp.LJFF) != null) {
            strOptString2 = jSONObject2.optString("pkg_name");
        }
        if (!(!TextUtils.isEmpty(strOptString2)) || strOptString2 == null) {
            if (c11rp == null || (jSONObject = c11rp.LJFF) == null || (strOptString = jSONObject.optString(Constants.PACKAGE_NAME)) == null) {
                return "";
            }
            return strOptString;
        }
        return strOptString2;
    }

    public static boolean LJJIIJZLJL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCancelSource gameId = ");
        sb.append(str);
        sb.append(", cancelSourceMap = ");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LJIJJLI;
        sb.append(concurrentHashMap);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(concurrentHashMap.get(str), Boolean.TRUE);
    }

    public static void LJJIJL(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAllKeva gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Runnable() { // from class: X.11V5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AirCompressManager airCompressManager = AirCompressManager.LIZ;
                Keva kevaLJIIL = AirCompressManager.LJIIL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_air_compress_failed");
                sb2.append(str);
                kevaLJIIL.erase(StringBuilderCache.release(sb2));
            }
        });
    }

    public static void LJJIZ(String str) {
        if (str != null && str.length() != 0) {
            Keva kevaLJIIL = LJIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_air_compress_failed_retry");
            sb.append(str);
            kevaLJIIL.storeBoolean(StringBuilderCache.release(sb), true);
        }
    }

    public static void LJJJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterAirCompressListener: gameId = ");
        sb.append(str);
        sb.append(", listener:");
        sb.append((Object) null);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        TypeIntrinsics.asMutableMap(LJIILIIL).remove(str);
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_air_compress_failed_retry");
        sb2.append(str);
        kevaLJIIL.erase(StringBuilderCache.release(sb2));
    }

    public static String LJIIIZ(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File(str));
            try {
                byte[] bArr = new byte[4];
                fileInputStream.read(bArr);
                String str2 = new String(bArr, Charsets.UTF_8);
                try {
                    fileInputStream.close();
                    return str2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "gfimag", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return str2;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "gfimag", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getFileMagic exception = ");
                    sb.append(GameCPLogger.getStack(th));
                    GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
                    throw th;
                } catch (Throwable th3) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.com11.air1", "gfimag", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
        }
    }

    public static String LJIIJ(Intent intent) {
        String str = "";
        if (intent != null) {
            try {
                Uri data = intent.getData();
                if (data != null) {
                    String absolutePath = C459490HtI.LIZ(GlobalInfo.getContext(), AppDownloader.getInstance().getFileProviderAuthority()).LIZ(data).getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    str = absolutePath;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "gfipatfint2", "java/lang/Throwable", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("AirCompressManager", O.C("getFilePathFromIntent exception = ", th.getMessage()));
                return str;
            }
        }
        GameCPLogger.LIZ("AirCompressManager", O.C("getFilePathFromIntent filePath = ", str));
        return str;
    }

    public static double LJIIJJI(String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFileSize filePath = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        double dLIZIZ = 0.0d;
        if (z) {
            return 0.0d;
        }
        if (new File(str).exists()) {
            dLIZIZ = C19781112Kw.LIZIZ(r1.length() / 1048576.0d, 2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFileSize filePath = ");
        sb2.append(str);
        sb2.append(", size = ");
        sb2.append(dLIZIZ);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
        return dLIZIZ;
    }

    public static String LJIILIIL(String str) {
        Map<String, String> map = LJIJI;
        String str2 = (String) ((LinkedHashMap) map).get(str);
        if (UtilsKt.LIZIZ(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalApkMd5 cache localApkMd5 = ");
            sb.append(str2);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_local_apk_md5");
        sb2.append(str);
        String string = kevaLJIIL.getString(StringBuilderCache.release(sb2), "");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getLocalApkMd5 keva localApkMd5 = ");
        sb3.append(string);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
        if (UtilsKt.LIZIZ(string) && UtilsKt.LIZIZ(str)) {
            Intrinsics.checkNotNull(str);
            map.put(str, string);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static int LJIILJJIL(String str) {
        Map<String, Integer> map = LJIJJ;
        Integer num = (Integer) ((LinkedHashMap) map).get(str);
        if (num != null && num.intValue() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalApkMd5 cache localVersionCode = ");
            sb.append(num);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
            return num.intValue();
        }
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_local_version_code");
        sb2.append(str);
        Integer numValueOf = Integer.valueOf(kevaLJIIL.getInt(StringBuilderCache.release(sb2), 0));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getLocalApkMd5 keva localVersionCode = ");
        sb3.append(numValueOf);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
        if (numValueOf.intValue() != 0 && UtilsKt.LIZIZ(str)) {
            Intrinsics.checkNotNull(str);
            map.put(str, numValueOf);
        }
        return numValueOf.intValue();
    }

    public static boolean LJJIJ(C11RP c11rp) {
        String strOptString = null;
        if (c11rp == null) {
            GameCPLogger.LIZ("AirCompressManager", "isShield downloadShortInfo 为空 为屏蔽场景 直接调起安装");
            AirCompressReport.LIZ.LJIJJLI(null, 1003, "isShield downloadShortInfo is null", 0);
            return true;
        }
        JSONObject jSONObject = c11rp.LJFF;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("page");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShield page : ");
        sb.append(strOptString);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (strOptString != null && strOptString.length() != 0) {
            return false;
        }
        GameCPLogger.LIZ("AirCompressManager", "isShield page 为空为屏蔽场景");
        return true;
    }

    public static boolean LJJIJIIJI(Double d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSpaceEnough: pkgSize = ");
        sb.append(d);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (d != null && d.doubleValue() > 0.0d) {
            long reportableSpaceMB = ToolUtils.getReportableSpaceMB(ToolUtils.getExternalAvailableSpaceBytes(0L));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSpaceEnough: pkgSize = ");
            sb2.append(d);
            sb2.append(", availableSpace = ");
            sb2.append(reportableSpaceMB);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
            if (reportableSpaceMB <= d.doubleValue() * 3.5d) {
                return false;
            }
            return true;
        }
        GameCPLogger.LIZ("AirCompressManager", "包大小不合法 不支持空压");
        return false;
    }

    public final synchronized void LJ(final C11VT c11vt) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRestore taskSet = ");
        CopyOnWriteArraySet<C11VT> copyOnWriteArraySet = LJIIIZ;
        sb.append(copyOnWriteArraySet);
        sb.append(", taskQueue = ");
        PriorityBlockingQueue<C11VT> priorityBlockingQueue = LJIIJ;
        sb.append(priorityBlockingQueue);
        GameCPLogger.LIZJ("AirCompressManager", StringBuilderCache.release(sb));
        if (!copyOnWriteArraySet.contains(c11vt) && !Intrinsics.areEqual(LIZLLL, c11vt)) {
            if (LIZLLL != null) {
                priorityBlockingQueue.add(c11vt);
                copyOnWriteArraySet.add(c11vt);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("正在还原 添加到队列 taskQueue = ");
                sb2.append(priorityBlockingQueue);
                sb2.append(", taskSet = ");
                sb2.append(copyOnWriteArraySet);
                GameCPLogger.LIZJ("AirCompressManager", StringBuilderCache.release(sb2));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Runnable() { // from class: X.11VI
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:125:0x032e  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x0331  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 914
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11VI.run():void");
                    }
                });
            }
            return;
        }
        GameCPLogger.LIZJ("AirCompressManager", "队列中有相同 task 无需添加");
    }

    public static Intent LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildViewIntent 构建安装 intent fileName = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        try {
            String fileProviderAuthority = AppDownloader.getInstance().getFileProviderAuthority();
            if (str != null) {
                Context context = GlobalInfo.getContext();
                Uri uriLIZIZ = C459490HtI.LIZ(context, fileProviderAuthority).LIZIZ(new File(str));
                if (uriLIZIZ != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.addFlags(1);
                    }
                    intent.addFlags(268435456);
                    intent.setDataAndType(uriLIZIZ, "application/vnd.android.package-archive");
                    String sysPackageInstaller = RomUtils.getSysPackageInstaller(GlobalInfo.getContext());
                    if (UtilsKt.LIZIZ(sysPackageInstaller)) {
                        intent.setPackage(sysPackageInstaller);
                    }
                    intent.putExtra("ac_rename_failed", true);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buildViewIntent 构建安装 intent = ");
                    sb2.append(intent);
                    GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
                    return intent;
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "buvint2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buildViewIntent exception : ");
            sb3.append(GameCPLogger.getStack(th));
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
            return null;
        }
    }

    public static String LJIILLIIL(C11RP c11rp) {
        String str;
        if (c11rp == null || (str = c11rp.LIZJ) == null) {
            str = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            GameCPLogger.LIZIZ("AirCompressManager", "原始路径为空, 目标路径返回空");
            return "";
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(listSplit$default.size() - 1), new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default2.isEmpty()) {
            GameCPLogger.LIZIZ("AirCompressManager", "文件名为空, 目标路径返回空");
            return "";
        }
        String str2 = (String) listSplit$default2.get(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StringsKt__StringsKt.substringBeforeLast$default(str, "/", (String) null, 2, (Object) null));
        sb.append('/');
        sb.append(str2);
        sb.append("1.apk");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getTargetApkPath targetApk = ");
        sb2.append(strRelease);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static void LJI(int i, String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("还原完成, downloadBtnTextUpdate gameId:");
        sb.append(gameId);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS22S1001000_28(gameId, i, 0));
    }

    public static void LJJIL(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFromCancel gameId = ");
        sb.append(str);
        sb.append(", fromCancel = ");
        sb.append(z);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            LJIJJLI.put(str, Boolean.valueOf(z));
        }
    }

    public static boolean LJJIIJ(C11RP c11rp, String str) {
        Double dValueOf;
        JSONObject jSONObject;
        try {
            String strLJIIIZ = LJIIIZ(str);
            GameCPLogger.LIZ("AirCompressManager", "isCompressFile fileMagic = " + strLJIIIZ + ", fileSize = " + LJIIJJI(str));
            boolean zAreEqual = Intrinsics.areEqual(strLJIIIZ, "^..^");
            if (!zAreEqual) {
                AirCompressReport airCompressReport = AirCompressReport.LIZ;
                AirCompressReport.LJII(c11rp, strLJIIIZ);
                return zAreEqual;
            }
            return zAreEqual;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "iscom3fi", "java/lang/Throwable", ProfileManager.VERSION);
            AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
            AirCompressReport.LJII(c11rp, GameCPLogger.getStack(th));
            if (!(th instanceof FileNotFoundException)) {
                if (c11rp != null && (jSONObject = c11rp.LJFF) != null) {
                    dValueOf = Double.valueOf(jSONObject.optDouble("gamecp_package_size", 0.0d));
                } else {
                    dValueOf = null;
                }
                return Intrinsics.areEqual(dValueOf, LJIIJJI(str));
            }
            return false;
        }
    }

    public static void LJJIJIIJIL(String str, IAirCompressListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAirCompressListener gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            Map<String, List<IAirCompressListener>> map = LJIILIIL;
            List<IAirCompressListener> arrayList = (List) ((LinkedHashMap) map).get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setAirCompressListener gameId = ");
            sb2.append(str);
            sb2.append(", airCompressListenerList size = ");
            sb2.append(arrayList.size());
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
            arrayList.add(listener);
            map.put(str, arrayList);
            return;
        }
        AirCompressReport.LIZ.LJIJJLI(null, 1022, "gameId is null not register", 0);
    }

    public static void LIZIZ(C11RP c11rp, C19545211Sd c19545211Sd) throws JSONException {
        String str;
        AdDownloadModel model;
        JSONObject extra;
        C11UI c11ui;
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("还原失败 开始取消下载任务2 url short = ");
        String str2 = null;
        if (c11rp != null) {
            str = c11rp.LJI;
        } else {
            str = null;
        }
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        LJJIL(c19545211Sd.LJIIJ, true);
        C19540711Qk c19540711Qk = C19540711Qk.LIZ;
        if (c11rp != null) {
            str2 = c11rp.LJI;
        }
        if (C19540711Qk.LJII(c19545211Sd)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("取消下载添加标识 downloadUrl = ");
            sb2.append(str2);
            GameCPLogger.LIZ("DownloaderDiffSaasCompat", StringBuilderCache.release(sb2));
            C11XA c11xaLJIIJ = C11MF.LIZ.LJIIJ(str2);
            if (c11xaLJIIJ != null && (c11ui = c11xaLJIIJ.LIZ) != null && (jSONObject = c11ui.LJIIIZ) != null) {
                jSONObject.putOpt("cancel_from_restore_fail", Boolean.TRUE);
            }
        } else {
            GamePromoteDownloaderOld gamePromoteDownloaderOld = GamePromoteDownloaderOld.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("取消下载添加标识 downloadUrl = ");
            sb3.append(str2);
            GameCPLogger.LIZ("GamePromoteDownloaderOld", StringBuilderCache.release(sb3));
            NativeDownloadModel nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(str2);
            if (nativeModelByUrl != null && (model = nativeModelByUrl.getModel()) != null && (extra = model.getExtra()) != null) {
                extra.putOpt("cancel_from_restore_fail", Boolean.TRUE);
            }
        }
        String str3 = c19545211Sd.LJIIJ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("saveDownloadInfo gameId = ");
        sb4.append(str3);
        sb4.append(", downloadInfo = ");
        sb4.append(c19545211Sd);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb4));
        if (str3 != null && str3.length() != 0) {
            ((ConcurrentHashMap) LJIL).put(str3, c19545211Sd);
        }
        c19540711Qk.LIZIZ(GlobalInfo.getContext(), c19545211Sd);
        File file = new File(LJIILLIIL(c11rp));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static C11RP LJFF(C19545211Sd c19545211Sd, String str) {
        try {
            C11RP c11rp = new C11RP(0);
            c11rp.LIZJ = str;
            String str2 = c19545211Sd.LJJJLL;
            if (str2 == null) {
                str2 = "";
            }
            c11rp.LJI = str2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("unified_game_id", c19545211Sd.LJIIJ);
            jSONObject.putOpt("game_name", c19545211Sd.LJJJJZI);
            jSONObject.putOpt("gamecp_download_url", c19545211Sd.LJJJLZIJ);
            jSONObject.putOpt("gamecp_task_group", c19545211Sd.LJJLIIIJLLLLLLLZ);
            jSONObject.putOpt(Constants.PACKAGE_NAME, c19545211Sd.LJJLIIIJJIZ);
            jSONObject.putOpt("is_patch_update", Boolean.valueOf(UtilsKt.LIZIZ(c19545211Sd.LJJLI)));
            jSONObject.putOpt("local_apk_md5", c19545211Sd.LJJLIIIIJ);
            jSONObject.putOpt("gamecp_version_code", Integer.valueOf(c19545211Sd.LJJLIIIJILLIZJL));
            c11rp.LJFF = jSONObject;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download2ShortInfo fileName = ");
            sb.append(c11rp.LIZJ);
            sb.append(", package_name = ");
            sb.append(c19545211Sd.LJJLIIIJJIZ);
            sb.append(", downloadUrl = ");
            sb.append(c11rp.LJI);
            sb.append(", patchUrl = ");
            sb.append(c19545211Sd.LJJLI);
            sb.append(", extra = ");
            sb.append(c11rp.LJFF);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
            return c11rp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "dow11sho2i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static void LJIJJ(C19545211Sd c19545211Sd, Pair pair) {
        String str;
        int iIntValue;
        String str2;
        String str3;
        String str4 = "";
        if (c19545211Sd != null) {
            if (pair == null || (str3 = (String) pair.getFirst()) == null) {
                str3 = "";
            }
            c19545211Sd.LJJLIIIIJ = str3;
        }
        if (pair != null && (str2 = (String) pair.getFirst()) != null) {
            str4 = str2;
        }
        String str5 = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJIIJ;
        } else {
            str = null;
        }
        if (UtilsKt.LIZIZ(str4) && UtilsKt.LIZIZ(str)) {
            Map<String, String> map = LJIJI;
            Intrinsics.checkNotNull(str);
            map.put(str, str4);
            Keva kevaLJIIL = LJIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_local_apk_md5");
            sb.append(str);
            kevaLJIIL.storeString(StringBuilderCache.release(sb), str4);
        }
        if (pair != null) {
            iIntValue = ((Number) pair.getSecond()).intValue();
        } else {
            iIntValue = 0;
        }
        if (c19545211Sd != null) {
            str5 = c19545211Sd.LJIIJ;
        }
        if (UtilsKt.LIZIZ(str5)) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            Map<String, Integer> map2 = LJIJJ;
            Intrinsics.checkNotNull(str5);
            map2.put(str5, numValueOf);
            Keva kevaLJIIL2 = LJIIL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_local_version_code");
            sb2.append(str5);
            kevaLJIIL2.storeInt(StringBuilderCache.release(sb2), iIntValue);
        }
    }

    public static void LJJIFFI(C11RP c11rp, String str) {
        Object objCreateFailure;
        int iOptInt;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (ToolUtils.isInstalledApp(GlobalInfo.getContext(), LJIILL(c11rp))) {
            int iIntValue = 0;
            if (c11rp != null && (jSONObject2 = c11rp.LJFF) != null) {
                iOptInt = jSONObject2.optInt("gamecp_version_code", 0);
            } else {
                iOptInt = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVersionCode versionCode = ");
            sb.append(iOptInt);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
            Lazy lazy = GameApkMd5Manager.LIZ;
            if (c11rp != null) {
                jSONObject = c11rp.LJFF;
            } else {
                jSONObject = null;
            }
            Pair pairLJ = GameApkMd5Manager.LJ(C19547411Sz.LJ(jSONObject), LJIILL(c11rp), "AirCompressManager.invokeInstall");
            if (pairLJ != null) {
                iIntValue = ((Number) pairLJ.getSecond()).intValue();
            }
            if (iOptInt <= iIntValue) {
                GameCPLogger.LIZ("AirCompressManager", "安装兜底 已安装 无需调起安装");
                return;
            }
        }
        GameCPLogger.LIZ("AirCompressManager", "安装兜底 没有安装 调起安装");
        try {
            Context context = GlobalInfo.getContext();
            Context context2 = GlobalInfo.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intent intentLIZ = LIZ(str);
            C11TB.LIZ(context2, c11rp, intentLIZ);
            objCreateFailure = Integer.valueOf(AppDownloadUtils.startPackageInstaller(context, intentLIZ));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "invokeInstall", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    public static boolean LJJII(C11RP c11rp, int i) {
        boolean zIsReady = HostProxy.getHostService().getHostAirCompressService().isReady();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("插件是否就绪 = ");
        sb.append(zIsReady);
        sb.append(", 插件是否初始化成功 = ");
        sb.append(LIZIZ);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (!LIZIZ || !zIsReady) {
            AirCompressReport airCompressReport = AirCompressReport.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin_is_ready_");
            sb2.append(zIsReady);
            sb2.append("|plugin_is_init_");
            sb2.append(LIZIZ);
            String strRelease = StringBuilderCache.release(sb2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("fail_msg", strRelease);
                jSONObject.putOpt("fail_status", 1015);
                jSONObject.putOpt("restore_from", Integer.valueOf(i));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senacplusta", "java/lang/Throwable", ProfileManager.VERSION);
                GameCPLogger.LIZ("AirCompressReport", "sendACPluginStatus exception = " + th.getMessage());
            }
            AirCompressReport.LJIIIIZZ("ac_plugin_status", jSONObject, c11rp);
            if (!zIsReady) {
                return false;
            }
        }
        if (LIZIZ) {
            return true;
        }
        return false;
    }

    public static boolean LJJIII(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAirCompressGame: gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        C11VE c11ve = C11VE.LIZ;
        boolean z = true;
        if (Intrinsics.areEqual(c11ve.getValue().LJIIL(), Boolean.FALSE)) {
            GameCPLogger.LIZ("AirCompressManager", "isAirCompressGame: 黑白名单游戏列表开关为 false, 无需判断游戏列表");
            return true;
        }
        boolean zContains = false;
        if (str != null && str.length() != 0) {
            if (UtilsKt.LIZIZ(str2)) {
                boolean zLJJIIJ = LJJIIJ(null, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isAirCompressGame: filePath ");
                sb2.append(str2);
                sb2.append(" isCompressFile:");
                sb2.append(zLJJIIJ);
                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
                return zLJJIIJ;
            }
            if (c11ve.getValue().LJIILLIIL()) {
                List<String> listLJIILL = c11ve.getValue().LJIILL();
                if (listLJIILL != null) {
                    Iterator<T> it = listLJIILL.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next(), str)) {
                            break;
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("命中游戏白名单:gameId:");
                sb3.append(str);
                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
                return z;
            }
            List<String> listLJIILJJIL = c11ve.getValue().LJIILJJIL();
            if (listLJIILJJIL != null) {
                zContains = listLJIILJJIL.contains(str);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("是否命中空压游戏黑名单:");
            sb4.append(zContains);
            sb4.append(", gameId:");
            sb4.append(str);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb4));
            return !zContains;
        }
        GameCPLogger.LIZ("AirCompressManager", "isAirCompressGame: gameId 为空 不是空压游戏");
        return false;
    }

    public static void LJJJJ(String str, int i) {
        Integer numValueOf;
        Map map = (Map) ((ConcurrentHashMap) LJIILJJIL).get(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterPatchCompressListener: gameId = ");
        sb.append(str);
        sb.append(", listener:");
        sb.append((Object) null);
        sb.append(" taskKeyMap size:");
        if (map != null) {
            numValueOf = Integer.valueOf(map.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (map == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unregisterPatchCompressListener: taskKeyMap为null gameId = ");
            sb2.append(str);
            sb2.append(", taskKey:");
            sb2.append(i);
            sb2.append(" listener:");
            sb2.append((Object) null);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
            return;
        }
        map.remove(Integer.valueOf(i));
        if (!map.isEmpty()) {
            return;
        }
        Keva kevaLJIIL = LJIIL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_air_compress_failed_retry");
        sb3.append(str);
        kevaLJIIL.erase(StringBuilderCache.release(sb3));
    }

    public final boolean LJJI(final Intent intent, C19545211Sd downloadInfo) {
        String str;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        GameCPLogger.LIZ("AirCompressManager", "空压兜底逻辑");
        try {
            String strLJIIJ = LJIIJ(intent);
            JSONObject jSONObject = null;
            if (LJJIIJ(null, strLJIIJ)) {
                GameCPLogger.LIZ("AirCompressManager", "空压兜底逻辑 是空压包");
                C11RP c11rpLJFF = LJFF(downloadInfo, strLJIIJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("空压兜底逻辑 ");
                if (c11rpLJFF == null) {
                    str = null;
                } else {
                    str = c11rpLJFF.LJI;
                }
                sb.append(str);
                sb.append(", origin = ");
                sb.append(downloadInfo.LJJJLZIJ);
                sb.append(", extra = ");
                if (c11rpLJFF != null) {
                    jSONObject = c11rpLJFF.LJFF;
                }
                sb.append(jSONObject);
                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
                AirCompressReport airCompressReport = AirCompressReport.LIZ;
                AirCompressReport.LJIILIIL(3, downloadInfo);
                LJIIZILJ(6, c11rpLJFF, new IAirCompressInterceptCallback() { // from class: X.11RX
                    @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback
                    public final void onNext() {
                        GameCPLogger.LIZ("AirCompressManager", "空压兜底逻辑 还原完成调起安装");
                        AppDownloadUtils.startPackageInstaller(GlobalInfo.getContext(), intent);
                    }
                });
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "ins2app", "java/lang/Throwable", ProfileManager.VERSION);
            AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
            AirCompressReport.LJIILIIL(4, downloadInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("空压兜底逻辑异常 = ");
            sb2.append(th.getMessage());
            GameCPLogger.LIZIZ("AirCompressManager", StringBuilderCache.release(sb2));
        }
        GameCPLogger.LIZ("AirCompressManager", "空压兜底逻辑 非空压包 无需处理");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[PHI: r11
      0x004d: PHI (r11v1 X.11Sd) = (r11v0 X.11Sd), (r11v7 X.11Sd) binds: [B:6:0x001c, B:12:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(X.C19545211Sd r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIL(X.11Sd, java.lang.String):void");
    }

    public static void LJJ(final int i, final C11RP c11rp, final IAirCompressInterceptCallback iAirCompressInterceptCallback) {
        GameCPLogger.LIZJ("AirCompressManager", "initAirCompressPlugin 开始初始化空压插件");
        if (!LIZIZ && !LIZJ) {
            LIZJ = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            AirCompressReport airCompressReport = AirCompressReport.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("start_time", String.valueOf(jCurrentTimeMillis));
            linkedHashMap.put("from", String.valueOf(i));
            HostProxy.getHostService().getLogService().logV3("plugin_init_start", linkedHashMap);
            HostProxy.getHostService().getHostAirCompressService().initPlugin(new IACPluginListener() { // from class: X.11V4
                @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IACPluginListener
                public final void onSuccess() throws JSONException {
                    GameCPLogger.LIZJ("AirCompressManager", "空压插件初始化成功");
                    AirCompressManager.LIZIZ = true;
                    AirCompressManager.LIZJ = false;
                    AirCompressManager.LJI = 0;
                    HostProxy.getHostService().getHostAirCompressService().setAirCompressLogger(new IAirCompressLogger() { // from class: X.11V7
                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressLogger
                        public final void log(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            GameCPLogger.LIZJ(tag, msg);
                        }
                    });
                    IHostAirCompressService hostAirCompressService = HostProxy.getHostService().getHostAirCompressService();
                    C11VE c11ve = C11VE.LIZ;
                    String strLJIIJJI = c11ve.getValue().LJIIJJI();
                    if (strLJIIJJI == null) {
                        strLJIIJJI = ".tp";
                    }
                    String strLJIIJ = c11ve.getValue().LJIIJ();
                    if (strLJIIJ == null) {
                        strLJIIJ = "";
                    }
                    hostAirCompressService.setTmpSuffixConfig(strLJIIJJI, strLJIIJ);
                    AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    int i2 = i;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("duration", String.valueOf(jCurrentTimeMillis2));
                    linkedHashMap2.put("from", String.valueOf(i2));
                    HostProxy.getHostService().getLogService().logV3("plugin_init_finish", linkedHashMap2);
                    AirCompressManager.LJJJI(iAirCompressInterceptCallback, 3, null, null, 28);
                }

                @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IACPluginListener
                public final void onFailed(int i2, String str) throws JSONException {
                    String str2 = str;
                    GameCPLogger.LIZJ("AirCompressManager", "空压插件初始化失败");
                    AirCompressManager.LIZJ = false;
                    AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    int i3 = i;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("duration", String.valueOf(jCurrentTimeMillis2));
                    linkedHashMap2.put("fail_status", String.valueOf(i2));
                    if (str2 == null) {
                        str2 = "插件初始化失败";
                    }
                    linkedHashMap2.put("fail_msg", str2);
                    linkedHashMap2.put("from", String.valueOf(i3));
                    HostProxy.getHostService().getLogService().logV3("plugin_init_failed", linkedHashMap2);
                    int i4 = AirCompressManager.LJII;
                    AirCompressManager airCompressManager = AirCompressManager.LIZ;
                    if (i4 < ((Number) AirCompressManager.LJIIZILJ.getValue()).intValue()) {
                        AirCompressManager.LJII++;
                        AirCompressManager.LJJ(3, c11rp, iAirCompressInterceptCallback);
                        return;
                    }
                    AirCompressManager.LJII = 0;
                    AirCompressManager.LIZIZ = false;
                    if (AirCompressManager.LJI != 2) {
                        return;
                    }
                    AirCompressManager.LJI = 0;
                    C11RP c11rp2 = c11rp;
                    AirCompressManager.LJIJJLI(c11rp2, AirCompressManager.LJIILLIIL(c11rp2), 1014, "init plugin retry failed", SystemClock.elapsedRealtime(), iAirCompressInterceptCallback, AirCompressManager.LJI, null, null, null, 1920);
                    airCompressManager.LIZLLL();
                }
            });
            return;
        }
        GameCPLogger.LIZJ("AirCompressManager", "插件已初始化成功 无需再次初始化");
    }

    public static void LJJIJIL(String str, int i, IAirCompressListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAirCompressListener gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIILJJIL;
            Map concurrentHashMap2 = (Map) concurrentHashMap.get(str);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setAirCompressListener gameId = ");
            sb2.append(str);
            sb2.append(", airCompressListenerList size = ");
            sb2.append(concurrentHashMap2.size());
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
            concurrentHashMap2.put(Integer.valueOf(i), listener);
            concurrentHashMap.put(str, concurrentHashMap2);
            return;
        }
        AirCompressReport.LIZ.LJIJJLI(null, 1022, "gameId is null not register", 0);
    }

    public static boolean LJJIJLIJ(C11RP c11rp, String sourceApk, String targetApk) {
        Intrinsics.checkNotNullParameter(sourceApk, "sourceApk");
        Intrinsics.checkNotNullParameter(targetApk, "targetApk");
        GameCPLogger.LIZ("AirCompressManager", O.C("renameApk sourceApk = ", sourceApk, ", targetApk = ", targetApk));
        try {
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(sourceApk))) {
                AirCompressReport airCompressReport = AirCompressReport.LIZ;
                AirCompressReport.LJIIZILJ(1, c11rp, sourceApk);
            }
            boolean zRenameTo = new File(targetApk).renameTo(new File(sourceApk));
            if (!zRenameTo) {
                AirCompressReport airCompressReport2 = AirCompressReport.LIZ;
                AirCompressReport.LJIIZILJ(2, c11rp, targetApk);
                return zRenameTo;
            }
            return zRenameTo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air1", "ren3apk", "java/lang/Throwable", ProfileManager.VERSION);
            AirCompressReport airCompressReport3 = AirCompressReport.LIZ;
            AirCompressReport.LJIIZILJ(3, c11rp, GameCPLogger.getStack(th));
            return false;
        }
    }

    public static boolean LIZJ(int i, C11RP c11rp, String str) {
        boolean z;
        int iLIZIZ;
        boolean z2 = true;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && i != 0) {
            android.util.Pair pairLIZ = C11VC.LIZ(c11rp);
            if (pairLIZ != null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
                Object first = pairLIZ.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                iLIZIZ = C1791840wcV.LIZIZ(randomAccessFile, ((Number) first).longValue());
            } else {
                iLIZIZ = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("还原完成, newFileCheckSum:");
            sb.append(i);
            sb.append("  sourceMd5：");
            sb.append(iLIZIZ);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
            if (iLIZIZ != i) {
                z2 = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("还原完成, 对比md5: ");
            sb2.append(z2);
            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
            return z2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("检测md5是否一致，checkFilePath:");
        sb3.append(str);
        sb3.append(" airCompressCheckSum:");
        sb3.append(i);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
        return false;
    }

    public final void LJIIZILJ(int i, C11RP c11rp, IAirCompressInterceptCallback callback) {
        JSONObject jSONObject;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        GameCPLogger.LIZ("AirCompressManager", "触发空压还原开始");
        AirCompressReport airCompressReport = AirCompressReport.LIZ;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("fail_status", 1001);
            jSONObject2.putOpt("fail_msg", "pre start");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com11.air", "senres7pre1st", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.LIZ("AirCompressReport", O.C("sendRestorePreStart exception = ", th.getMessage()));
        }
        AirCompressReport.LJIIIIZZ("restore_pre_start", jSONObject2, c11rp);
        LJIIIIZZ = System.currentTimeMillis();
        if (c11rp != null) {
            jSONObject = c11rp.LJFF;
        } else {
            jSONObject = null;
        }
        String strLJ = C19547411Sz.LJ(jSONObject);
        if (c11rp != null) {
            str = c11rp.LIZJ;
        } else {
            str = null;
        }
        if (!LJJIIJ(c11rp, str)) {
            GameCPLogger.LIZJ("AirCompressManager", "非空压包, 直接调起安装");
            if (LJJIIZI(strLJ)) {
                AirCompressReport.LIZ.LJIJJLI(c11rp, 1006, "retry download uncompressed apk", i);
            } else if (LJJIJ(c11rp)) {
                AirCompressReport.LIZ.LJIJJLI(c11rp, 1012, "isShield page is null", i);
            } else if (c11rp != null && (str2 = c11rp.LJI) != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "offset_0.apk", false, 2, (Object) null)) {
                AirCompressReport.LIZ.LJIJJLI(c11rp, 1016, "ac finish", i);
            } else {
                AirCompressReport.LIZ.LJIJJLI(c11rp, 1005, "uncompressed apk", i);
            }
            callback.onNext();
            return;
        }
        LJ(new C11VT(i, c11rp, callback));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:140|9|(13:165|11|(12:13|(1:(2:146|16)(1:19))|20|163|21|157|22|154|(3:169|24|(11:26|27|44|(2:142|46)|49|134|50|53|(1:55)(1:60)|56|(2:58|59)(3:(1:62)|63|64)))|30|171|31)|43|44|(0)|49|134|50|53|(0)(0)|56|(0)(0))|132|42|43|44|(0)|49|134|50|53|(0)(0)|56|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01a1, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a2, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.g.bu.com11.acp", "hcha2i", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r3 = com.bytedance.memoryx.StringBuilderCache.get();
        r3.append("handle report exception = ");
        r3.append(r4.getMessage());
        com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ("ACPChannelHandler", com.bytedance.memoryx.StringBuilderCache.release(r3));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d6  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.ss.android.downloadlib.event.AdEventHandler] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.ss.android.downloadlib.event.AdEventHandler] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.downloadlib.addownload.model.ModelManager] */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJI(int r33, X.C11RP r34, java.lang.String r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIJI(int, X.11RP, java.lang.String):boolean");
    }

    public static void LJJJI(final IAirCompressInterceptCallback iAirCompressInterceptCallback, final int i, String str, final String str2, int i2) throws JSONException {
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startUpHandleAC start filePath = ");
        sb.append(str);
        sb.append(", restoreFrom = ");
        sb.append(i);
        sb.append(", gameId = ");
        sb.append(str2);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        C19540711Qk.LIZ.LJ(GlobalInfo.getContext(), "", new C11N9() { // from class: X.11Rb
            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
            }

            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) {
                String targetFilePath;
                List listSplit$default;
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startUpHandleAC downloadList = ");
                sb2.append(downloadList);
                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb2));
                String str3 = str2;
                IAirCompressInterceptCallback iAirCompressInterceptCallback2 = iAirCompressInterceptCallback;
                int i3 = i;
                for (C19545211Sd c19545211Sd : downloadList) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) c19545211Sd.LJJJLL, (CharSequence) "offset_0.apk", false, 2, (Object) null)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("startUpHandleAC 是空压下载链接 = ");
                        sb3.append(c19545211Sd.LJJJLL);
                        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb3));
                        DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11NB.LIZ(), c19545211Sd.LJJJLL);
                        String strRelease = "";
                        if (appDownloadInfo == null || (targetFilePath = appDownloadInfo.getTargetFilePath()) == null) {
                            targetFilePath = "";
                        }
                        if (!new File(targetFilePath).exists()) {
                            AirCompressManager airCompressManager = AirCompressManager.LIZ;
                            String str4 = c19545211Sd.LJJJLL;
                            if (str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{"/"}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(AppDownloadUtils.getAppDownloadPath());
                                sb4.append('/');
                                sb4.append((String) listSplit$default.get(listSplit$default.size() - 1));
                                strRelease = StringBuilderCache.release(sb4);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("getFilePath filePath = ");
                                sb5.append(strRelease);
                                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb5));
                            } else {
                                GameCPLogger.LIZIZ("AirCompressManager", "filePathSplit 为 null return");
                            }
                            targetFilePath = strRelease;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("path = ");
                        sb6.append(targetFilePath);
                        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb6));
                        AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
                        C11RP c11rpLJFF = AirCompressManager.LJFF(c19545211Sd, targetFilePath);
                        if (Intrinsics.areEqual(str3, c19545211Sd.LJIIJ)) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("startUpHandleAC 只针对 ");
                            sb7.append(str3);
                            sb7.append(" 进行还原, filePath = ");
                            sb7.append(targetFilePath);
                            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb7));
                            C11RP c11rpLJFF2 = AirCompressManager.LJFF(c19545211Sd, targetFilePath);
                            if (AirCompressManager.LJJIIJ(c11rpLJFF2, targetFilePath)) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("startUpHandleAC 开始还原 ");
                                sb8.append(str3);
                                sb8.append(", filePath = ");
                                sb8.append(targetFilePath);
                                GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb8));
                                airCompressManager2.LJ(new C11VT(i3, c11rpLJFF2, iAirCompressInterceptCallback2));
                                return;
                            }
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("startUpHandleAC ");
                            sb9.append(str3);
                            sb9.append(" 不需要处理 下载链接 = ");
                            sb9.append(c19545211Sd.LJJJLL);
                            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb9));
                            return;
                        }
                        if (AirCompressManager.LJJIIJ(c11rpLJFF, targetFilePath)) {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("startUpHandleAC 有下载未还原完成的空压包, 开始还原 filePath = ");
                            sb10.append(targetFilePath);
                            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb10));
                            airCompressManager2.LJ(new C11VT(i3, c11rpLJFF, iAirCompressInterceptCallback2));
                        } else {
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("startUpHandleAC 是空压下载链接 但不需要处理 下载链接 = ");
                            sb11.append(c19545211Sd.LJJJLL);
                            GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb11));
                        }
                    } else {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("startUpHandleAC 非空压包不需要处理 下载链接 = ");
                        sb12.append(c19545211Sd.LJJJLL);
                        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb12));
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x037b A[Catch: all -> 0x038f, TryCatch #5 {all -> 0x038f, blocks: (B:243:0x0371, B:246:0x0376, B:248:0x037b, B:251:0x0380, B:252:0x0382, B:255:0x0387), top: B:270:0x0371 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0186 A[Catch: all -> 0x019a, TryCatch #11 {all -> 0x019a, blocks: (B:89:0x017c, B:92:0x0181, B:94:0x0186, B:97:0x018b, B:98:0x018d, B:101:0x0192), top: B:282:0x017c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(com.bytedance.android.gamecp.business.api.response.AndroidDownloadInfo r20, X.C19545211Sd r21, org.json.JSONObject r22, boolean r23, boolean r24, kotlin.Pair r25, java.lang.String r26, int r27) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIJ(com.bytedance.android.gamecp.business.api.response.AndroidDownloadInfo, X.11Sd, org.json.JSONObject, boolean, boolean, kotlin.Pair, java.lang.String, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0145, code lost:
    
        if (r0 == null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJLI(final X.C11RP r23, java.lang.String r24, int r25, java.lang.String r26, long r27, com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback r29, int r30, java.lang.String r31, java.lang.String r32, java.lang.Boolean r33, int r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.AirCompressManager.LJIJJLI(X.11RP, java.lang.String, int, java.lang.String, long, com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback, int, java.lang.String, java.lang.String, java.lang.Boolean, int):void");
    }
}
