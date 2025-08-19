package com.bytedance.android.livesdk.ktvimpl.base.component;

import X.InterfaceC1429805bx;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class AbsViewComponent implements ViewModelStoreOwner, InterfaceC1429805bx, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final ViewGroup b;
    public final LifecycleRegistry c;
    public final Lazy d;
    public final Lazy e;
    public ViewGroup f;

    public void LIZIZ() {
    }

    public abstract ViewGroup LIZLLL();

    public void LJ() {
    }

    public abstract void LJFF();

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return LJI();
    }

    public final ViewModelStore LJI() {
        return (ViewModelStore) this.e.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.c.setCurrentState(Lifecycle.State.DESTROYED);
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, viewGroup);
        }
        this.a.getLifecycle().removeObserver(this);
        ((ViewModelStore) this.e.getValue()).clear();
        ((CompositeDisposable) this.d.getValue()).clear();
    }

    public final void LIZ(ViewGroup.LayoutParams layoutParams) {
        LJFF();
        ViewGroup viewGroupLIZLLL = LIZLLL();
        if (viewGroupLIZLLL != null) {
            this.f = viewGroupLIZLLL;
            this.b.addView(viewGroupLIZLLL, layoutParams);
            this.c.setCurrentState(Lifecycle.State.STARTED);
            LJ();
            LIZIZ();
        }
    }

    public AbsViewComponent(LifecycleOwner owner, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.a = owner;
        this.b = containerView;
        this.c = new LifecycleRegistry(this);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(146));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        owner.getLifecycle().addObserver(this);
        this.c.setCurrentState(Lifecycle.State.CREATED);
    }
}
