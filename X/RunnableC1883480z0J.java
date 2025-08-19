package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.PathEffectAnimationTasklet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883480z0J implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HSImageView a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ PathEffectAnimationTasklet c;

    public RunnableC1883480z0J(HSImageView hSImageView, FrameLayout frameLayout, PathEffectAnimationTasklet pathEffectAnimationTasklet) {
        this.a = hSImageView;
        this.b = frameLayout;
        this.c = pathEffectAnimationTasklet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HSImageView hSImageView = this.a;
        FrameLayout frameLayout = this.b;
        PathEffectAnimationTasklet pathEffectAnimationTasklet = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
        pathEffectAnimationTasklet.LJ.LIZIZ(hSImageView);
    }
}
