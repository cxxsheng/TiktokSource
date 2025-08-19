package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.render.animation.AnimationController;
import com.bytedance.common.ultra.danmaku.render.animation.AnimationState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleDiggAnimationUrlAB;
import com.ss.android.ugc.aweme.feed.danmaku.ui.animation.DiggBubbleContainerView$controller$1;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830680WbX extends View {
    public static final C830700WbZ c = new Object() { // from class: X.0WbZ
    };
    public final C830690WbY a;
    public final Paint b;

    public final void setAnimationState(AnimationState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setFrameState(state);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0WbY] */
    public C830680WbX(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final String str = (String) DanmakuActionBubbleDiggAnimationUrlAB.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        final DiggBubbleContainerView$controller$1 diggBubbleContainerView$controller$1 = new DiggBubbleContainerView$controller$1(this);
        this.a = new AnimationController(str, diggBubbleContainerView$controller$1) { // from class: X.0WbY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new C1889960zAl(str, diggBubbleContainerView$controller$1));
                Intrinsics.checkNotNullParameter(str, "url");
            }
        };
        this.b = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        renderFrame(canvas, this.b, 0, 0, getWidth(), getHeight());
        if (isAnimating()) {
            postInvalidate();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.ani1.DiggBubbleContainerView", "com_ss_android_ugc_aweme_feed_danmaku_ui_animation_DiggBubbleContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
