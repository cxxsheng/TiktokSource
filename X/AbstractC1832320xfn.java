package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;

/* renamed from: X.0xfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1832320xfn<T> extends Block<T> implements InterfaceC566740M4n {
    public final LifecycleRegistry r = new LifecycleRegistry(this);

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC566740M4n
    public final Lifecycle getLifecycleCompat() {
        return this.r;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onPause() {
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void onResume() {
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onStart() {
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onStop() {
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void onCreate() {
        super.onCreate();
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void onDestroy() {
        this.r.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }
}
