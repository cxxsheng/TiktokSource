package X;

import Y.AConsumerS287S0200000_42;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16T5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16T5 {
    public final InterfaceC2177708Yi LIZ;
    public final InterfaceC20823116Tq LIZIZ;
    public final InterfaceC20822916To LIZJ;
    public final CompositeDisposable LIZLLL;
    public Rect LJ;
    public C16TU LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public Boolean LJIIIZ;

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(this.LJIIIZ, Boolean.TRUE)) {
            return;
        }
        if (this.LJIIIIZZ) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.i("PayFVChecker", "startPayFooterVisibleCheck: already start");
                return;
            }
            return;
        }
        this.LJIIIIZZ = true;
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ2 != null) {
            interfaceC1912620zlJLJIIIIZZ2.i("PayFVChecker", "startPayFooterVisibleCheck");
        }
        Disposable disposableSubscribe = Observable.just("").delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS287S0200000_42(view, this, 5));
        if (disposableSubscribe != null) {
            this.LIZLLL.add(disposableSubscribe);
        }
    }

    public C16T5(InterfaceC2177708Yi recoverProvider, InterfaceC20823116Tq lynxViewStatusFetcher, InterfaceC20822916To checkResultCallback) {
        Intrinsics.checkNotNullParameter(recoverProvider, "recoverProvider");
        Intrinsics.checkNotNullParameter(lynxViewStatusFetcher, "lynxViewStatusFetcher");
        Intrinsics.checkNotNullParameter(checkResultCallback, "checkResultCallback");
        this.LIZ = recoverProvider;
        this.LIZIZ = lynxViewStatusFetcher;
        this.LIZJ = checkResultCallback;
        this.LIZLLL = new CompositeDisposable();
        this.LJ = new Rect();
    }
}
