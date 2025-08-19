package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041N, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C041N extends LinearLayout {
    public C04FI a;
    public AnonymousClass0407 b;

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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.rec8.hol.WindowRecommendedNoticeHolder$WindowNoticeView", "com_bytedance_android_window_shop_search_recyclerview_holder_WindowRecommendedNoticeHolder$WindowNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C041N(Context context) {
        super(context);
        setOrientation(1);
        setGravity(17);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.a = new C04FI(context2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = C357840Dtj.LIZIZ(8);
        layoutParams.bottomMargin = C357840Dtj.LIZIZ(16);
        addView(this.a, layoutParams);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        AnonymousClass0407 anonymousClass0407 = new AnonymousClass0407(context3);
        this.b = anonymousClass0407;
        addView(anonymousClass0407, new LinearLayout.LayoutParams(-2, -2));
    }
}
