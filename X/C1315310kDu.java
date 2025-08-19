package X;

import Y.ACallableS15S1300000_28;
import bolts.Task;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.HashMap;

/* renamed from: X.0kDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315310kDu implements FutureCallback<BaseResponse> {
    public final /* synthetic */ HashMap LIZ;
    public final /* synthetic */ C1315590kEM LIZIZ;

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        Task.call(new ACallableS15S1300000_28(this, "/aweme/v1/guardian/platform/verify/password/", th, this.LIZ, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(BaseResponse baseResponse) {
        Task.call(new ACallableS15S1300000_28(this, "/aweme/v1/guardian/platform/verify/password/", baseResponse, this.LIZ, 2), Task.UI_THREAD_EXECUTOR);
    }

    public C1315310kDu(C1315590kEM c1315590kEM, HashMap map) {
        this.LIZIZ = c1315590kEM;
        this.LIZ = map;
    }
}
