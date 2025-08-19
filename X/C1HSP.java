package X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.event.CommonLayerEvent;

/* renamed from: X.1HSP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSP extends C2353391Gxa implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final C1HSY a;
    public final VideoContext b;
    public final Lifecycle c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final boolean onBackPressedWhenFullScreen(VideoContext videoContext) {
        return this.a.onBackPressedWhenFullScreen(videoContext);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onScreenOff(VideoContext videoContext) {
        this.a.onScreenOff(videoContext);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onScreenUserPresent(VideoContext videoContext) {
        this.a.onScreenUserPresent(videoContext);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnCreate owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(401));
        this.a.onLifeCycleOnCreate(lifecycleOwner, this.b);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnDestroy owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(406));
        this.a.onLifeCycleOnDestroy(lifecycleOwner, this.b);
        this.b.cleanUp(this.c);
        this.b.unregisterLifeCycleVideoHandler(this.c);
        this.c.removeObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnPause owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(404));
        this.a.onLifeCycleOnPause(lifecycleOwner, this.b);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnResume owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(403));
        this.a.onLifeCycleOnResume(lifecycleOwner, this.b);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStart owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(402));
        this.a.onLifeCycleOnStart(lifecycleOwner, this.b);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStop owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        this.b.notifyEvent(this.c, new CommonLayerEvent(405));
        this.a.onLifeCycleOnStop(lifecycleOwner, this.b);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onAudioFocusGain(VideoContext videoContext, boolean z) {
        this.a.onAudioFocusGain(videoContext, z);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onAudioFocusLoss(VideoContext videoContext, boolean z) {
        this.a.onAudioFocusLoss(videoContext, z);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onFullScreen(boolean z, int i, boolean z2) {
        this.a.onFullScreen(z, i, z2);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final boolean onInterceptFullScreen(boolean z, int i, boolean z2) {
        return this.a.onInterceptFullScreen(z, i, z2);
    }

    public C1HSP(Lifecycle lifecycle, C1HSY c1hsy, VideoContext videoContext) {
        this.c = lifecycle;
        this.a = c1hsy;
        this.b = videoContext;
        lifecycle.addObserver(this);
    }

    @Override // X.C2353391Gxa, X.C1HSY
    public final void onNetWorkChanged(NetworkUtils.NetworkType networkType, VideoContext videoContext, Context context, Intent intent) {
        this.a.onNetWorkChanged(networkType, videoContext, context, intent);
    }
}
