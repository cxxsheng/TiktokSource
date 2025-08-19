package X;

import Y.ACallableS109S0200000_12;
import Y.ACallableS399S0100000_12;
import android.graphics.drawable.Drawable;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* renamed from: X.0LBI, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LBI extends C0LBJ {
    public void LIZIZ(Drawable drawable) {
        throw null;
    }

    public void LIZJ(Drawable drawable) {
        throw null;
    }

    public final void LIZ() {
        LIZIZ(UGFileUtilsKt.getContext().getResources().getDrawable(R.drawable.__res_0x7f084b71));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        Task.call(new ACallableS399S0100000_12(this, 45), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        CampaignLogger.INSTANCE.i("ShareCoinTaskDownloadListener", "ShareCoinTaskDownloadListener onSuccess");
        Task.callInBackground(new ACallableS109S0200000_12(this, downloadInfo, 27));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        Task.call(new ACallableS399S0100000_12(this, 46), Task.UI_THREAD_EXECUTOR);
    }
}
