package X;

import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS371S0200000_30;
import com.bytedance.android.annie.bridge.method.GetDeviceStatsResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414090mnE extends AbstractC1412940mlN<C1439960nSx, GetDeviceStatsResultModel> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1439960nSx params = (C1439960nSx) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = Observable.create(new AOSubscribeS371S0200000_30(params, context, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 5));
    }
}
