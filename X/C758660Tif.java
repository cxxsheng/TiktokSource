package X;

import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758660Tif {
    public AbsDownloadTask LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;
    public Function1<? super DownloadInfo, Unit> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C758670Tig LJII = new AbsDownloadListener() { // from class: X.0Tig
        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onCanceled(DownloadInfo downloadInfo) {
            C758660Tif c758660Tif = this.a;
            c758660Tif.LJ = false;
            c758660Tif.LJFF = false;
            c758660Tif.LJI = true;
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onProgress(DownloadInfo entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            C758660Tif c758660Tif = this.a;
            if (!c758660Tif.LJI) {
                c758660Tif.LJ = true;
            }
            Function1<? super DownloadInfo, Unit> function1 = c758660Tif.LIZLLL;
            if (function1 != null) {
                function1.invoke(entity);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(DownloadInfo downloadInfo) {
            C758660Tif c758660Tif = this.a;
            c758660Tif.LJ = false;
            c758660Tif.LJFF = false;
            c758660Tif.LJI = false;
            Function0<Unit> function0 = c758660Tif.LIZIZ;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            C758660Tif c758660Tif = this.a;
            c758660Tif.LJ = false;
            c758660Tif.LJFF = false;
            c758660Tif.LJI = false;
            Function0<Unit> function0 = c758660Tif.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
        }
    };
}
