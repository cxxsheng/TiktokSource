package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0jkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297340jkv {
    public final FragmentActivity LIZ;
    public Aweme LIZIZ;
    public final C1297330jku LIZJ;
    public boolean LIZLLL;

    public final boolean LIZIZ() {
        return this.LIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void LIZJ() {
        if (LIZIZ() && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            LIZLLL();
        }
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            EventBusWrapper.register(this);
            this.LIZ.getLifecycle().addObserver(this.LIZJ);
        }
    }

    public final void LIZLLL() {
        String aid;
        Aweme awemeAl1 = C2002107m4.al1(this.LIZ);
        if (LIZ(awemeAl1)) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            this.LIZIZ = awemeAl1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realPause aid:");
            if (awemeAl1 != null) {
                aid = awemeAl1.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", isPlaying");
            sb.append(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying());
            Logger.d("DialogFeedPlayerTracker2", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0jku] */
    public C1297340jkv(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ = fragmentActivity;
        this.LIZJ = new ByteXGenericLifecycleObserver() { // from class: X.0jku
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C1297340jkv c1297340jkv = this.a;
                if (c1297340jkv.LIZLLL) {
                    EventBusWrapper.unregister(c1297340jkv);
                    c1297340jkv.LIZ.getLifecycle().removeObserver(c1297340jkv.LIZJ);
                    c1297340jkv.LIZLLL = false;
                }
            }
        };
    }

    public static boolean LIZ(Aweme aweme) {
        String aid;
        if (aweme == null || aweme.isLive() || (aid = aweme.getAid()) == null || aid.length() == 0) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZIZ()) {
            return;
        }
        int i = event.LIZJ;
        if (i != 3 && i != 5) {
            return;
        }
        LIZLLL();
    }
}
