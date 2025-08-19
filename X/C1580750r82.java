package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0r82, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580750r82 implements ByteXGenericLifecycleObserver {
    public boolean a;
    public final /* synthetic */ ChatChannelLinkStateController b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.a = true;
        this.b.Zk1(ChannelLinkStateEvent.ToBackground);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.a = false;
        this.b.Zk1(ChannelLinkStateEvent.ToForeground);
    }

    public C1580750r82(ChatChannelLinkStateController chatChannelLinkStateController) {
        this.b = chatChannelLinkStateController;
    }
}
