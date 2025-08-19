package X;

import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.core.download.TTDownloadException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.WriteStorageException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HQK extends C1HQJ implements InterfaceC1641440shv {
    public boolean f;
    public final List<Integer> g;
    public boolean h;
    public final boolean i;

    @Override // X.InterfaceC1641440shv
    public final void onEnterRoom() {
        LJFF(true);
    }

    @Override // X.InterfaceC1641440shv
    public final void onExitRoom() {
        LJFF(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HQK(InterfaceC21216617th mFileCacheFactory) {
        super(mFileCacheFactory);
        Intrinsics.checkNotNullParameter(mFileCacheFactory, "mFileCacheFactory");
        this.g = new ArrayList();
        this.i = C0Q6U.LIZ();
    }

    public final void LJFF(boolean z) {
        this.f = !z;
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            DownloadInfo downloadInfo = Downloader.getInstance(C1621630sBy.LJI()).getDownloadInfo(((Number) it.next()).intValue());
            if (downloadInfo != null && downloadInfo.getDownloadProcess() <= 0) {
                downloadInfo.setOpenLimitSpeed(this.f);
            } else {
                it.remove();
            }
        }
    }

    @Override // X.C1HQJ, X.InterfaceC21216217td
    public final void LIZ(final C21215217tT request, InterfaceC21216117tc<String> consumer) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (!this.h) {
            ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).registRoomStateListner(this);
            this.h = true;
        }
        this.c = consumer;
        final String strLIZIZ = LIZIZ(request);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
            downloadTaskWith.url(request.LIZIZ());
            int iLastIndexOf = strLIZIZ.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                strSubstring = strLIZIZ.substring(iLastIndexOf);
            } else {
                strSubstring = null;
            }
            downloadTaskWith.name(strSubstring);
            downloadTaskWith.monitorScene("gift_asset");
            downloadTaskWith.savePath(LIZLLL(strLIZIZ));
            downloadTaskWith.isOpenLimitSpeed(this.f);
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1HQQ
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    super.onProgress(entity);
                    if (this.a.b) {
                        request.LJII = entity.getTotalBytes();
                    }
                    if (this.a.i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TTDownload Progress assetsId:  ");
                        sb.append(request.LIZ);
                        sb.append("  md5=  ");
                        sb.append(entity.getName());
                        sb.append("  speed(MB/s)=  ");
                        sb.append(entity.getDownloadSpeed());
                        C21223317um.LIZ("DouyinTTSpeedLimitDownloadProducer", StringBuilderCache.release(sb));
                        C1HQK c1hqk = this.a;
                        c1hqk.getClass();
                        if (C0Q6U.LIZ()) {
                            entity.getDownloadSpeed();
                            c1hqk.getClass();
                        }
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo entity) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    super.onSuccessed(entity);
                    InterfaceC21216117tc<String> interfaceC21216117tc = this.a.c;
                    if (interfaceC21216117tc != null) {
                        interfaceC21216117tc.LJFF(request, strLIZIZ);
                    }
                    if (this.a.i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TTDownload Success assetsId:  ");
                        sb.append(request.LIZ);
                        sb.append("  md5=  ");
                        sb.append(entity.getName());
                        sb.append("  speed(MB/s)=  ");
                        sb.append(entity.getDownloadSpeed());
                        C21223317um.LIZ("DouyinTTSpeedLimitDownloadProducer", StringBuilderCache.release(sb));
                        this.a.LJ(entity);
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo entity, BaseException e) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onFailed(entity, e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DouyinTTSpeedLimitDownloadProducer");
                    sb.append(e.getErrorMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    C21215217tT c21215217tT = request;
                    int errorCode = e.getErrorCode();
                    String url = entity.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                    TTDownloadException tTDownloadException = new TTDownloadException(strRelease, e, c21215217tT, errorCode, new C1899220zPh(url));
                    InterfaceC21216117tc<String> interfaceC21216117tc = this.a.c;
                    if (interfaceC21216117tc != null) {
                        interfaceC21216117tc.LJI(request, tTDownloadException);
                    }
                    if (this.a.i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("TTDownloadFailed assetsId:  ");
                        sb2.append(request.LIZ);
                        sb2.append("  md5=  ");
                        sb2.append(entity.getName());
                        sb2.append("  speed(MB/s)=  ");
                        sb2.append(entity.getDownloadSpeed());
                        C21223317um.LIZ("DouyinTTSpeedLimitDownloadProducer", StringBuilderCache.release(sb2));
                    }
                }
            });
            int iDownload = downloadTaskWith.download();
            ((ArrayList) this.g).add(Integer.valueOf(iDownload));
            return;
        }
        WriteStorageException writeStorageException = new WriteStorageException("write storage failed.", new IOException("mkdirs return false"), request);
        InterfaceC21216117tc<String> interfaceC21216117tc = this.c;
        if (interfaceC21216117tc != null) {
            interfaceC21216117tc.LJI(request, writeStorageException);
        }
    }
}
