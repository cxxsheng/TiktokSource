package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.view.HistoryChip;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0O3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617360O3f extends CardView {
    public final HistoryChip a;

    public final HistoryChip getChip() {
        return this.a;
    }

    @Override // androidx.cardview.widget.CardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.HistoryChip$WrapCard", "com_ss_android_ugc_aweme_search_common_view_HistoryChip$WrapCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617360O3f(Context context, HistoryChip chip) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chip, "chip");
        this.a = chip;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0O3g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 17;
                C617360O3f c617360O3f = this.a;
                c617360O3f.addView(c617360O3f.getChip(), layoutParams);
                this.a.setRadius(HistoryChip.g);
                this.a.setCardElevation(0.0f);
                this.a.setCardBackgroundColor(135665699);
            }
        });
    }
}
