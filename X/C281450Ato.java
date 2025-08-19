package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ato, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281450Ato extends FrameLayout {
    public final Integer a;
    public final C10877047c b;
    public final C1383805Mz c;

    public final Integer getColumnSize() {
        return this.a;
    }

    public final C1383805Mz getShimmerView() {
        return this.c;
    }

    public final C10877047c getSkeletonView() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.loa5.DetailShimmerLoadingView", "com_ss_android_ugc_aweme_challenge_ui_loading_DetailShimmerLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C281450Ato(Context context, Integer num, int i) {
        super(context, null, 0);
        num = (i & 8) != 0 ? 3 : num;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = num;
        C10877047c c10877047c = new C10877047c(context, num);
        this.b = c10877047c;
        addView(c10877047c, new FrameLayout.LayoutParams(-1, -1));
        C1383805Mz c1383805Mz = new C1383805Mz(context);
        this.c = c1383805Mz;
        addView(c1383805Mz, new FrameLayout.LayoutParams(-1, -1));
    }
}
