package X;

import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19788612Nt implements InterfaceC19789112Ny {
    public final List<Pair<String, String>> LIZ;
    public final InterfaceC19788912Nw LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public Integer LJ;

    public final void LIZIZ() {
        if (!this.LIZ.isEmpty()) {
            LIZ(0, this.LIZ.get(0).getFirst(), this.LIZ.get(0).getSecond());
        }
    }

    @Override // X.InterfaceC19789112Ny
    public final void cancel() {
        Integer num = this.LJ;
        if (num != null) {
            if (Downloader.getInstance(C1621630sBy.LJI()).getStatus(num.intValue()) != -3) {
                Downloader.getInstance(C1621630sBy.LJI()).cancel(num.intValue());
            }
        }
    }

    public final void LIZ(final int i, String url, String path) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(url);
        String strSubstring = null;
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
        String strSubstring2 = null;
        if (iLastIndexOf$default != -1) {
            strSubstring = path.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        downloadTaskWith.name(strSubstring);
        int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default2 != -1) {
            strSubstring2 = path.substring(0, iLastIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        downloadTaskWith.savePath(strSubstring2);
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.12Nu
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    C19788612Nt c19788612Nt = this.a;
                    int i2 = i;
                    InterfaceC19788912Nw interfaceC19788912Nw = c19788612Nt.LIZIZ;
                    float f = c19788612Nt.LIZJ;
                    interfaceC19788912Nw.onProgress(f + ((i2 * (c19788612Nt.LIZLLL - f)) / c19788612Nt.LIZ.size()) + ((downloadInfo.getDownloadProcess() * (c19788612Nt.LIZLLL - c19788612Nt.LIZJ)) / (c19788612Nt.LIZ.size() * 100.0f)));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                int size = this.a.LIZ.size();
                int i2 = i;
                if (size > i2 + 1) {
                    C19788612Nt c19788612Nt = this.a;
                    c19788612Nt.LIZ(i + 1, c19788612Nt.LIZ.get(i2 + 1).getFirst(), this.a.LIZ.get(i + 1).getSecond());
                    return;
                }
                this.a.LIZIZ.onFinished();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                this.a.LIZIZ.onFailed();
            }
        });
        downloadTaskWith.monitorScene("live_backtrack_record");
        this.LJ = Integer.valueOf(downloadTaskWith.download());
    }

    public C19788612Nt(List urlMap, C0G30 callBack, float f, float f2) {
        Intrinsics.checkNotNullParameter(urlMap, "urlMap");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = urlMap;
        this.LIZIZ = callBack;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
