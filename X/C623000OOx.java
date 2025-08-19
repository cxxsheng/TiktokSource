package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.widget.ECBenefitLabelView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623000OOx extends LinearLayout implements InterfaceC622950OOs {
    public final LivePromotionCardArgs a;
    public StringBuilder b;

    @Override // X.InterfaceC622950OOs
    public String getType() {
        return "coupon_group_widget";
    }

    @Override // X.InterfaceC622950OOs
    public final void release() {
        LIZJ();
    }

    @Override // X.InterfaceC622950OOs
    public final boolean LIZ() {
        return C617580O4b.LIZIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public InterfaceC623140OPl getParentContainer() {
        return C617580O4b.LIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public String getCurrentContentDescription() {
        StringBuilder sb = this.b;
        if (sb != null) {
            return String.valueOf(sb);
        }
        return "";
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        LIZJ();
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeAllViews();
    }

    public final void LIZJ() {
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (obj instanceof C623010OOy) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C623010OOy) it.next()).LIZJ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECLabelGroupWidget", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECLabelGroupWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0259  */
    @Override // X.InterfaceC622950OOs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C621580OJl r15) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C623000OOx.LIZIZ(X.0OJl):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C623000OOx(Context context, LivePromotionCardArgs argument) {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        int i2 = 0;
        do {
            ECBenefitLabelView eCBenefitLabelView = new ECBenefitLabelView(context, null, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(16));
            if (i2 == 0) {
                i = 0;
            } else {
                i = 4;
            }
            layoutParams.setMargins(UtilityKotlinExtentionsKt.LIZJ(i), 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCBenefitLabelView, layoutParams);
            eCBenefitLabelView.setFocusable(true);
            addView(eCBenefitLabelView);
            AccessibilityUtil.LIZLLL(this);
            i2++;
        } while (i2 < 3);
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
