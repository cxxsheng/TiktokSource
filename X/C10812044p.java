package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.TextUtilsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* renamed from: X.044p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C10812044p extends ViewGroup {
    public final List<List<View>> a;
    public final List<Integer> b;
    public final List<Integer> c;
    public final int d;
    public List<View> e;
    public final int f;
    public final int g;
    public int h;

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public void setMaxLine(int i) {
        this.h = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.flo.FlowLayout", "com_ss_android_ugc_aweme_commerce_sdk_widget_flow_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C10812044p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int iMax = 0;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 8) {
                if (i4 == childCount - 1) {
                    iMax = Math.max(i5, iMax);
                    i7 += i6;
                }
            } else {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i5 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                    iMax = Math.max(iMax, i5);
                    i3 = measuredWidth + this.g;
                    i7 += i6;
                    i8++;
                    int i9 = this.h;
                    if (i9 > 0 && i8 > i9) {
                        i6 = measuredHeight;
                        break;
                    }
                } else {
                    i3 = measuredWidth + this.g + i5;
                    measuredHeight = Math.max(i6, measuredHeight);
                }
                if (i4 == childCount - 1) {
                    iMax = Math.max(i3, iMax);
                    i7 += measuredHeight;
                    i6 = measuredHeight;
                } else {
                    i6 = measuredHeight;
                }
                i5 = i3;
            }
            i4++;
        }
        if (i6 > 0) {
            i7 += ((i7 / i6) - 1) * this.f;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i7 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public C10812044p(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408f0, R.attr.__res_0x7f040d5e, R.attr.__res_0x7f040d62, R.attr.__res_0x7f040d65, R.attr.__res_0x7f040d68});
        int i2 = typedArrayObtainStyledAttributes.getInt(1, -1);
        this.d = i2;
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.h = typedArrayObtainStyledAttributes.getInteger(2, 0);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (i2 == -1) {
                this.d = 1;
            } else {
                this.d = -1;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.b).clear();
        ((ArrayList) this.c).clear();
        this.e.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i5 = 1;
        int i6 = 1;
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth + i7 > (width - getPaddingLeft()) - getPaddingRight()) {
                    i6++;
                    int i9 = this.h;
                    if (i9 > 0 && i6 > i9) {
                        break;
                    }
                    ((ArrayList) this.b).add(Integer.valueOf(iMax));
                    ((ArrayList) this.a).add(this.e);
                    ((ArrayList) this.c).add(Integer.valueOf(i7));
                    this.e = new ArrayList();
                    iMax = measuredHeight;
                    i7 = 0;
                }
                i7 += measuredWidth + this.g;
                iMax = Math.max(iMax, measuredHeight);
                this.e.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        ((ArrayList) this.b).add(Integer.valueOf(iMax));
        ((ArrayList) this.c).add(Integer.valueOf(i7));
        ((ArrayList) this.a).add(this.e);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = ((ArrayList) this.a).size();
        int i10 = 0;
        while (i10 < size) {
            List<View> list = (List) ((ArrayList) this.a).get(i10);
            this.e = list;
            int size2 = list.size();
            int iIntValue = ((Integer) ((ArrayList) this.b).get(i10)).intValue() + this.f;
            int iIntValue2 = ((Integer) ((ArrayList) this.c).get(i10)).intValue();
            int i11 = this.d;
            if (i11 != -1) {
                if (i11 != 0) {
                    if (i11 == i5) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        Collections.reverse(this.e);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            for (int i12 = 0; i12 < size2; i12++) {
                View view = this.e.get(i12);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i13 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i14 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i13, i14, i13 + view.getMeasuredWidth(), view.getMeasuredHeight() + i14);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.g;
                }
            }
            paddingTop += iIntValue;
            i10++;
            i5 = 1;
        }
    }
}
