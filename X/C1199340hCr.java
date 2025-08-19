package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchUIOptExperiment;
import defpackage.v2;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0hCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199340hCr extends LinearLayout {
    public C1199350hCs a;
    public float b;
    public boolean c;
    public int d;
    public SparseArray<Integer> e;

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return (i - i2) - 1;
    }

    public final boolean getEnableRoundHeader() {
        return this.c;
    }

    private final C04GB getHeaderRoundHelper() {
        return new C04GB(this.b, this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new C1194030h4I(-1);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1194030h4I(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.a != null && (getParent() instanceof AppBarLayout)) {
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout");
            ((AppBarLayout) parent).removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.a);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hCs] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AppBarLayout appBarLayout;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if ((parent instanceof AppBarLayout) && (appBarLayout = (AppBarLayout) parent) != null) {
            ViewCompat.setFitsSystemWindows(this, ViewCompat.getFitsSystemWindows(appBarLayout));
            if (this.a == null) {
                this.a = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0hCs
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                        C1194030h4I c1194030h4I;
                        int iIntValue;
                        C1199560hDD c1199560hDD;
                        C1194030h4I c1194030h4I2;
                        Integer num;
                        IntRange intRangeUntil = RangesKt___RangesKt.until(0, this.a.getChildCount());
                        C1199340hCr c1199340hCr = this.a;
                        Iterator<Integer> it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            int iNextInt = ((IntIterator) it).nextInt();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1199340hCr, iNextInt);
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                            if ((layoutParams instanceof C1194030h4I) && (c1194030h4I = (C1194030h4I) layoutParams) != null && c1194030h4I.LIZ) {
                                SparseArray<Integer> sparseArray = c1199340hCr.e;
                                if (sparseArray != null && (num = sparseArray.get(iNextInt)) != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                int measuredHeight = iIntValue - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                                if (measuredHeight >= 0) {
                                    int top = (-i) - c1199340hCr.getTop();
                                    int measuredHeight2 = 0;
                                    for (int i2 = iNextInt - 1; -1 < i2; i2--) {
                                        ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1199340hCr, i2).getLayoutParams();
                                        if ((layoutParams2 instanceof C1194030h4I) && (c1194030h4I2 = (C1194030h4I) layoutParams2) != null && !c1194030h4I2.LIZ) {
                                            measuredHeight2 += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1199340hCr, i2).getMeasuredHeight();
                                        }
                                    }
                                    if (top > measuredHeight2) {
                                        measuredHeight = (measuredHeight + top) - measuredHeight2;
                                    }
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id._4pj_res_0x7f0ac71a);
                                    if (!(tag instanceof C1199560hDD) || (c1199560hDD = (C1199560hDD) tag) == null) {
                                        c1199560hDD = new C1199560hDD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(R.id._4pj_res_0x7f0ac71a, c1199560hDD);
                                    }
                                    if (c1199560hDD.LIZIZ != measuredHeight) {
                                        c1199560hDD.LIZIZ = measuredHeight;
                                        View view = c1199560hDD.LIZ;
                                        ViewCompat.offsetTopAndBottom(view, measuredHeight - view.getTop());
                                        View view2 = c1199560hDD.LIZ;
                                        ViewCompat.offsetLeftAndRight(view2, -view2.getLeft());
                                        KeyEvent.Callback callback = c1199560hDD.LIZ;
                                        if (callback instanceof InterfaceC1199620hDJ) {
                                            ((InterfaceC1199620hDJ) callback).LIZ(measuredHeight);
                                        }
                                    }
                                }
                            }
                        }
                        this.a.invalidate();
                    }
                };
            }
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.a);
            ViewCompat.requestApplyInsets(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1194030h4I;
    }

    public final void setEnableRoundHeader(boolean z) {
        this.c = z;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1194030h4I(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1194030h4I(getContext(), attributeSet);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C04GB headerRoundHelper;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c && (headerRoundHelper = getHeaderRoundHelper()) != null) {
            headerRoundHelper.LIZ(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1194030h4I(getContext(), attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1199340hCr(Context ctx) {
        float f;
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = getContext();
        if (PhotoSearchUIOptExperiment.LIZ()) {
            f = 20.0f;
        } else {
            f = 16.0f;
        }
        this.b = UIUtils.dip2Px(context, f);
        setChildrenDrawingOrderEnabled(true);
        setOrientation(1);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1194030h4I(layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.AppBarPinLinearLayout", "com_ss_android_ugc_aweme_search_vision_widget_AppBarPinLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C1194030h4I c1194030h4I;
        super.onMeasure(i, i2);
        this.d = 0;
        this.e = new SparseArray<>(getChildCount());
        Iterator<Integer> it = RangesKt___RangesKt.until(0, getChildCount()).iterator();
        int measuredHeight = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            int measuredHeight2 = this.d + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, iNextInt).getMeasuredHeight();
            this.d = measuredHeight2;
            SparseArray<Integer> sparseArray = this.e;
            if (sparseArray != null) {
                sparseArray.put(iNextInt, Integer.valueOf(measuredHeight2));
            }
            ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, iNextInt).getLayoutParams();
            if ((layoutParams instanceof C1194030h4I) && (c1194030h4I = (C1194030h4I) layoutParams) != null && c1194030h4I.LIZ) {
                measuredHeight += GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, iNextInt).getMeasuredHeight();
            }
        }
        setMinimumHeight(measuredHeight);
    }
}
