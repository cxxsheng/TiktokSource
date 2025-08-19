package androidx.appcompat.widget;

import X.AbstractC2232801CKl;
import X.C0XNL;
import X.C1CJC;
import X.C1CJJ;
import X.C1CK6;
import X.C1CKN;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class ActionBarContextView extends C1CKN {
    public CharSequence i;
    public CharSequence j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f5048m;
    public LinearLayout n;
    public TextView o;
    public TextView p;
    public final int q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5049t;

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public CharSequence getSubtitle() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // X.C1CKN
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // X.C1CKN
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public final void LJII() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.f5048m = null;
        this.c = null;
        this.d = null;
        View view = this.l;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.LIZIZ();
            C1CK6 c1ck6 = this.d.u;
            if (c1ck6 != null && c1ck6.LIZIZ()) {
                c1ck6.LJIIIZ.dismiss();
            }
        }
    }

    public final void LJI() {
        int i;
        if (this.n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d00a5, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.n = linearLayout;
            this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.sy);
            this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n, R.id.sx);
            if (this.q != 0) {
                this.o.setTextAppearance(getContext(), this.q);
            }
            if (this.r != 0) {
                this.p.setTextAppearance(getContext(), this.r);
            }
        }
        this.o.setText(this.i);
        this.p.setText(this.j);
        boolean z = !TextUtils.isEmpty(this.i);
        boolean z2 = !TextUtils.isEmpty(this.j);
        TextView textView = this.p;
        int i2 = 0;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        LinearLayout linearLayout2 = this.n;
        if (!z && !z2) {
            i2 = 8;
        }
        linearLayout2.setVisibility(i2);
        if (this.n.getParent() == null) {
            addView(this.n);
        }
    }

    @Override // X.C1CKN
    public void setContentHeight(int i) {
        this.e = i;
    }

    @Override // X.C1CKN, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.j = charSequence;
        LJI();
    }

    public void setTitle(CharSequence charSequence) {
        this.i = charSequence;
        LJI();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.s) {
            requestLayout();
        }
        this.s = z;
    }

    public void setCustomView(View view) {
        View view2 = this.f5048m;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        this.f5048m = view;
        if (view != null) {
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, linearLayout);
                this.n = null;
            }
            addView(view);
        }
        requestLayout();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.i);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Override // X.C1CKN, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(AbstractC2232801CKl abstractC2232801CKl) {
        View view = this.k;
        if (view == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), this.f5049t, this, false);
            this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        } else if (view.getParent() == null) {
            addView(this.k);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.c);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(abstractC2232801CKl, 10));
        C1CJJ c1cjjLIZJ = abstractC2232801CKl.LIZJ();
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.LIZIZ();
            C1CK6 c1ck6 = actionMenuPresenter.u;
            if (c1ck6 != null && c1ck6.LIZIZ()) {
                c1ck6.LJIIIZ.dismiss();
            }
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.d = actionMenuPresenter2;
        actionMenuPresenter2.f5052m = true;
        actionMenuPresenter2.n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c1cjjLIZJ.addMenuPresenter(this.d, this.b);
        ActionMenuPresenter actionMenuPresenter3 = this.d;
        C1CJC c1cjc = actionMenuPresenter3.h;
        if (c1cjc == null) {
            C1CJC c1cjc2 = (C1CJC) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(actionMenuPresenter3.d, actionMenuPresenter3.f, this, false);
            actionMenuPresenter3.h = c1cjc2;
            c1cjc2.initialize(actionMenuPresenter3.c);
            actionMenuPresenter3.updateMenuView(true);
        }
        C1CJC c1cjc3 = actionMenuPresenter3.h;
        if (c1cjc != c1cjc3) {
            ((ActionMenuView) c1cjc3).setPresenter(actionMenuPresenter3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) c1cjc3;
        this.c = actionMenuView;
        ViewCompat.setBackground(actionMenuView, null);
        addView(this.c, layoutParams);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.__res_0x7f0400fd);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f0403b9, R.attr.__res_0x7f040637, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde}, R.attr.__res_0x7f0400fd, 0);
        ViewCompat.setBackground(this, tintTypedArrayObtainStyledAttributes.getDrawable(0));
        this.q = tintTypedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.r = tintTypedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.e = tintTypedArrayObtainStyledAttributes.LIZIZ.getLayoutDimension(3, 0);
        this.f5049t = tintTypedArrayObtainStyledAttributes.getResourceId(2, R.layout.__res_0x7f0d0000);
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5 = 1073741824;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            if (View.MeasureSpec.getMode(i2) != 0) {
                int size = View.MeasureSpec.getSize(i);
                int size2 = this.e;
                if (size2 <= 0) {
                    size2 = View.MeasureSpec.getSize(i2);
                }
                int paddingTop = getPaddingTop() + getPaddingBottom();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int iMin = size2 - paddingTop;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
                View view = this.k;
                if (view != null) {
                    int iLIZJ = C1CKN.LIZJ(paddingLeft, iMakeMeasureSpec, view);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
                    paddingLeft = iLIZJ - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                }
                ActionMenuView actionMenuView = this.c;
                if (actionMenuView != null && actionMenuView.getParent() == this) {
                    paddingLeft = C1CKN.LIZJ(paddingLeft, iMakeMeasureSpec, this.c);
                }
                LinearLayout linearLayout = this.n;
                if (linearLayout != null && this.f5048m == null) {
                    if (this.s) {
                        this.n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                        int measuredWidth = this.n.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z = true;
                            paddingLeft -= measuredWidth;
                        } else {
                            z = false;
                        }
                        LinearLayout linearLayout2 = this.n;
                        if (z) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        linearLayout2.setVisibility(i4);
                    } else {
                        paddingLeft = C1CKN.LIZJ(paddingLeft, iMakeMeasureSpec, linearLayout);
                    }
                }
                View view2 = this.f5048m;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int i6 = layoutParams.width;
                    if (i6 != -2) {
                        i3 = 1073741824;
                        if (i6 >= 0) {
                            paddingLeft = Math.min(i6, paddingLeft);
                        }
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    int i7 = layoutParams.height;
                    if (i7 != -2) {
                        if (i7 >= 0) {
                            iMin = Math.min(i7, iMin);
                        }
                    } else {
                        i5 = Integer.MIN_VALUE;
                    }
                    this.f5048m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i3), View.MeasureSpec.makeMeasureSpec(iMin, i5));
                }
                if (this.e <= 0) {
                    int childCount = getChildCount();
                    int i8 = 0;
                    for (int i9 = 0; i9 < childCount; i9++) {
                        int measuredHeight = getChildAt(i9).getMeasuredHeight() + paddingTop;
                        if (measuredHeight > i8) {
                            i8 = measuredHeight;
                        }
                    }
                    setMeasuredDimension(size, i8);
                    return;
                }
                setMeasuredDimension(size, size2);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getSimpleName());
            sb.append(" can only be used with android:layout_height=\"wrap_content\"");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getSimpleName());
        sb2.append(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int paddingRight;
        int i5;
        int i6;
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        if (zIsLayoutRtl) {
            paddingLeft = (i3 - i) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
            if (zIsLayoutRtl) {
                int i7 = marginLayoutParams.rightMargin;
                i5 = marginLayoutParams.leftMargin;
                i6 = paddingLeft - i7;
            } else {
                int i8 = marginLayoutParams.leftMargin;
                i5 = marginLayoutParams.rightMargin;
                i6 = paddingLeft + i8;
            }
            int iLIZLLL = i6 + C1CKN.LIZLLL(this.k, zIsLayoutRtl, i6, paddingTop, paddingTop2);
            if (zIsLayoutRtl) {
                paddingLeft = iLIZLLL - i5;
            } else {
                paddingLeft = iLIZLLL + i5;
            }
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && this.f5048m == null && linearLayout.getVisibility() != 8) {
            paddingLeft += C1CKN.LIZLLL(this.n, zIsLayoutRtl, paddingLeft, paddingTop, paddingTop2);
        }
        View view2 = this.f5048m;
        if (view2 != null) {
            C1CKN.LIZLLL(view2, zIsLayoutRtl, paddingLeft, paddingTop, paddingTop2);
        }
        if (zIsLayoutRtl) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = (i3 - i) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            C1CKN.LIZLLL(actionMenuView, !zIsLayoutRtl, paddingRight, paddingTop, paddingTop2);
        }
    }
}
