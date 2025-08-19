package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1105704Ea extends AppCompatImageView {
    public Function0<Unit> a;

    public C1105704Ea() {
        throw null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setDownEventListener(Function0<Unit> downAction) {
        Intrinsics.checkNotNullParameter(downAction, "downAction");
        this.a = downAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1105704Ea(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Function0<Unit> function0;
        if (motionEvent != null && motionEvent.getAction() == 0 && (function0 = this.a) != null) {
            function0.invoke();
        }
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.NoTouchImageView", "com_ss_android_ugc_aweme_longervideo_landscape_view_NoTouchImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
