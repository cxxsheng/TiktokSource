package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05X2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05X2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoChorusWidget a;

    public C05X2(VideoChorusWidget videoChorusWidget) {
        this.a = videoChorusWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        float height;
        VideoChorusWidget videoChorusWidget = this.a;
        ViewGroup viewGroup = videoChorusWidget.containerView;
        if (viewGroup == null || (view = videoChorusWidget.contentView) == null) {
            return;
        }
        int iMin = Math.min(viewGroup.getWidth(), (int) (viewGroup.getHeight() * 0.5625f));
        int height2 = viewGroup.getHeight();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (height2 == 0) {
            height = 1.0f;
        } else {
            height = viewGroup.getHeight() / height2;
        }
        view.setScaleX(height);
        view.setScaleY(height);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.requestLayout();
    }
}
