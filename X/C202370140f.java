package X;

import Y.AConsumerS127S0100000_40;
import Y.AConsumerS182S0000000_19;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* renamed from: X.140f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202370140f implements InterfaceC1277160jEN, InterfaceC1690560tz9 {
    public final WeakReference<IBaseListFragmentPanel> a;
    public final int b;
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        this.c.dispose();
    }

    @Override // X.InterfaceC1690560tz9
    public final void onDestroy() {
        BusinessComponentServiceUtils.getAppStateReporter().LIZ(this);
        this.c.dispose();
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        this.c.dispose();
        this.c.add(Observable.just("").delay(this.b, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40(this, 29), new AConsumerS182S0000000_19(6)));
    }

    public C202370140f(IBaseListFragmentPanel iBaseListFragmentPanel, int i) {
        this.a = new WeakReference<>(iBaseListFragmentPanel);
        this.b = i;
        BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this);
    }
}
