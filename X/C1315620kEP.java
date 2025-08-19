package X;

import Y.ACallableS123S0200000_28;
import Y.ACallableS415S0100000_28;
import bolts.Task;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* renamed from: X.0kEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315620kEP implements FutureCallback<BaseResponse> {
    public final /* synthetic */ AbstractC1315490kEC LIZ;

    public C1315620kEP(AbstractC1315490kEC abstractC1315490kEC) {
        this.LIZ = abstractC1315490kEC;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        Task.call(new ACallableS123S0200000_28(th, this, 6), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(BaseResponse baseResponse) {
        Task.call(new ACallableS415S0100000_28(this, 4), Task.UI_THREAD_EXECUTOR);
    }
}
