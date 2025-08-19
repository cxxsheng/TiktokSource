package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0412, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0412 extends FrameLayout {
    public boolean a;
    public View b;

    public final View getRealBizView() {
        return this.b;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.a) {
            super.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0412(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setRealVisibility(8);
    }

    public final void setRealVisibility(int i) {
        this.a = true;
        setVisibility(i);
        this.a = false;
    }

    public final void setRealBizView(View view) {
        if (view != null && view.getParent() == null) {
            if (getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            }
            addView(view);
            this.b = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bot1.fra1.man.FeedBtnControlView", "com_ss_android_ugc_aweme_feed_bottombtn_framework_manager_FeedBtnControlView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
