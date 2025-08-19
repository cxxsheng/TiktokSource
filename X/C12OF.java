package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouDownloadDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouKVUtils;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.task.LegouAppTaskBuilder;
import com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService;
import java.io.File;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.12OF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OF {
    public static final String LIZ;
    public static volatile C12O8 LIZIZ;
    public static volatile LegouDownloadDelegate LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final long LJFF;

    public static DownloadInfo LIZIZ() {
        LegouAppTaskBuilder legouAppTaskBuilder;
        LegouDownloadDelegate legouDownloadDelegate = LIZJ;
        if (legouDownloadDelegate == null || (legouAppTaskBuilder = legouDownloadDelegate.LIZ) == null) {
            return null;
        }
        return ((IBaseDownloadService) legouDownloadDelegate.LIZJ.getValue()).getDownloadInfo(legouAppTaskBuilder.LIZJ());
    }

    public static boolean LIZJ() {
        DownloadInfo downloadInfo;
        Object objCreateFailure;
        Lazy lazy = LegouKVUtils.LIZ;
        int iIntValue = ((Number) LegouKVUtils.LIZIZ("legou_download_info_id", 0)).intValue();
        if (iIntValue == 0 || (downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue)) == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.leg4.leg7", "isapkexi4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    static {
        DownloadInfo downloadInfo;
        StringBuilder sb = StringBuilderCache.get();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()).getAbsolutePath());
        sb.append("/legou_cache");
        LIZ = StringBuilderCache.release(sb);
        LIZLLL = LIZLLL();
        LJ = LIZJ();
        Lazy lazy = LegouKVUtils.LIZ;
        int iIntValue = ((Number) LegouKVUtils.LIZIZ("legou_download_info_id", 0)).intValue();
        long jLIZIZ = 0;
        if (iIntValue != 0 && (downloadInfo = Downloader.getInstance(appContextManager.getApplicationContext()).getDownloadInfo(iIntValue)) != null) {
            try {
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.exists()) {
                    jLIZIZ = C473780IbF.LIZIZ(file);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.leg4.leg7", "gapkorcafisi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                File file2 = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
                if (file2.exists()) {
                    jLIZIZ = C473780IbF.LIZIZ(file2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.leg4.leg7", "gapkorcafisi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        LJFF = jLIZIZ;
    }

    public static void LIZ() {
        boolean z;
        Lazy lazy = LegouKVUtils.LIZ;
        long jLongValue = ((Number) LegouKVUtils.LIZIZ("last_legou_download_info_Expired_time", -1L)).longValue();
        if (0 <= jLongValue && jLongValue <= System.currentTimeMillis()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDownload ： deleteExpiredTaskOnInitTask isExpired ");
        sb.append(z);
        sb.append(" expired time ");
        sb.append(jLongValue);
        C12O4.LIZLLL(StringBuilderCache.release(sb));
        if (z) {
            String str = (String) LegouKVUtils.LIZIZ("legou_download_last_file_name", "");
            String str2 = (String) LegouKVUtils.LIZIZ("legou_download_last_temp_file", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearLastCacheFiles ： apkFilePath ");
            sb2.append(str);
            sb2.append(" cacheFilePath ");
            sb2.append(str2);
            C12O4.LIZLLL(StringBuilderCache.release(sb2));
            try {
                if (str.length() > 0) {
                    File file = new File(str);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        C12O4.LIZLLL("clearLastCacheFiles ： apkFilePath  delete success");
                    }
                }
                if (str2.length() > 0) {
                    File file2 = new File(str2);
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        C12O4.LIZLLL("clearLastCacheFiles ： cacheFile  delete success");
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.leg4.leg7", "clearLastCacheFiles$aweme_shopping_release", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static boolean LIZLLL() {
        DownloadInfo downloadInfo;
        Object objCreateFailure;
        boolean zBooleanValue;
        Object objCreateFailure2;
        boolean zBooleanValue2;
        Lazy lazy = LegouKVUtils.LIZ;
        int iIntValue = ((Number) LegouKVUtils.LIZIZ("legou_download_info_id", 0)).intValue();
        if (iIntValue == 0 || (downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue)) == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.leg4.leg7", "isapkorcafiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        try {
            objCreateFailure2 = Boolean.valueOf(new File(downloadInfo.getTempPath(), downloadInfo.getTempName()).exists());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.leg4.leg7", "isapkorcafiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Boolean bool2 = (Boolean) obj;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (!zBooleanValue && !zBooleanValue2) {
            return false;
        }
        return true;
    }
}
