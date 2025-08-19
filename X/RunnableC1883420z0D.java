package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883420z0D implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HSImageView a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ IconMoveAnimationTasklet c;

    public RunnableC1883420z0D(HSImageView hSImageView, FrameLayout frameLayout, IconMoveAnimationTasklet iconMoveAnimationTasklet) {
        this.a = hSImageView;
        this.b = frameLayout;
        this.c = iconMoveAnimationTasklet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HSImageView hSImageView = this.a;
        FrameLayout frameLayout = this.b;
        IconMoveAnimationTasklet iconMoveAnimationTasklet = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
        iconMoveAnimationTasklet.LJ.LIZIZ(hSImageView);
    }
}
