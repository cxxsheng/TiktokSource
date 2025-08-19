package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;

/* renamed from: X.1FZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313121FZj extends AbsDownloadListener {
    public static volatile C2313121FZj c;
    public static final String d;
    public String a = "";
    public boolean b;

    static {
        String strShareDir = IExternalService.Companion.getOrDefault().configService().cacheConfig().shareDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strShareDir);
        sb.append("water");
        sb.append(File.separator);
        d = StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        C965720b83 c965720b83LJ;
        UrlModel urlModelLIZIZ;
        C2313141FZl c2313141FZl = C2313111FZi.LIZ.LIZ;
        if (c2313141FZl == null || (c965720b83LJ = c2313141FZl.LJ()) == null || c965720b83LJ.LIZIZ() == null || (urlModelLIZIZ = c965720b83LJ.LIZIZ()) == null || Lists.isEmpty(urlModelLIZIZ.getUrlList())) {
            return null;
        }
        return urlModelLIZIZ.getUrlList().get(0);
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        C965720b83 c965720b83LJ;
        super.onSuccessed(downloadInfo);
        String url = downloadInfo.getUrl();
        StringBuilder sb = StringBuilderCache.get();
        String str = d;
        sb.append(str);
        sb.append(LIZIZ(url, true));
        File file = new File(StringBuilderCache.release(sb));
        C2313141FZl c2313141FZl = C2313111FZi.LIZ.LIZ;
        if (c2313141FZl != null && (c965720b83LJ = c2313141FZl.LJ()) != null) {
            String strLIZ = c965720b83LJ.LIZ();
            if (file.exists() && TextUtils.equals(DigestUtils.md5Hex(file), strLIZ)) {
                String url2 = downloadInfo.getUrl();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(LIZIZ(url2, false));
                String strRelease = StringBuilderCache.release(sb2);
                FileUtils.LIZJ(strRelease, false);
                File file2 = new File(strRelease);
                if (file2.exists() && file2.isDirectory() && file2.listFiles().length > 0) {
                    this.a = file2.getPath();
                    return;
                }
                try {
                    C0HQ2.LIZLLL(file, file2);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    this.a = file2.getPath();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.fes.wat18", "prwat1marz", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
        }
        FileUtils.LJIIIZ(str);
    }

    public static String LIZIZ(String str, boolean z) {
        String strMd5Hex = DigestUtils.md5Hex(str);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strMd5Hex);
            sb.append(".zip");
            return StringBuilderCache.release(sb);
        }
        return strMd5Hex;
    }
}
