package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.SelfFansBatchOperationApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.BatchSendComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835510xkw extends AbstractC540800L2t<C1835520xkx> {
    public static final /* synthetic */ int k = 0;
    public C782300Ufh i;
    public C1835540xkz j;

    @Override // X.AbstractC540800L2t, com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent
    public final AbstractC1719310ujW LJIJI() {
        return new C1835520xkx();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
        LJIIL(new BatchSendComponent());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onResume() {
        super.onResume();
        ((C1835520xkx) LJIJ()).LIZIZ.postValue(Boolean.TRUE);
        SelfFansBatchOperationApi.LIZ.getClass();
        SelfFansBatchOperationApi value = SelfFansBatchOperationApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Observable<BatchInfoResponse> observableBatchInfo = value.batchInfo();
        final FragmentActivity fragmentActivity = this.h;
        C1831510xeU.LIZJ(observableBatchInfo, new ApiObserver<BatchInfoResponse>(fragmentActivity) { // from class: X.0xkv
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZIZ(ApiObserver.ErrorType errorType) {
                IMLog.LIZJ(String.valueOf(errorType));
                C1745020vOz.LJIIIIZZ(this.d.h, "网络错误，请稍后再试", 0, 12);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                IMLog.LIZJ(String.valueOf(e.getMessage()));
                C1745020vOz.LJIIIIZZ(this.d.h, "加载错误，请稍后再试", 0, 12);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BatchInfoResponse batchInfoResponse) {
                String str;
                MutableLiveData<C1833130xh6> mutableLiveData;
                MutableLiveData<C1IQW> mutableLiveData2;
                BatchInfoResponse batchInfoResponse2 = batchInfoResponse;
                if (batchInfoResponse2 != null && batchInfoResponse2.status_code == 0) {
                    ((C1835520xkx) this.d.LJIJ()).LIZ.postValue(batchInfoResponse2);
                    C782300Ufh c782300Ufh = this.d.i;
                    if (c782300Ufh != null && (mutableLiveData2 = c782300Ufh.a) != null) {
                        mutableLiveData2.postValue(batchInfoResponse2.LJJZ());
                    }
                    C1835540xkz c1835540xkz = this.d.j;
                    if (c1835540xkz != null && (mutableLiveData = c1835540xkz.a) != null) {
                        mutableLiveData.postValue(batchInfoResponse2.LJJLIIIJLLLLLLLZ());
                    }
                    ((C1835520xkx) this.d.LJIJ()).LIZ.postValue(batchInfoResponse2);
                    ((C1835520xkx) this.d.LJIJ()).LIZIZ.postValue(Boolean.FALSE);
                    return;
                }
                FragmentActivity fragmentActivity2 = this.d.h;
                if (batchInfoResponse2 == null || (str = batchInfoResponse2.status_msg) == null) {
                    str = "服务错误";
                }
                C1745020vOz.LJIIIIZZ(fragmentActivity2, str, 0, 12);
            }
        }, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835510xkw(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
