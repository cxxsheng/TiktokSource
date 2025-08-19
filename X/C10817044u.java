package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.044u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C10817044u extends LinearLayoutCompat {
    public C10817044u() {
        throw null;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.LunaAdaptableLinearLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_LunaAdaptableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10817044u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i, int i2) {
        View next;
        int marginStart;
        int marginEnd;
        int measuredWidth;
        int marginStart2;
        int marginEnd2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        Iterator<View> it = new Sequence<View>() { // from class: X.044v
            @Override // kotlin.sequences.Sequence
            public final Iterator<View> iterator() {
                C10817044u c10817044u = this.LIZ;
                ViewGroup viewGroup = this;
                c10817044u.getClass();
                Intrinsics.checkNotNullParameter(viewGroup, "<this>");
                return new C1899000zPL(viewGroup);
            }
        }.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof TextView));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = next;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0)) != null) {
            int measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
            int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginStart = marginLayoutParams3.getMarginStart();
                marginEnd = marginLayoutParams3.getMarginEnd();
            } else {
                marginStart = 0;
                marginEnd = 0;
            }
            Iterator<View> it2 = new Sequence<View>() { // from class: X.044v
                @Override // kotlin.sequences.Sequence
                public final Iterator<View> iterator() {
                    C10817044u c10817044u = this.LIZ;
                    ViewGroup viewGroup = this;
                    c10817044u.getClass();
                    Intrinsics.checkNotNullParameter(viewGroup, "<this>");
                    return new C1899000zPL(viewGroup);
                }
            }.iterator();
            int i3 = 0;
            int i4 = 0;
            while (it2.hasNext()) {
                View next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = next2;
                if (!Intrinsics.areEqual(view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                    if (view.getVisibility() == 0) {
                        measuredWidth = view.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginStart2 = marginLayoutParams2.getMarginStart();
                    } else {
                        marginStart2 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginEnd2 = marginLayoutParams.getMarginEnd();
                    } else {
                        marginEnd2 = 0;
                    }
                    i3 += measuredWidth + marginStart2 + marginEnd2;
                }
                i4 = i5;
            }
            if (measuredWidth2 + marginStart + marginEnd + i3 < size) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(((size - marginStart) - marginEnd) - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }
}
