package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCastLoadingView implements ILiveCastLoadingView {
    public final Context LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView
    public final View getView() {
        return (View) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView
    public final boolean isAnimating() {
        return ((LiveDoubleColorBallAnimationView) this.LIZIZ.getValue()).isAnimating();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView
    public final void startAnimation() {
        ((LiveDoubleColorBallAnimationView) this.LIZIZ.getValue()).startAnimate();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView
    public final void stopAnimation() {
        ((LiveDoubleColorBallAnimationView) this.LIZIZ.getValue()).stopAnimate();
    }

    public ReplayCastLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 116));
    }
}
