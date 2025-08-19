package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C040C extends LinearLayout {
    public TextView a;
    public AnonymousClass0409 b;

    public final AnonymousClass0409 getRecommendHeader() {
        return this.b;
    }

    public final TextView getTextView() {
        return this.a;
    }

    public final void setRecommendHeader(AnonymousClass0409 anonymousClass0409) {
        Intrinsics.checkNotNullParameter(anonymousClass0409, "<set-?>");
        this.b = anonymousClass0409;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.a = textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.rec2.w.ShopAggregateDividerView", "com_bytedance_android_shopping_store_recommend_widget_ShopAggregateDividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040C(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setGravity(17);
        TextView textView = new TextView(context);
        textView.setTextColor(1461065763);
        textView.setTextSize(1, 12.0f);
        textView.setPadding(0, 0, 0, C357840Dtj.LIZIZ(10));
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
        this.a = textView;
        AnonymousClass0409 anonymousClass0409 = new AnonymousClass0409(context);
        anonymousClass0409.setPadding(0, C357840Dtj.LIZIZ(16), 0, 0);
        this.b = anonymousClass0409;
        addView(anonymousClass0409, new LinearLayout.LayoutParams(-2, -2));
    }
}
