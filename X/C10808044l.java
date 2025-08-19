package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.044l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C10808044l extends ViewGroup {
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.LunaAdaptableHeadLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_LunaAdaptableHeadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10808044l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int marginStart;
        int marginEnd;
        int measuredWidth;
        int marginStart2;
        int marginEnd2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            int measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginStart = marginLayoutParams2.getMarginStart();
                    marginEnd = marginLayoutParams2.getMarginEnd();
                } else {
                    marginStart = 0;
                    marginEnd = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 == null) {
                    return;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getVisibility() == 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 != null) {
                        measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredWidth();
                    } else {
                        return;
                    }
                } else {
                    measuredWidth = 0;
                }
                ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1).getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginStart2 = marginLayoutParams.getMarginStart();
                    marginEnd2 = marginLayoutParams.getMarginEnd();
                } else {
                    marginStart2 = 0;
                    marginEnd2 = 0;
                }
                if (measuredWidth2 + marginStart + marginEnd + measuredWidth + marginStart2 + marginEnd2 < size) {
                    return;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((((size - marginStart) - marginEnd) - measuredWidth) - marginStart2) - marginEnd2, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        /*
            r10 = this;
            int r9 = r10.getChildCount()
            r8 = 0
            r7 = 0
        L6:
            if (r8 >= r9) goto L53
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r10, r8)
            java.lang.String r0 = "getChildAt(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            int r5 = r6.getMeasuredWidth()
            int r4 = r6.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L4f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L50
            int r3 = r1.getMarginEnd()
            int r2 = r1.getMarginStart()
        L2d:
            if (r8 != 0) goto L41
            if (r1 == 0) goto L3f
            int r1 = r1.topMargin
        L33:
            int r0 = r5 + r2
            int r4 = r4 + r1
            r6.layout(r2, r1, r0, r4)
            int r5 = r5 + r3
            int r5 = r5 + r2
        L3b:
            int r7 = r7 + r5
            int r8 = r8 + 1
            goto L6
        L3f:
            r1 = 0
            goto L33
        L41:
            if (r1 == 0) goto L4d
            int r1 = r1.topMargin
        L45:
            int r2 = r2 + r7
            int r0 = r2 + r5
            int r4 = r4 + r1
            r6.layout(r2, r1, r0, r4)
            goto L3b
        L4d:
            r1 = 0
            goto L45
        L4f:
            r1 = 0
        L50:
            r3 = 0
            r2 = 0
            goto L2d
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10808044l.onLayout(boolean, int, int, int, int):void");
    }
}
