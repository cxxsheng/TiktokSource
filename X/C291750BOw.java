package X;

import Y.ARunnableS147S0200000_6;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0BOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291750BOw extends HorizontalScrollView {
    public C291750BOw(Context context) {
        super(context, null);
        setOverScrollMode(2);
    }

    public final void LIZ(View view) {
        if (getWidth() == 0) {
            TimonTransmit.android_view_View_postDelayed(this, new ARunnableS147S0200000_6(view, this, 10), 100L);
        } else {
            smoothScrollTo(((view.getLeft() + view.getRight()) / 2) - (getWidth() / 2), 0);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.DmtAutoCenterScrollView", "com_ss_android_ugc_aweme_editSticker_text_view_DmtAutoCenterScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
