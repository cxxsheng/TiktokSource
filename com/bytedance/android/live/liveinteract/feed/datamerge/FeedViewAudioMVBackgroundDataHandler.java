package com.bytedance.android.live.liveinteract.feed.datamerge;

import X.C0Q89;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* loaded from: classes8.dex */
public final class FeedViewAudioMVBackgroundDataHandler extends C0Q89 {
    public InteractiveSongMvManager b;
    public final Function1<IOrderSingMVInfo, Unit> c = new ALambdaS899S0100000_15(this, 135);

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        new CompositeDisposable();
    }

    @Override // X.C0Q8Q
    public final void detach() {
        InteractiveSongMvManager interactiveSongMvManager = this.b;
        if (interactiveSongMvManager != null) {
            interactiveSongMvManager.LJFF();
        }
        this.b = null;
    }
}
