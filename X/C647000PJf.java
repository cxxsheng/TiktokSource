package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GamePerformGameResourceDownloadActionResultModel;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0PJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647000PJf implements C11PL {
    public final /* synthetic */ C646990PJe LIZ;

    @Override // X.C11PL
    public final void onContinue() {
        C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_ACTION", "performGameResourceDownloadAction onContinue");
        C646990PJe c646990PJe = this.LIZ;
        GamePerformGameResourceDownloadActionResultModel gamePerformGameResourceDownloadActionResultModel = new GamePerformGameResourceDownloadActionResultModel();
        gamePerformGameResourceDownloadActionResultModel.LIZ(GamePerformGameResourceDownloadActionResultModel.Code.Success);
        c646990PJe.finishWithResult(gamePerformGameResourceDownloadActionResultModel);
    }

    @Override // X.C11PL
    public final void LIZ() {
        C1EWE.LIZIZ(4, "RESOURCE_DOWNLOAD_ACTION", "performGameResourceDownloadAction onWaitWifi");
        C646990PJe c646990PJe = this.LIZ;
        GamePerformGameResourceDownloadActionResultModel gamePerformGameResourceDownloadActionResultModel = new GamePerformGameResourceDownloadActionResultModel();
        gamePerformGameResourceDownloadActionResultModel.LIZ(GamePerformGameResourceDownloadActionResultModel.Code.Failed);
        C647010PJg c647010PJg = new C647010PJg();
        c647010PJg.LIZ(Integer.valueOf(BuildConfig.VERSION_CODE));
        gamePerformGameResourceDownloadActionResultModel.LIZIZ(c647010PJg);
        c646990PJe.finishWithResult(gamePerformGameResourceDownloadActionResultModel);
    }

    public C647000PJf(C646990PJe c646990PJe) {
        this.LIZ = c646990PJe;
    }

    @Override // X.C11PL
    public final void onError(Integer num, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performGameResourceDownloadAction error =");
        sb.append(num);
        sb.append(" ，msg =");
        sb.append(str);
        C1EWE.LIZIZ(6, "RESOURCE_DOWNLOAD_ACTION", StringBuilderCache.release(sb));
        C646990PJe c646990PJe = this.LIZ;
        GamePerformGameResourceDownloadActionResultModel gamePerformGameResourceDownloadActionResultModel = new GamePerformGameResourceDownloadActionResultModel();
        gamePerformGameResourceDownloadActionResultModel.LIZ(GamePerformGameResourceDownloadActionResultModel.Code.Failed);
        C647010PJg c647010PJg = new C647010PJg();
        c647010PJg.LIZ(num);
        c647010PJg.LIZIZ(str);
        gamePerformGameResourceDownloadActionResultModel.LIZIZ(c647010PJg);
        c646990PJe.finishWithResult(gamePerformGameResourceDownloadActionResultModel);
    }
}
