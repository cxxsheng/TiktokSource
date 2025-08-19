package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;

/* renamed from: X.0kcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1330370kcC implements ViewModelStoreOwner, ByteXGenericLifecycleObserver {
    public Context a;
    public View b;
    public View c;
    public C1318760kJT d;
    public InterfaceC1330390kcE e;
    public boolean f;
    public ViewModelStore g;

    public int LJIILLIIL() {
        return 0;
    }

    public void LJIJ(View view) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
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

    public final WidgetManager LJIIZILJ() {
        return ((C1330380kcD) this.e).LIZ;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return ((C1330380kcD) this.e).LIZ;
    }

    public final Activity LJIILL() {
        return ((C1330380kcD) this.e).LIZ.getActivity();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        if (this.g == null) {
            this.g = new ViewModelStore();
        }
        return this.g;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.f = false;
        LJIJ(this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f = true;
        ViewModelStore viewModelStore = this.g;
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
    }
}
