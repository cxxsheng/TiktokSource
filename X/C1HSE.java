package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import t.TimonTransmit;

/* renamed from: X.1HSE, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HSE extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ VideoContext a;

    public C1HSE(VideoContext videoContext) {
        this.a = videoContext;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        UIUtils.detachFromParent(this.a.layerHostMediaLayout);
        VideoContext videoContext = this.a;
        SimpleMediaView simpleMediaView = videoContext.simpleMediaView;
        if (simpleMediaView != null) {
            simpleMediaView.attachLayerHostLayout(videoContext.layerHostMediaLayout);
        }
        this.a.fullScreenOperator.exitFullScreenMode();
        this.a.fullScreenOperator.setVideoScreenState(0);
        this.a.notifyEvent(new CommonLayerEvent(312));
        LayerHostMediaLayout layerHostMediaLayout = this.a.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            TimonTransmit.android_view_View_post(layerHostMediaLayout, new Runnable() { // from class: X.1HSF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.fullScreenOperator.resetLayoutInDisplayCutoutMode();
                }
            });
        }
        this.a.dismissSurfaceCoverFrameIfUseSurfaceView(true);
    }
}
