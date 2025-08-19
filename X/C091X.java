package X;

import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage;
import com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPageKt;
import kotlin.Result;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.091X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C091X implements DownloadVideoListener {
    public final /* synthetic */ MutableSharedFlow<Integer> LIZ;
    public final /* synthetic */ CancellableContinuation<Boolean> LIZIZ;
    public final /* synthetic */ BizDataSchemaCompat LIZJ;

    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
    public final void onCancel() {
        RemoteResourceDownloadingPage.Companion companion = RemoteResourceDownloadingPage.Companion;
        BizDataSchemaCompat bizDataSchemaCompat = this.LIZJ;
        companion.getClass();
        ThreadExtensionKt.LIZLLL(1000L, new ALambdaS185S1100000_9(bizDataSchemaCompat, "cancel", 21));
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        System.currentTimeMillis();
        if (this.LIZIZ.isActive() && !this.LIZIZ.isCancelled() && !this.LIZIZ.isCompleted()) {
            CancellableContinuation<Boolean> cancellableContinuation = this.LIZIZ;
            Boolean bool = Boolean.FALSE;
            Result.m1866constructorimpl(bool);
            cancellableContinuation.resumeWith(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
    public final void onProgress(int i) {
        RemoteResourceDownloadingPageKt.LIZ(this.LIZ, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
    public final void onError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        RemoteResourceDownloadingPage.Companion companion = RemoteResourceDownloadingPage.Companion;
        BizDataSchemaCompat bizDataSchemaCompat = this.LIZJ;
        companion.getClass();
        ThreadExtensionKt.LIZLLL(1000L, new ALambdaS185S1100000_9(bizDataSchemaCompat, errorMsg, 21));
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        System.currentTimeMillis();
        if (this.LIZIZ.isActive() && !this.LIZIZ.isCancelled() && !this.LIZIZ.isCompleted()) {
            CancellableContinuation<Boolean> cancellableContinuation = this.LIZIZ;
            Boolean bool = Boolean.FALSE;
            Result.m1866constructorimpl(bool);
            cancellableContinuation.resumeWith(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
    public final void onSuccess(String localPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        RemoteResourceDownloadingPageKt.LIZ(this.LIZ, 100);
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        System.currentTimeMillis();
        if (this.LIZIZ.isActive() && !this.LIZIZ.isCancelled() && !this.LIZIZ.isCompleted()) {
            CancellableContinuation<Boolean> cancellableContinuation = this.LIZIZ;
            Boolean bool = Boolean.TRUE;
            Result.m1866constructorimpl(bool);
            cancellableContinuation.resumeWith(bool);
        }
    }

    public C091X(MutableSharedFlow mutableSharedFlow, long j, CancellableContinuationImpl cancellableContinuationImpl, BizDataSchemaCompat bizDataSchemaCompat) {
        this.LIZ = mutableSharedFlow;
        this.LIZIZ = cancellableContinuationImpl;
        this.LIZJ = bizDataSchemaCompat;
    }
}
