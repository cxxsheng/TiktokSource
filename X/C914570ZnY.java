package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914570ZnY implements C07VH, InterfaceC914590Zna {
    public final C1477550oRa a;
    public final CompositeDisposable b;

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 727);
        Observable<C18485075s> observableObserveOn = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("xplay_video_upload_result").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLJII = RxUtilKt.LJII(observableObserveOn, new ALambdaS147S1100000_22("xplay_video_upload_result", (String) aLambdaS914S0100000_30, (Function1<? super C18485075s, Unit>) 2));
        Intrinsics.checkNotNullExpressionValue(disposableLJII, "subscribeOnErrorNoOp(...)");
        RxUtilKt.LIZIZ(disposableLJII, this.b);
    }

    public C914570ZnY(C1477550oRa xplayMessageService) {
        Intrinsics.checkNotNullParameter(xplayMessageService, "xplayMessageService");
        this.a = xplayMessageService;
        this.b = new CompositeDisposable();
    }
}
