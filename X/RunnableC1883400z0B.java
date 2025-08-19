package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.WebPAnimationTasklet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883400z0B implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WebPAnimationTasklet a;

    public RunnableC1883400z0B(WebPAnimationTasklet webPAnimationTasklet) {
        this.a = webPAnimationTasklet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HSImageView hSImageView = this.a.LJFF;
        HSImageView hSImageView2 = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView = null;
        }
        hSImageView.setController(null);
        HSImageView hSImageView3 = this.a.LJFF;
        if (hSImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView3 = null;
        }
        hSImageView3.setVisibility(8);
        FrameLayout frameLayout = this.a.LJI;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimContainer");
            frameLayout = null;
        }
        HSImageView hSImageView4 = this.a.LJFF;
        if (hSImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView4);
        WebPAnimationTasklet webPAnimationTasklet = this.a;
        InterfaceC1883490z0K interfaceC1883490z0K = webPAnimationTasklet.LIZLLL;
        HSImageView hSImageView5 = webPAnimationTasklet.LJFF;
        if (hSImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
        } else {
            hSImageView2 = hSImageView5;
        }
        interfaceC1883490z0K.LIZIZ(hSImageView2);
    }
}
