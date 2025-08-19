package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.19dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21625519dS extends AbstractC21625719dU {
    public static final String b;
    public static volatile C21625519dS c;
    public String a;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJI());
        sb.append(File.separator);
        sb.append("festival");
        b = StringBuilderCache.release(sb);
    }

    public C21625519dS() {
        if (!C0W45.LIZLLL()) {
            LIZ(b);
        } else {
            FileUtils.LIZJ(b, false);
        }
    }

    public static void LIZ(String str) {
        try {
            FileUtils.LJIIIZ(str);
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.com.fes2", "delfil3", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("NoSuchMethodError in FestivalResDownloader-deleteFiles, path is ", str, ", error is ", e.getMessage()));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        String targetFilePath = downloadInfo.getTargetFilePath();
        if (TextUtils.isEmpty(targetFilePath)) {
            return;
        }
        File file = new File(targetFilePath);
        if (C0W45.LIZ() != null && C0W45.LIZ().LIZJ() != null) {
            String str = C0W45.LIZ().LIZJ().LIZ;
            if (file.exists() && TextUtils.equals(DigestUtils.md5Hex(file), str)) {
                File file2 = new File((String) null);
                if (file2.exists() && file2.listFiles().length > 0) {
                    LIZ(file2.getPath());
                }
                File fileLIZJ = FileUtils.LIZJ(null, false);
                try {
                    C0HQ2.LIZLLL(new File(targetFilePath), fileLIZJ);
                    this.a = fileLIZJ.getPath();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.com.fes2", "osuc3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            LIZ(file.getPath());
        }
    }
}
