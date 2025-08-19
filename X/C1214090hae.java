package X;

import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214090hae implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ VideoItemParams a;
    public final /* synthetic */ View.OnLayoutChangeListener b;
    public final /* synthetic */ LifecycleOwner c;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        View videoView;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        BaseFeedPlayerView feedPlayerView = this.a.getFeedPlayerAbility().getFeedPlayerView();
        if (feedPlayerView != null && (videoView = feedPlayerView.getVideoView()) != null) {
            videoView.removeOnLayoutChangeListener(this.b);
        }
        this.c.getLifecycle().removeObserver(this);
    }

    public C1214090hae(VideoItemParams videoItemParams, View.OnLayoutChangeListener onLayoutChangeListener, LifecycleOwner lifecycleOwner) {
        this.a = videoItemParams;
        this.b = onLayoutChangeListener;
        this.c = lifecycleOwner;
    }
}
