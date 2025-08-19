package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758650Tie {
    public AbsDownloadTask LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;
    public Function1<? super DownloadInfo, Unit> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final C758680Tih LJI = new AbsDownloadListener() { // from class: X.0Tih
        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onCanceled(DownloadInfo downloadInfo) {
            C758650Tie c758650Tie = this.a;
            c758650Tie.LJ = false;
            c758650Tie.LJFF = false;
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(DownloadInfo downloadInfo) {
            C758650Tie c758650Tie = this.a;
            c758650Tie.LJ = false;
            c758650Tie.LJFF = false;
            Function0<Unit> function0 = c758650Tie.LIZIZ;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onProgress(DownloadInfo entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            C758650Tie c758650Tie = this.a;
            c758650Tie.LJ = true;
            Function1<? super DownloadInfo, Unit> function1 = c758650Tie.LIZLLL;
            if (function1 != null) {
                function1.invoke(entity);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            C758650Tie c758650Tie = this.a;
            c758650Tie.LJ = false;
            c758650Tie.LJFF = false;
            Function0<Unit> function0 = c758650Tie.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
        }
    };

    public final void LIZIZ() {
        if (!this.LJFF) {
            this.LJFF = true;
            AbsDownloadTask absDownloadTask = this.LIZ;
            if (absDownloadTask != null) {
                absDownloadTask.download();
            }
        }
    }

    public final void LIZ(String url, String savePath, String name) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(name, "name");
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
        absDownloadTaskWith.name(name);
        absDownloadTaskWith.needCommonParams(true);
        absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("tools_publish", UGCMonitor.TYPE_VIDEO));
        absDownloadTaskWith.savePath(savePath);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.mainThreadListener(this.LJI);
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.autoDeleteAfterFailed(true);
        absDownloadTaskWith.monitorScene("tools_publish");
        this.LIZ = absDownloadTaskWith;
    }
}
