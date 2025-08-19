package X;

import Y.ACallableS136S0200000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OG, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OG implements InterfaceC21145317iC, C07VH {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.clear();
    }

    @Override // X.InterfaceC21145317iC
    public final void LJIIIZ(C17QE data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!((Boolean) C21146617iP.LJJIIZ.getValue(null, C21146617iP.LIZ[28])).booleanValue()) {
            return;
        }
        RxUtilKt.LIZIZ(Single.fromCallable(new ACallableS136S0200000_43(this, data, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 534), 889), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(262), 890)), this.a);
    }
}
