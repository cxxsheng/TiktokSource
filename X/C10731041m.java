package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.041m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10731041m extends FrameLayout {
    public int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10731041m(Context context) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setId(R.id.rgc);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.DislikeDoubleMaskView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d25f0, this, true);
        setClickable(true);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.dis1.ui.DislikeDoubleMaskView", "com_ss_android_ugc_aweme_ml_video_channel_dislike_ui_DislikeDoubleMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        View view;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            Object parent = getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null || (measuredHeight = view.getMeasuredHeight()) <= 0) {
                measuredHeight = this.a;
            }
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
        this.a = getMeasuredHeight();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null && view.getMeasuredHeight() != getMeasuredHeight()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.041n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestLayout();
                }
            });
        }
        super.onLayout(z, i, i2, i3, i4);
    }
}
