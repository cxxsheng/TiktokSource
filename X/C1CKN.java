package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CKN, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CKN extends ViewGroup {
    public final C1CKO a;
    public final Context b;
    public ActionMenuView c;
    public ActionMenuPresenter d;
    public int e;
    public ViewPropertyAnimatorCompat f;
    public boolean g;
    public boolean h;

    public int getContentHeight() {
        return this.e;
    }

    public int getAnimatedVisibility() {
        if (this.f != null) {
            return this.a.LIZIZ;
        }
        return getVisibility();
    }

    public void setContentHeight(int i) {
        this.e = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.cancel();
            }
            super.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onHoverEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r4 = r6.getActionMasked()
            r3 = 0
            r2 = 9
            if (r4 != r2) goto Lb
            r5.h = r3
        Lb:
            boolean r0 = r5.h
            r1 = 1
            if (r0 != 0) goto L1b
            boolean r0 = super.onHoverEvent(r6)
            if (r4 != r2) goto L1b
            if (r0 != 0) goto L1a
            r5.h = r1
        L1a:
            return r1
        L1b:
            r0 = 10
            if (r4 == r0) goto L22
            r0 = 3
            if (r4 != r0) goto L1a
        L22:
            r5.h = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CKN.onHoverEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r3 = r5.getActionMasked()
            r2 = 0
            if (r3 != 0) goto L9
            r4.g = r2
        L9:
            boolean r0 = r4.g
            r1 = 1
            if (r0 != 0) goto L1d
            boolean r0 = super.onTouchEvent(r5)
            if (r3 != 0) goto L1d
            if (r0 != 0) goto L18
            r4.g = r1
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto L37
            goto L25
        L1d:
            if (r3 == r1) goto L22
            r0 = 3
            if (r3 != r0) goto L18
        L22:
            r4.g = r2
            goto L18
        L25:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L36
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L36
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L36
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L36
            defpackage.v2.LIZJ(r1, r5, r4)     // Catch: java.lang.Exception -> L36
        L36:
            return r1
        L37:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CKN.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f04017c, R.attr.__res_0x7f0403f8, R.attr.contentInsetEnd, R.attr.__res_0x7f04042b, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.__res_0x7f04042f, R.attr.__res_0x7f0404a3, R.attr.elevation, R.attr.__res_0x7f0404fc, R.attr.__res_0x7f040637, R.attr.__res_0x7f040645, R.attr.__res_0x7f040660, R.attr.__res_0x7f040661, R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406fe, R.attr.__res_0x7f040786, R.attr.__res_0x7f040890, R.attr.__res_0x7f04092d, R.attr.__res_0x7f040a05, R.attr.__res_0x7f040a3a, R.attr.__res_0x7f040a3b, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d24, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde}, R.attr.__res_0x7f0400ea, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.q = new C1CKF(actionMenuPresenter.b).LIZ();
            C1CJJ c1cjj = actionMenuPresenter.c;
            if (c1cjj != null) {
                c1cjj.onItemsChanged(true);
            }
        }
    }

    public C1CKN(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final ViewPropertyAnimatorCompat LJ(int i, long j) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.cancel();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(this);
            viewPropertyAnimatorCompatAnimate.alpha(1.0f);
            viewPropertyAnimatorCompatAnimate.setDuration(j);
            C1CKO c1cko = this.a;
            c1cko.LIZJ.f = viewPropertyAnimatorCompatAnimate;
            c1cko.LIZIZ = i;
            viewPropertyAnimatorCompatAnimate.setListener(c1cko);
            return viewPropertyAnimatorCompatAnimate;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate2 = ViewCompat.animate(this);
        viewPropertyAnimatorCompatAnimate2.alpha(0.0f);
        viewPropertyAnimatorCompatAnimate2.setDuration(j);
        C1CKO c1cko2 = this.a;
        c1cko2.LIZJ.f = viewPropertyAnimatorCompatAnimate2;
        c1cko2.LIZIZ = i;
        viewPropertyAnimatorCompatAnimate2.setListener(c1cko2);
        return viewPropertyAnimatorCompatAnimate2;
    }

    public static int LIZJ(int i, int i2, View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public C1CKN(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new C1CKO(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.__res_0x7f0400e8, typedValue, true) && typedValue.resourceId != 0) {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.b = context;
        }
    }

    public static int LIZLLL(View view, boolean z, int i, int i2, int i3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
            return -measuredWidth;
        }
        view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        return measuredWidth;
    }
}
