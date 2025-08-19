package X;

import Y.AObjectS123S0300000_14;
import android.view.View;
import com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Ntq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612710Ntq<T> implements ObservableSource {
    public final /* synthetic */ C612650Ntk<Object> a;
    public final /* synthetic */ Function1<Object, T> b;
    public final /* synthetic */ AbsECWindowPresenter c;

    public C612710Ntq(C612640Ntj c612640Ntj, Function1 function1, AbsECWindowPresenter absECWindowPresenter) {
        this.a = c612640Ntj;
        this.b = function1;
        this.c = absECWindowPresenter;
    }

    @Override // io.reactivex.ObservableSource
    public final void subscribe(final Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object value = this.a.getValue();
        if (value != null) {
            T tInvoke = this.b.invoke(value);
            Intrinsics.checkNotNull(tInvoke);
            observer.onNext(tInvoke);
            observer.onComplete();
            return;
        }
        View view = this.c.getView();
        final C612650Ntk<Object> c612650Ntk = this.a;
        final AbsECWindowPresenter absECWindowPresenter = this.c;
        final Function1<Object, T> function1 = this.b;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ntw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c612650Ntk.LIZIZ(absECWindowPresenter.d0(), new AObjectS123S0300000_14(observer, function1, c612650Ntk, 1), true);
            }
        });
    }
}
