package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Nwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614650Nwy extends CardView {
    public final ECWindowHistoryChip a;

    public final ECWindowHistoryChip getChip() {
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryChip$WrapCard", "com_bytedance_android_ec_window_base_search_history_ECWindowHistoryChip$WrapCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C614650Nwy(Context context, ECWindowHistoryChip chip) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chip, "chip");
        this.a = chip;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nwz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 17;
                C614650Nwy c614650Nwy = this.a;
                c614650Nwy.addView(c614650Nwy.getChip(), layoutParams);
                this.a.setRadius(ECWindowHistoryChip.f);
                this.a.setCardElevation(0.0f);
                this.a.setCardBackgroundColor(-789516);
            }
        });
    }
}
