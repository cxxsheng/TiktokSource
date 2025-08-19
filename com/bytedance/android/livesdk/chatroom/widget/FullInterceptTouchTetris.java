package com.bytedance.android.livesdk.chatroom.widget;

import X.C1483580obJ;
import X.C1699506eM;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FullInterceptTouchTetris extends LiveTetris {
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 313));

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJJIJIIJIL(), (View.OnTouchListener) this.o.getValue());
        LJJJI(C1483580obJ.class, new FullInterceptTouchTetris$onViewCreated$1(this));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.LIZ(View.class);
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        if (c1483580obJ.LIZIZ) {
            LJJIJIIJIL().setVisibility(0);
        } else {
            LJJIJIIJIL().setVisibility(8);
        }
    }
}
