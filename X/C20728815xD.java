package X;

import Y.ACallableS429S0100000_42;
import android.app.Activity;
import bolts.Task;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.utils.ExternalServiceManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.15xD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20728815xD extends AbsDownloadListener {
    public boolean a;
    public final /* synthetic */ C20728915xE b;

    public final boolean LIZ() {
        if (this.b.LJIIZILJ.get() != null && !this.b.LJIIZILJ.get().isFinishing()) {
            return false;
        }
        return true;
    }

    public C20728815xD(C20728915xE c20728915xE) {
        this.b = c20728915xE;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        if (downloadInfo != null && !this.a) {
            C1289380jY5.LJFF(3, "video_dl", "", this.b.LIZIZ(downloadInfo.getCurBytes(), false));
            this.a = true;
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) throws JSONException {
        if (downloadInfo != null && !this.a) {
            C1289380jY5.LJFF(3, "video_dl", "", this.b.LIZIZ(downloadInfo.getCurBytes(), false));
            this.a = true;
        }
        this.b.LJJIII.LIZLLL(C20728915xE.LJIIIZ());
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            this.b.LJJJJLL = System.currentTimeMillis();
            C20728915xE c20728915xE = this.b;
            c20728915xE.LJIL = 0L;
            Task.callInBackground(new ACallableS429S0100000_42(c20728915xE, 28));
            this.a = false;
            C20728915xE c20728915xE2 = this.b;
            c20728915xE2.LJJIFFI = true;
            c20728915xE2.LJJII = false;
            C1289380jY5.LJIIJJI(1, -1, "video_dl", "");
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            long totalBytes = downloadInfo.getTotalBytes();
            if (totalBytes <= 0) {
                totalBytes = downloadInfo.getXTotalBytes();
            }
            int curBytes = (int) (((downloadInfo.getCurBytes() * 1.0f) / totalBytes) * 100.0f);
            if (!LIZ()) {
                C20728915xE c20728915xE = this.b;
                c20728915xE.LJJIL = curBytes;
                if (!c20728915xE.LJJJJZ && !c20728915xE.LJJJJZI) {
                    c20728915xE.LJIIL = curBytes;
                } else {
                    c20728915xE.LJIIL = (curBytes * 40) / c20728915xE.LJII;
                }
                int i = c20728915xE.LJIIL;
                if (i >= 100) {
                    c20728915xE.LJIIL = 100;
                } else if (i < 0) {
                    c20728915xE.LJIIL = 0;
                }
                c20728915xE.LJIIJJI = totalBytes;
                Worker.postMain(c20728915xE.LJJLIIIJJI);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
        if (downloadInfo == null) {
            return;
        }
        String targetFilePath = downloadInfo.getTargetFilePath();
        C20728915xE c20728915xE = this.b;
        c20728915xE.LJJIFFI = false;
        c20728915xE.LJJIIJZLJL = downloadInfo.getTotalBytes();
        HashMap map = new HashMap();
        map.put("share_channel", "download");
        map.put("enter_from", this.b.LJJJJJ);
        map.put("schema_type", Integer.valueOf(this.b.LJJJJJL));
        map.put("token_form", UGCMonitor.TYPE_VIDEO);
        map.put("object_id", this.b.LJIJI.getAid());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        map.put("download_source", Integer.valueOf(this.b.LJJJJL));
        map.put("save_method", 0);
        map.put("logo_name", this.b.LJIIJ());
        C19914512pA.LIZIZ(map);
        C20728915xE c20728915xE2 = this.b;
        if (c20728915xE2.LJJ) {
            return;
        }
        String aid = c20728915xE2.LJIJI.getAid();
        int awemeType = this.b.LJIJI.getAwemeType();
        boolean zIsFamiliar = this.b.LJIJI.isFamiliar();
        C2266301DgP c2266301DgP = new C2266301DgP();
        c2266301DgP.LIZIZ = aid;
        c2266301DgP.LIZIZ(zIsFamiliar);
        c2266301DgP.LJJJJ = 1;
        c2266301DgP.LIZJ = awemeType;
        c2266301DgP.LIZ = C16EP.LIZ(c20728915xE2.LJJJJJ);
        c2266301DgP.LIZ = c20728915xE2.LJJJI.getFirst().intValue();
        c20728915xE2.LJJIJLIJ.sendRequest(c2266301DgP.LIZ());
        C20728915xE c20728915xE3 = this.b;
        c20728915xE3.getClass();
        ExternalServiceManager.Companion.LIZIZ(new C20729115xG(c20728915xE3, targetFilePath));
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        boolean z;
        boolean zLIZ;
        DownloadInfo downloadInfo2;
        AbsDownloadListener absDownloadListener;
        if (baseException == null) {
            this.b.LJIIJJI();
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.b.LJJJJLL);
        C20728915xE c20728915xE = this.b;
        String str = c20728915xE.LJJJ;
        if (!c20728915xE.LJJJLIIL && !c20728915xE.LJJJJZ && !c20728915xE.LJJJJZI) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = Integer.valueOf(baseException.getErrorCode());
        String message = baseException.getMessage();
        Boolean bool = Boolean.FALSE;
        C20728915xE c20728915xE2 = this.b;
        UrlModel urlModel = c20728915xE2.LJJIZ;
        Aweme aweme = c20728915xE2.LJIJI;
        if (aweme == null) {
            zLIZ = false;
        } else {
            zLIZ = PrivacyPermissionService.LIZIZ.LIZ(aweme);
        }
        Task.callInBackground(new CallableC20730215xR(-1L, urlModel, bool, numValueOf, lValueOf, null, str, message, zLIZ, z));
        if (LIZ()) {
            return;
        }
        C20728915xE c20728915xE3 = this.b;
        if (c20728915xE3.LJJ) {
            return;
        }
        Aweme aweme2 = c20728915xE3.LJIJI;
        String str2 = c20728915xE3.LJJJ;
        StringBuilder sb = new StringBuilder("DownloaderError:error_code:");
        sb.append(baseException.getErrorCode());
        sb.append(",error_message:");
        sb.append(baseException.getMessage());
        if (aweme2 != null) {
            sb.append(",aweme_id:");
            sb.append(aweme2.getAid());
        }
        C14CB.LIZ("aweme_movie_download_error_message", "download", sb.toString(), str2);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b.LJJJJLL;
        Lazy lazy = DebugToastUtils.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("视频下载失败重试次数：");
        sb2.append(this.b.LJIJJ);
        String strRelease = StringBuilderCache.release(sb2);
        this.b.getClass();
        C20728915xE.LJIIIZ();
        DebugToastUtils.LIZ(strRelease, "share_download_opt");
        C20728915xE c20728915xE4 = this.b;
        if (c20728915xE4.LJIJJ < 3) {
            c20728915xE4.LJIIZILJ(baseException.getErrorCode(), baseException.getErrorMessage(), -1L, jCurrentTimeMillis, false);
            C20728915xE c20728915xE5 = this.b;
            c20728915xE5.LJIJJ++;
            UrlModel urlModel2 = c20728915xE5.LJJIZ;
            if (urlModel2 != null && !CollectionUtils.isEmpty(urlModel2.getUrlList())) {
                C20728915xE c20728915xE6 = this.b;
                List<String> urlList = c20728915xE6.LJJIZ.getUrlList();
                C20728915xE c20728915xE7 = this.b;
                c20728915xE6.LJJJ = urlList.get(c20728915xE7.LJIJJ % c20728915xE7.LJJIZ.getUrlList().size());
            }
            C20728915xE c20728915xE8 = this.b;
            c20728915xE8.LJJJ = C20050113Qi.LIZJ(c20728915xE8.LJJJ);
            if (ABManager.getInstance().getBooleanValue(true, "share_open_download_opt", 31744, false)) {
                C20728915xE c20728915xE9 = this.b;
                c20728915xE9.LJJIIJ = c20728915xE9.LJJJ;
                if (C20728915xE.LJIILLIIL(c20728915xE9.LJIJI)) {
                    C20728915xE c20728915xE10 = this.b;
                    C19588611dh c19588611dh = c20728915xE10.LJJIII;
                    Activity context = c20728915xE10.LJIIZILJ.get();
                    String sourceId = this.b.LJIJI.getAid();
                    C20728915xE c20728915xE11 = this.b;
                    String originalUrl = c20728915xE11.LJJIIJ;
                    String url = c20728915xE11.LJJJ;
                    String fileSaveDirectory = InterfaceC20731415xd.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.b.LJIILL);
                    sb3.append(".mp4");
                    String fileName = StringBuilderCache.release(sb3);
                    c19588611dh.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                    Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(fileSaveDirectory, "fileSaveDirectory");
                    Intrinsics.checkNotNullParameter(fileName, "fileName");
                    Map<String, Integer> map = C19588611dh.LIZLLL;
                    Integer num = map.get(originalUrl);
                    if (num != null) {
                        num.intValue();
                        if (Downloader.getInstance(context).canResume(num.intValue())) {
                            int iIntValue = num.intValue();
                            if (c19588611dh.LIZIZ != null && (downloadInfo2 = Downloader.getInstance(context).getDownloadInfo(iIntValue)) != null && (absDownloadListener = c19588611dh.LIZIZ) != null) {
                                absDownloadListener.onProgress(downloadInfo2);
                            }
                            Downloader.getInstance(context).restart(num.intValue());
                            Downloader.getInstance(context).addMainThreadListener(num.intValue(), c19588611dh.LIZIZ);
                            c19588611dh.LIZ = num.intValue();
                            c19588611dh.LIZJ = true;
                            return;
                        }
                    }
                    DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
                    AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(url);
                    absDownloadTaskWith.name(fileName);
                    absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("downloader_scene", UGCMonitor.TYPE_VIDEO));
                    absDownloadTaskWith.savePath(fileSaveDirectory);
                    absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
                    absDownloadTaskWith.monitorScene("feed_video_long");
                    absDownloadTaskWith.mainThreadListener(c19588611dh.LIZIZ);
                    int iDownload = absDownloadTaskWith.download();
                    map.put(originalUrl, Integer.valueOf(iDownload));
                    c19588611dh.LIZ = iDownload;
                    c19588611dh.LIZJ = false;
                    return;
                }
                C20728915xE c20728915xE12 = this.b;
                C19588611dh c19588611dh2 = c20728915xE12.LJJIII;
                Activity activity = c20728915xE12.LJIIZILJ.get();
                String aid = this.b.LJIJI.getAid();
                String str3 = this.b.LJJJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.b.LJIILL);
                sb4.append(".mp4");
                c19588611dh2.LIZIZ(activity, aid, str3, StringBuilderCache.release(sb4), InterfaceC20731415xd.LIZIZ);
                return;
            }
            if (C20728915xE.LJIILLIIL(this.b.LJIJI)) {
                C20728915xE c20728915xE13 = this.b;
                C19588611dh c19588611dh3 = c20728915xE13.LJJIII;
                Activity activity2 = c20728915xE13.LJIIZILJ.get();
                String aid2 = this.b.LJIJI.getAid();
                C20728915xE c20728915xE14 = this.b;
                String str4 = c20728915xE14.LJJIIJ;
                String str5 = c20728915xE14.LJJJ;
                String str6 = InterfaceC20731415xd.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.b.LJIILL);
                sb5.append(".mp4");
                c19588611dh3.LIZ(activity2, aid2, str4, str5, str6, StringBuilderCache.release(sb5));
                return;
            }
            C20728915xE c20728915xE15 = this.b;
            C19588611dh c19588611dh4 = c20728915xE15.LJJIII;
            Activity activity3 = c20728915xE15.LJIIZILJ.get();
            String aid3 = this.b.LJIJI.getAid();
            String str7 = this.b.LJJJ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(this.b.LJIILL);
            sb6.append(".mp4");
            c19588611dh4.LIZIZ(activity3, aid3, str7, StringBuilderCache.release(sb6), InterfaceC20731415xd.LIZIZ);
            return;
        }
        c20728915xE4.LJJIFFI = false;
        c20728915xE4.LJIIJJI();
        C20728915xE c20728915xE16 = this.b;
        C19588611dh c19588611dh5 = c20728915xE16.LJJIII;
        Activity context2 = c20728915xE16.LJIIZILJ.get();
        c19588611dh5.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        Downloader.getInstance(context2).cancel(c19588611dh5.LIZ);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(baseException.getMessage());
        sb7.append("    ***  重试次数 *** :");
        sb7.append(this.b.LJIJJ);
        String strRelease2 = StringBuilderCache.release(sb7);
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(baseException.getErrorCode()));
            eventJsonBuilderNewBuilder.addValuePair("errorDes", strRelease2);
            if (C20728915xE.LJIILLIIL(this.b.LJIJI)) {
                eventJsonBuilderNewBuilder.addValuePair("longVideo", (Integer) 1);
            } else {
                eventJsonBuilderNewBuilder.addValuePair("longVideo", (Integer) 0);
            }
            eventJsonBuilderNewBuilder.addValuePair("awemeId", this.b.LJIJI.getAid());
            eventJsonBuilderNewBuilder.addValuePair("url", this.b.LJJJ);
            TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 1, eventJsonBuilderNewBuilder.build());
        }
        this.b.LJJIJ.event("download_error", String.valueOf(baseException.getErrorCode()));
        C14CB.LIZ("aweme_movie_download_log", "", strRelease2, this.b.LJJJ);
        this.b.LJIIZILJ(baseException.getErrorCode(), baseException.getErrorMessage(), -1L, jCurrentTimeMillis, true);
        C1289380jY5.LIZIZ(2, "video_dl", "", this.b.LIZIZ(-1L, false));
    }
}
