package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import defpackage.v2;

/* renamed from: X.0lXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365770lXI extends AVAutoRTLImageView {
    public int a;

    public float getLeftX() {
        return getX();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public float getStartX() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return (this.a - getX()) - getMeasuredWidth();
        }
        return getX();
    }

    public void setLeftX(float f) {
        setX(f);
    }

    public void setStartX(float f) {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            f = (this.a - f) - getMeasuredWidth();
        }
        setX(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365770lXI(FragmentActivity fragmentActivity) {
        super(fragmentActivity, null);
        Context context = null;
        Context context2 = getContext();
        while (true) {
            if (context2 != null) {
                if (context2 instanceof Activity) {
                    context = context2;
                    break;
                } else if (!(context2 instanceof ContextWrapper)) {
                    break;
                } else {
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            } else {
                break;
            }
        }
        this.a = C706770RhA.LJIIIZ(context);
    }

    @Override // com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoedit.rtlview.RTLImageView", "com_ss_android_ugc_aweme_shortvideo_cut_videoedit_rtlview_RTLImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
