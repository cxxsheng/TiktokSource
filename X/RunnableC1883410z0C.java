package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0z0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883410z0C implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IconMoveAnimationTasklet a;
    public final /* synthetic */ FrameLayout b;

    public RunnableC1883410z0C(IconMoveAnimationTasklet iconMoveAnimationTasklet, FrameLayout frameLayout) {
        this.a = iconMoveAnimationTasklet;
        this.b = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IconMoveAnimationTasklet iconMoveAnimationTasklet = this.a;
        List<HSImageView> list = iconMoveAnimationTasklet.LJIIIZ;
        FrameLayout frameLayout = this.b;
        for (HSImageView hSImageView : list) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
            iconMoveAnimationTasklet.LJ.LIZIZ(hSImageView);
        }
        ((ArrayList) this.a.LJIIIZ).clear();
    }
}
