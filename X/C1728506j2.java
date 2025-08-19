package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.play.ReplayPlayFragment;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06j2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1728506j2 implements InterfaceC1725006iT, C07VH {
    public final VSApplicationScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1725006iT
    public final ReplayFloatWindowManager LIZIZ() {
        Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
        return C1707706fg.LIZ();
    }

    @Override // X.InterfaceC1725006iT
    public final void LIZJ() {
        Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
        C1707706fg.LIZ().LJI = false;
    }

    @Override // X.InterfaceC1725006iT
    public final Class<? extends InterfaceC1774706qU> LIZLLL(boolean z) {
        if (z) {
            return ReplayLandscapeInteractionFragment.class;
        }
        return ReplayPortraitInteractionFragment.class;
    }

    public C1728506j2(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.InterfaceC1725006iT
    public final InterfaceC282530AvY LIZ(long j, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", System.currentTimeMillis());
        bundle2.putLong("live.intent.extra.ROOM_ID", j);
        ReplayPlayFragment replayPlayFragment = new ReplayPlayFragment();
        replayPlayFragment.setArguments(bundle2);
        return replayPlayFragment;
    }
}
