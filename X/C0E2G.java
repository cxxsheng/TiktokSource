package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2G, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0E2G extends ViewGroup {
    public int a;
    public int b;
    public long c;
    public HashMap<View, C0E2Q> d;

    public final HashMap<View, C0E2Q> getChildViews() {
        return this.d;
    }

    public final int getMaxOffsetLeft() {
        return this.a;
    }

    public final int getMaxOffsetRight() {
        return this.b;
    }

    public final long getRollBackDuration() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0E2H();
    }

    public final boolean LIZ() throws Exception {
        if (C0E2I.LIZ(4, this.d) != null) {
            if (C0E2I.LIZ(0, this.d) == null) {
                return false;
            }
            return !r3.canScrollHorizontally(-1);
        }
        throw new Exception("Child type \"content\" must be defined!");
    }

    public final boolean LIZIZ() throws Exception {
        if (C0E2I.LIZ(4, this.d) != null) {
            if (C0E2I.LIZ(2, this.d) != null) {
                return !r2.canScrollHorizontally(1);
            }
            return false;
        }
        throw new Exception("Child type \"content\" must be defined!");
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Exception {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.BaseHorizontalPullLayout.LayoutParams");
            if (C0E2I.LIZ(Integer.valueOf(((C0E2H) layoutParams).LIZ), this.d) == null) {
                this.d.put(childAt, new C0E2Q(0));
            } else {
                throw new Exception("Each child type can only be defined once!");
            }
        }
    }

    public final void setMaxOffsetLeft(int i) {
        this.a = i;
    }

    public final void setMaxOffsetRight(int i) {
        this.b = i;
    }

    public final void setRollBackDuration(long j) {
        this.c = j;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0E2H(layoutParams);
    }

    public final void setChildViews(HashMap<View, C0E2Q> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.d = map;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && (layoutParams instanceof C0E2H)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0E2H(getContext(), attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.lis.w.horizontalpull.BaseHorizontalPullLayout", "com_bytedance_android_shopping_orderlist_list_widget_horizontalpull_BaseHorizontalPullLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0E2G(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        for (Map.Entry<View, C0E2Q> entry : this.d.entrySet()) {
            View key = entry.getKey();
            C0E2Q value = entry.getValue();
            measureChildWithMargins(key, i, 0, i2, 0);
            ViewGroup.LayoutParams layoutParams = key.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.BaseHorizontalPullLayout.LayoutParams");
            C0E2H c0e2h = (C0E2H) layoutParams;
            int i3 = c0e2h.LIZ;
            if (i3 == 0 || i3 == 2) {
                int measuredWidth = key.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0e2h).leftMargin + ((ViewGroup.MarginLayoutParams) c0e2h).rightMargin;
                value.LIZIZ = measuredWidth;
                int i4 = this.a;
                if (i4 < 0) {
                    i4 = measuredWidth;
                }
                this.a = i4;
                int i5 = this.b;
                if (i5 >= 0) {
                    measuredWidth = i5;
                }
                this.b = measuredWidth;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0E2G(Context context, AttributeSet attributeSet, int i) {
        DisplayMetrics displayMetrics;
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 200L;
        this.d = new HashMap<>(4);
        Resources resources = context.getResources();
        if (resources != null) {
            displayMetrics = resources.getDisplayMetrics();
        } else {
            displayMetrics = null;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, -1.0f, displayMetrics);
        Resources.Theme theme = context.getTheme();
        if (theme != null && (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408eb, R.attr.__res_0x7f0408ec}, i, 0)) != null) {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, iApplyDimension);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, iApplyDimension);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Exception {
        View viewLIZ = C0E2I.LIZ(4, this.d);
        if (viewLIZ != null) {
            int measuredWidth = viewLIZ.getMeasuredWidth();
            for (Map.Entry<View, C0E2Q> entry : this.d.entrySet()) {
                View key = entry.getKey();
                C0E2Q value = entry.getValue();
                ViewGroup.LayoutParams layoutParams = key.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.BaseHorizontalPullLayout.LayoutParams");
                C0E2H c0e2h = (C0E2H) layoutParams;
                int paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0e2h).leftMargin;
                int paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0e2h).topMargin;
                int measuredWidth2 = key.getMeasuredWidth() + paddingLeft;
                int measuredHeight = key.getMeasuredHeight() + paddingTop;
                int i5 = c0e2h.LIZ;
                if (i5 != 0) {
                    if (i5 == 2) {
                        paddingLeft += measuredWidth;
                        measuredWidth2 += measuredWidth;
                    }
                } else {
                    int i6 = value.LIZIZ;
                    paddingLeft -= i6;
                    measuredWidth2 -= i6;
                }
                value.LIZ = paddingLeft;
                value.LIZIZ = 0;
                key.layout(paddingLeft, paddingTop, measuredWidth2, measuredHeight);
            }
            return;
        }
        throw new Exception("EasyPullLayout must have and only have one layout_type \"content\"!");
    }
}
