package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPQ extends AbsDownloadListener {
    public final SingleEmitter<String> a;
    public final String b;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        this.a.onSuccess(this.b);
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        ToastUtil.centerToast(R.string.__res_0x7f119f2e);
    }

    public C0PPQ(SingleEmitter<String> emitter, String filePath) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.a = emitter;
        this.b = filePath;
    }
}
