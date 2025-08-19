package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567280M6p implements InterfaceC566740M4n, ViewModelStoreOwner, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final boolean b;
    public final Fragment c = null;
    public final LifecycleRegistry d = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC566740M4n
    public final Lifecycle getLifecycleCompat() {
        return this.d;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || (viewModelStore = fragmentActivity.getViewModelStore()) == null) {
            Fragment fragment = this.c;
            Intrinsics.checkNotNull(fragment);
            ViewModelStore viewModelStore2 = fragment.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore2, "<get-viewModelStore>(...)");
            return viewModelStore2;
        }
        return viewModelStore;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        MediaChooseHelper.LIZIZ("MediaChooseCustomLifeCycleOwner onDestroy");
        this.d.setCurrentState(Lifecycle.State.STARTED);
        this.d.setCurrentState(Lifecycle.State.CREATED);
        this.d.setCurrentState(Lifecycle.State.DESTROYED);
        if (this.b) {
            EventBusWrapper.post(new Object() { // from class: X.0M5I
            });
        }
    }

    public C567280M6p(FragmentActivity fragmentActivity, boolean z) {
        Lifecycle lifecycle;
        this.a = fragmentActivity;
        this.b = z;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.d.setCurrentState(Lifecycle.State.CREATED);
        this.d.setCurrentState(Lifecycle.State.STARTED);
        this.d.setCurrentState(Lifecycle.State.RESUMED);
    }
}
