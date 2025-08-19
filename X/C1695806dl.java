package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1695806dl extends ScrollView {
    public int a;
    public LinearLayout b;
    public ValueAnimator c;

    public final LinearLayout getLinearContainer() {
        return this.b;
    }

    public final ValueAnimator getMValueAnimator() {
        return this.c;
    }

    public final int getTextColor() {
        return this.a;
    }

    public final void setMValueAnimator(ValueAnimator valueAnimator) {
        this.c = valueAnimator;
    }

    public final void setTextColor(int i) {
        this.a = i;
    }

    public final void setLinearContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.b = linearLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1695806dl(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = new LinearLayout(context);
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.cus12.NumberScrollView", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_customview_NumberScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
