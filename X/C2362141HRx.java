package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362141HRx implements C1HS4, ByteXGenericLifecycleObserver {
    public final Lifecycle a;
    public final C1HS4 b;
    public final InterfaceC843780Wwf c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    @Override // X.C1HS4
    public final void LLJL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLZLLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void l(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnCreate owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.LLJL(owner);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnDestroy owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.LLLZLL(owner, this.c);
        this.c.LJI(this.a, this);
        this.a.removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnPause owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.w(owner, this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnResume owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.LLLLLLJ(owner, this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStart owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.LLZLLLL(owner);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStop owner:");
        sb.append(owner.getClass().getSimpleName());
        C844080Wx9.LIZ("EPLifeCycleObserver", StringBuilderCache.release(sb));
        this.b.l(owner);
    }

    @Override // X.C1HS4
    public final void LLLLLLJ(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLLLLLLLL(EPVideoView ePVideoView, boolean z) {
        this.b.LLLLLLLLL(ePVideoView, z);
    }

    @Override // X.C1HS4
    public final void LLLZLL(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void w(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public C2362141HRx(Lifecycle lifecycle, EPVideoView videoPlayer, C1HS4 lifeCycleVideoHandler) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifeCycleVideoHandler, "lifeCycleVideoHandler");
        Intrinsics.checkNotNullParameter(videoPlayer, "videoPlayer");
        this.a = lifecycle;
        this.b = lifeCycleVideoHandler;
        this.c = videoPlayer;
        lifecycle.addObserver(this);
    }

    @Override // X.C1HS4
    public final void LJZL(EPVideoView ePVideoView, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId ");
        sb.append(str);
        sb.append(" onAudioFocusLoss ");
        C844080Wx9.LIZ("EPLifeCycleVideoHandler", StringBuilderCache.release(sb));
        this.b.LJZL(ePVideoView, str, z);
    }

    @Override // X.C1HS4
    public final void LLLZZ(EPVideoView ePVideoView, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId ");
        sb.append(str);
        sb.append(" onAudioFocusGain ");
        C844080Wx9.LIZ("EPLifeCycleVideoHandler", StringBuilderCache.release(sb));
        this.b.LLLZZ(ePVideoView, str, z);
    }
}
