package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622780OOb extends LinearLayout implements C0OQD {
    public final LivePromotionCardArgsV2 a;
    public final InterfaceC622650ONo b;

    @Override // X.C0OQD
    public String getCurrentContentDescription() {
        return "";
    }

    public String getType() {
        return "coupon_group_widget";
    }

    @Override // X.C0OQD
    public final void release() {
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECLabelGroupWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECLabelGroupWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622780OOb(Context context, InterfaceC622650ONo interfaceC622650ONo, LivePromotionCardArgsV2 argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        this.b = interfaceC622650ONo;
        AccessibilityUtil.LIZLLL(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt.getLeft() + childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    childAt.layout(childAt.getLeft(), childAt.getTop(), childAt.getLeft(), childAt.getBottom());
                } else {
                    return;
                }
            }
        }
    }
}
