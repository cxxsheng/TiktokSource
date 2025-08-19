package X;

import Y.ACallableS123S0200000_28;
import Y.ACallableS415S0100000_28;
import bolts.Task;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* renamed from: X.0kEO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315610kEO implements FutureCallback<BaseResponse> {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ AbstractC1315420kE5 LIZIZ;

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        Task.call(new ACallableS123S0200000_28(th, this, 7), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(BaseResponse baseResponse) {
        Task.call(new ACallableS415S0100000_28(this, 5), Task.UI_THREAD_EXECUTOR);
    }

    public C1315610kEO(AbstractC1315420kE5 abstractC1315420kE5, int i) {
        this.LIZIZ = abstractC1315420kE5;
        this.LIZ = i;
    }
}
