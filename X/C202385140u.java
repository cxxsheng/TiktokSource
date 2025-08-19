package X;

import Y.AConsumerS127S0100000_40;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.skylight.container.SkyLightRefreshManager$delayRefresh$2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202385140u implements ByteXGenericLifecycleObserver {
    public final InterfaceC202389140y a;
    public final long b;
    public long c;
    public Disposable d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean LIZ() {
        if (System.currentTimeMillis() - this.c >= this.b) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        this.c = System.currentTimeMillis();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = Observable.timer(this.b, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 129), 47), new AConsumerS127S0100000_40((Function1) SkyLightRefreshManager$delayRefresh$2.INSTANCE, 47));
    }

    public C202385140u(InterfaceC202389140y mProvider) {
        Intrinsics.checkNotNullParameter(mProvider, "mProvider");
        this.a = mProvider;
        this.b = TimeUnit.SECONDS.toMillis(C206200k5.LIZ);
        Lifecycle lifecycle = mProvider.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }
}
