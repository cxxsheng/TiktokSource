package X;

import android.widget.SeekBar;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0tkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681580tkf extends VideoSeekBarControlV1 implements ByteXGenericLifecycleObserver {
    public AnonymousClass1470 C3;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onContainerResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onContainerPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onContainerResume() {
        LJJJI(true);
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onContainerPause() {
        this.a.LJIILIIL(8, "onContainerPause");
        this.b.setVisibility(8);
    }

    public final void LJJJJ() {
        boolean zLIZ = C903420ZPl.LIZ(ActivityStack.getTopActivity());
        boolean zIsPad = IPadCommonServiceDelegate.INSTANCE.isPad();
        if ((zIsPad && C1693080u3D.LJIIJJI(this.E)) || (zLIZ && !zIsPad)) {
            this.a.LJIILIIL(8, "refreshSeekBarVisibility");
            this.b.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1, android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        AnonymousClass1470 anonymousClass1470 = this.C3;
        if (anonymousClass1470 != null) {
            AnonymousClass1470.Yk1(anonymousClass1470, 1, 1);
        }
    }

    @Subscribe
    public final void onFullFeedFragmentPageStateChangeEvent(C1681550tkc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJJ(event.LIZIZ, event.LIZ, true);
        LJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onFullFeedVideoChangeEvent(C1681480tkV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
            super.onFullFeedVideoChangeEvent(event);
            LJJJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
            super.onPlayerControllerRenderFirstFrameEvent(event);
            LJJJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1
    @Subscribe
    public void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.T, event.LIZLLL)) {
            super.onPlayerControllerVideoStatusEvent(event);
            LJJJJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1681580tkf(C1671620tUb p, FeedShareFragmentPanel feedShareFragmentPanel) {
        super(p);
        Intrinsics.checkNotNullParameter(p, "p");
        EventBusWrapper.register(this);
        LJJIIJ(feedShareFragmentPanel);
    }

    @Override // com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1, X.AbstractC1681660tkn
    public final void LIZJ(SeekBar seekBar, boolean z) throws JSONException {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        IPlayerManager iPlayerManager;
        super.LIZJ(seekBar, z);
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
        if (iPlayerManager2 != null && (iSimPlayerLLIIJLIL = iPlayerManager2.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPaused() && (iPlayerManager = C1681600tkh.LIZ) != null) {
            iPlayerManager.resumePlay();
        }
        AnonymousClass1470 anonymousClass1470 = this.C3;
        if (anonymousClass1470 != null) {
            AnonymousClass1470.Yk1(anonymousClass1470, 1, 2);
        }
    }
}
