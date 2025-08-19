package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.TextUtilsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.044r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C10814044r extends ViewGroup {
    public final List<List<View>> a;
    public final List<Integer> b;
    public final List<Integer> c;
    public final int d;
    public List<View> e;
    public final int f;
    public int g;
    public int h;

    public final int getMaxLine() {
        return this.h;
    }

    public final int getSpaceH() {
        return this.g;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public final void setMaxLine(int i) {
        this.h = i;
    }

    public final void setSpaceH(int i) {
        this.g = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return new ViewGroup.MarginLayoutParams(p);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new ViewGroup.MarginLayoutParams(getContext(), attrs);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.AdFlowLayout", "com_ss_android_ugc_aweme_commercialize_search_view_AdFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10814044r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i5 = 0;
        int i6 = 1;
        while (true) {
            if (i3 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 8) {
                if (i3 == childCount - 1) {
                    iMax2 = Math.max(i4, iMax2);
                    i5 += iMax;
                }
            } else {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i4 + measuredWidth > paddingLeft) {
                    iMax2 = Math.max(iMax2, i4);
                    int i7 = measuredWidth + this.g;
                    i5 += iMax;
                    i6++;
                    int i8 = this.h;
                    if (1 <= i8 && i8 < i6) {
                        iMax = measuredHeight;
                        break;
                    } else {
                        i4 = i7;
                        iMax = measuredHeight;
                    }
                } else {
                    i4 += measuredWidth + this.g;
                    iMax = Math.max(iMax, measuredHeight);
                }
                if (i3 == childCount - 1) {
                    iMax2 = Math.max(i4, iMax2);
                    i5 += iMax;
                }
            }
            i3++;
        }
        if (iMax > 0) {
            i5 += ((i5 / iMax) - 1) * this.f;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax2 + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i5 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10814044r(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = -1;
        this.e = new ArrayList();
        this.f = 5;
        this.g = 10;
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            this.d = 1;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ((ArrayList) this.a).clear();
        ((ArrayList) this.b).clear();
        ((ArrayList) this.c).clear();
        this.e.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i6 = 1;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        int iMax = 0;
        while (true) {
            i5 = 8;
            if (i8 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth + i9 > (width - getPaddingLeft()) - getPaddingRight()) {
                    i7++;
                    int i10 = this.h;
                    if (1 <= i10 && i10 < i7) {
                        break;
                    }
                    ((ArrayList) this.b).add(Integer.valueOf(iMax));
                    ((ArrayList) this.a).add(this.e);
                    ((ArrayList) this.c).add(Integer.valueOf(i9));
                    this.e = new ArrayList();
                    iMax = measuredHeight;
                    i9 = 0;
                }
                i9 += measuredWidth + this.g;
                iMax = Math.max(iMax, measuredHeight);
                List<View> list = this.e;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                list.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
            i8++;
        }
        ((ArrayList) this.b).add(Integer.valueOf(iMax));
        ((ArrayList) this.c).add(Integer.valueOf(i9));
        ((ArrayList) this.a).add(this.e);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = ((ArrayList) this.a).size();
        int i11 = 0;
        while (i11 < size) {
            List<View> list2 = (List) ((ArrayList) this.a).get(i11);
            this.e = list2;
            int size2 = list2.size();
            int iIntValue = ((Number) ((ArrayList) this.b).get(i11)).intValue() + this.f;
            int iIntValue2 = ((Number) ((ArrayList) this.c).get(i11)).intValue();
            int i12 = this.d;
            if (i12 != -1) {
                if (i12 != 0) {
                    if (i12 == i6) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        CollectionsKt___CollectionsJvmKt.reverse(this.e);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            int i13 = 0;
            while (i13 < size2) {
                View view = this.e.get(i13);
                if (view.getVisibility() != i5) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i14 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i15 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i14, i15, i14 + view.getMeasuredWidth(), view.getMeasuredHeight() + i15);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.g;
                }
                i13++;
                i5 = 8;
            }
            paddingTop += iIntValue;
            i11++;
            i6 = 1;
        }
    }
}
