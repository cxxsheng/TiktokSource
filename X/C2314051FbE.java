package X;

import Y.ACallableS416S0100000_29;
import Y.AConsumerS124S1100000_50;
import Y.AConsumerS196S0000000_49;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.1FbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2314051FbE extends AbsDownloadListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ C2314101FbJ b;

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        this.b.LJ = false;
        Observable.fromCallable(new ACallableS416S0100000_29(downloadInfo, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S1100000_50(this, this.a, 1), new AConsumerS196S0000000_49(10));
    }

    public C2314051FbE(C2314101FbJ c2314101FbJ, String str) {
        this.b = c2314101FbJ;
        this.a = str;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        this.b.LJ = false;
        ALogger.e("LiveFontManager", baseException);
    }
}
