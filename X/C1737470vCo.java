package X;

import android.text.TextUtils;
import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737470vCo {
    public static final Map<String, Boolean> LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        sb.append("Inter_Emoji_Res");
        sb.append("_dl");
        StringBuilderCache.release(sb);
        LIZ = new ConcurrentHashMap();
    }

    public static boolean LIZ(final C1737480vCp downloadInfo, String monitorTag) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(monitorTag, "monitorTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(monitorTag);
        sb.append("_from_im");
        String strRelease = StringBuilderCache.release(sb);
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            return false;
        }
        final String str = downloadInfo.LIZIZ;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        Map<String, Boolean> map = LIZ;
        Object obj = ((ConcurrentHashMap) map).get(str);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return false;
        }
        ((ConcurrentHashMap) map).put(str, bool);
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0vCq
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo2) {
                super.onProgress(downloadInfo2);
                AbsDownloadListener absDownloadListener2 = downloadInfo.LJII;
                if (absDownloadListener2 != null) {
                    absDownloadListener2.onProgress(downloadInfo2);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Map<String, Boolean> map2 = C1737470vCo.LIZ;
                ((ConcurrentHashMap) C1737470vCo.LIZ).put(str, Boolean.FALSE);
                AbsDownloadListener absDownloadListener2 = downloadInfo.LJII;
                if (absDownloadListener2 != null) {
                    absDownloadListener2.onCanceled(entity);
                }
                C1737500vCr.LIZ(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Map<String, Boolean> map2 = C1737470vCo.LIZ;
                ((ConcurrentHashMap) C1737470vCo.LIZ).put(str, Boolean.FALSE);
                AbsDownloadListener absDownloadListener2 = downloadInfo.LJII;
                if (absDownloadListener2 != null) {
                    absDownloadListener2.onSuccessed(entity);
                }
                C1737500vCr.LIZ(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo2, BaseException baseException) {
                super.onRetry(downloadInfo2, baseException);
                AbsDownloadListener absDownloadListener2 = downloadInfo.LJII;
                if (absDownloadListener2 != null) {
                    absDownloadListener2.onRetry(downloadInfo2, baseException);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo entity, BaseException e) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(e, "e");
                Map<String, Boolean> map2 = C1737470vCo.LIZ;
                ((ConcurrentHashMap) C1737470vCo.LIZ).put(str, Boolean.FALSE);
                AbsDownloadListener absDownloadListener2 = downloadInfo.LJII;
                if (absDownloadListener2 != null) {
                    absDownloadListener2.onFailed(entity, e);
                }
                C1737500vCr.LIZ(downloadInfo);
            }
        };
        C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(str);
        c19586211dJWith.LIZIZ.savePath(downloadInfo.LIZJ);
        c19586211dJWith.LIZIZ.name(downloadInfo.LIZLLL);
        c19586211dJWith.LIZIZ.retryCount(downloadInfo.LJ);
        c19586211dJWith.LIZIZ.subThreadListener(absDownloadListener);
        c19586211dJWith.LIZIZ.monitorScene(strRelease);
        c19586211dJWith.LJIILIIL(downloadInfo.LJIIIZ);
        c19586211dJWith.LJJIJIIJIL(downloadInfo.LJFF, downloadInfo.LJI, new InterfaceC1737520vCt() { // from class: X.0vCs
            @Override // X.InterfaceC1737520vCt
            public final void unZipFailed() {
                InterfaceC1737520vCt interfaceC1737520vCt = downloadInfo.LJIIIIZZ;
                if (interfaceC1737520vCt != null) {
                    interfaceC1737520vCt.unZipFailed();
                }
            }

            @Override // X.InterfaceC1737520vCt
            public final void unZipSucceed(String str2) {
                InterfaceC1737520vCt interfaceC1737520vCt = downloadInfo.LJIIIIZZ;
                if (interfaceC1737520vCt != null) {
                    interfaceC1737520vCt.unZipSucceed(str2);
                }
            }
        });
        c19586211dJWith.LJJIIJZLJL(DownloadSceneStub.ZIP);
        return true;
    }
}
