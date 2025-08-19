package X;

import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewAnimOpt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0hfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216910hfC extends DuxTextView {
    public int i;

    public final int getRealViewPagerWidth() {
        return this.i;
    }

    public final void setRealViewPagerWidth(int i) {
        this.i = i;
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.h.C2PreviewDuxTextView", "com_ss_android_ugc_aweme_c2feed_helper_C2PreviewDuxTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        int i;
        super.setTranslationX(f);
        if (C2PreviewAnimOpt.LIZ() && (i = this.i) > 0) {
            float f2 = i;
            float f3 = 0.030000001f * f2;
            float fFloatValue = f2 * (0.02f - ((Number) C2PreviewHorizontalScrollHelper.LIZJ.getValue()).floatValue());
            if (getTranslationX() < 0.0f && Math.abs(getTranslationX()) > f3) {
                setAlpha(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(1 - ((Math.abs(getTranslationX()) - f3) / fFloatValue), 1.0f), 0.0f));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1216910hfC(FragmentActivity context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = -1;
    }
}
