package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Saw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728390Saw extends C728380Sav {
    @Override // X.C728380Sav
    public final void LJIILL(Context context) {
        RectF rectF = this.b;
        if (rectF != null && rectF.top < 0.0f) {
            this.b = null;
        }
        super.LJIILL(context);
    }

    @Override // X.C728380Sav, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.DMTImageBorderLineView", "com_ss_android_ugc_aweme_tag_widget_DMTImageBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728390Saw(Context context, RectF mBorderRect, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBorderRect, "mBorderRect");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(context), C728380Sav.LJIJJLI(context));
        if (mBorderRect.width() / mBorderRect.height() > 0.5625f) {
            this.f2212t = true;
            mBorderRect.left = getLeftViewXMargin();
            mBorderRect.right = getRightViewXMargin();
            this.b = mBorderRect;
        }
        this.u = true;
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setDeltaX(i);
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<DMTImageBorderLineView> mBorderRect = ");
        sb.append(mBorderRect);
        sb.append("  centerH = ");
        sb.append(layoutParams.height / 2);
        sb.append(" centerV = ");
        sb.append(layoutParams.width / 2);
        C1G59.LIZLLL(c418520GMl, "TagSticker", StringBuilderCache.release(sb));
    }
}
