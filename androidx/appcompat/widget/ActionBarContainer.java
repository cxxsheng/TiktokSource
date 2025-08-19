package androidx.appcompat.widget;

import X.C0XNL;
import X.C834900WiL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;

/* loaded from: classes14.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean a;
    public C834900WiL b;
    public View c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public final boolean h;
    public boolean i;
    public final int j;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public View getTabContainer() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.action_bar);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ti);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful()) {
            this.e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f.setState(getDrawableState());
        }
        Drawable drawable3 = this.g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.g.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public void setTransitioning(boolean z) {
        int i;
        this.a = z;
        if (z) {
            i = 393216;
        } else {
            i = 262144;
        }
        setDescendantFocusability(i);
    }

    public static int LIZ(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public void setTabContainer(C834900WiL c834900WiL) {
        C834900WiL c834900WiL2 = this.b;
        if (c834900WiL2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, c834900WiL2);
        }
        this.b = c834900WiL;
        if (c834900WiL != null) {
            addView(c834900WiL);
            ViewGroup.LayoutParams layoutParams = c834900WiL.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c834900WiL.setAllowCollapse(false);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.g;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.a && !super.onInterceptTouchEvent(motionEvent)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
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

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e || this.h) {
            if (drawable != this.f || !this.i) {
                if ((drawable != this.g || !this.h) && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.e);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.c;
            if (view != null) {
                this.e.setBounds(view.getLeft(), this.c.getTop(), this.c.getRight(), this.c.getBottom());
            }
        }
        boolean z = true;
        if (!this.h ? this.e != null || this.f != null : this.g != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.g);
        }
        this.g = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.h && (drawable2 = this.g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.h ? !(this.e != null || this.f != null) : this.g == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        boolean z;
        Drawable drawable2;
        Drawable drawable3 = this.f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.i && (drawable2 = this.f) != null) {
                drawable2.setBounds(this.b.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom());
            }
        }
        if (!this.h ? !(this.e != null || this.f != null) : this.g == null) {
            z = true;
        } else {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.setBackground(this, new Drawable(this) { // from class: X.0Ws7
            public final ActionBarContainer LIZ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }

            {
                this.LIZ = this;
            }

            @Override // android.graphics.drawable.Drawable
            public final void getOutline(Outline outline) {
                ActionBarContainer actionBarContainer = this.LIZ;
                if (actionBarContainer.h) {
                    Drawable drawable = actionBarContainer.g;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                        return;
                    }
                    return;
                }
                Drawable drawable2 = actionBarContainer.e;
                if (drawable2 == null) {
                    return;
                }
                drawable2.getOutline(outline);
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                ActionBarContainer actionBarContainer = this.LIZ;
                if (actionBarContainer.h) {
                    Drawable drawable = actionBarContainer.g;
                    if (drawable != null) {
                        drawable.draw(canvas);
                        return;
                    }
                    return;
                }
                Drawable drawable2 = actionBarContainer.e;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
                ActionBarContainer actionBarContainer2 = this.LIZ;
                Drawable drawable3 = actionBarContainer2.f;
                if (drawable3 == null || !actionBarContainer2.i) {
                    return;
                }
                drawable3.draw(canvas);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400c8, R.attr.__res_0x7f04017b, R.attr.__res_0x7f04017c, R.attr.__res_0x7f0403f8, R.attr.contentInsetEnd, R.attr.__res_0x7f04042b, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.__res_0x7f04042f, R.attr.__res_0x7f0404a3, R.attr.elevation, R.attr.__res_0x7f0404fc, R.attr.__res_0x7f040637, R.attr.__res_0x7f040645, R.attr.__res_0x7f040660, R.attr.__res_0x7f040661, R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406fe, R.attr.__res_0x7f040786, R.attr.__res_0x7f040890, R.attr.__res_0x7f04092d, R.attr.__res_0x7f040a05, R.attr.__res_0x7f040a3a, R.attr.__res_0x7f040a3b, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d24, R.attr.__res_0x7f040d27, R.attr.__res_0x7f040dde});
        boolean z = false;
        this.e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.ytu) {
            this.h = true;
            this.g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.h ? !(this.e != null || this.f != null) : this.g == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int i3;
        if (this.c == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.j) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        C834900WiL c834900WiL = this.b;
        if (c834900WiL != null && c834900WiL.getVisibility() != 8 && mode != 1073741824) {
            View view = this.c;
            int iLIZ = 0;
            if (view != null && view.getVisibility() != 8 && view.getMeasuredHeight() != 0) {
                iLIZ = LIZ(this.c);
            } else {
                View view2 = this.d;
                if (view2 != null && view2.getVisibility() != 8 && view2.getMeasuredHeight() != 0) {
                    iLIZ = LIZ(this.d);
                }
            }
            if (mode == Integer.MIN_VALUE) {
                size = View.MeasureSpec.getSize(i2);
            } else {
                size = UserPublishActiveness.INVALID_VALUE;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(iLIZ + LIZ(this.b), size));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            super.onLayout(r8, r9, r10, r11, r12)
            X.0WiL r6 = r7.b
            r1 = 8
            r3 = 0
            if (r6 == 0) goto Lbc
            int r0 = r6.getVisibility()
            if (r0 == r1) goto Lbc
            r5 = 1
        L11:
            int r0 = r6.getVisibility()
            if (r0 == r1) goto L2e
            int r4 = r7.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r6.getMeasuredHeight()
            int r1 = r4 - r0
            int r0 = r2.bottomMargin
            int r1 = r1 - r0
            int r4 = r4 - r0
            r6.layout(r9, r1, r11, r4)
        L2e:
            boolean r0 = r7.h
            if (r0 == 0) goto L45
            android.graphics.drawable.Drawable r2 = r7.g
            if (r2 == 0) goto L44
            int r1 = r7.getMeasuredWidth()
            int r0 = r7.getMeasuredHeight()
            r2.setBounds(r3, r3, r1, r0)
        L41:
            r7.invalidate()
        L44:
            return
        L45:
            android.graphics.drawable.Drawable r0 = r7.e
            if (r0 == 0) goto L6f
            android.view.View r0 = r7.c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L8b
            android.graphics.drawable.Drawable r4 = r7.e
            android.view.View r0 = r7.c
            int r3 = r0.getLeft()
            android.view.View r0 = r7.c
            int r2 = r0.getTop()
            android.view.View r0 = r7.c
            int r1 = r0.getRight()
            android.view.View r0 = r7.c
            int r0 = r0.getBottom()
            r4.setBounds(r3, r2, r1, r0)
        L6e:
            r3 = 1
        L6f:
            r7.i = r5
            if (r5 == 0) goto Lb9
            android.graphics.drawable.Drawable r4 = r7.f
            if (r4 == 0) goto Lb9
            int r3 = r6.getLeft()
            int r2 = r6.getTop()
            int r1 = r6.getRight()
            int r0 = r6.getBottom()
            r4.setBounds(r3, r2, r1, r0)
            goto L41
        L8b:
            android.view.View r0 = r7.d
            if (r0 == 0) goto Lb3
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lb3
            android.graphics.drawable.Drawable r4 = r7.e
            android.view.View r0 = r7.d
            int r3 = r0.getLeft()
            android.view.View r0 = r7.d
            int r2 = r0.getTop()
            android.view.View r0 = r7.d
            int r1 = r0.getRight()
            android.view.View r0 = r7.d
            int r0 = r0.getBottom()
            r4.setBounds(r3, r2, r1, r0)
            goto L6e
        Lb3:
            android.graphics.drawable.Drawable r0 = r7.e
            r0.setBounds(r3, r3, r3, r3)
            goto L6e
        Lb9:
            if (r3 == 0) goto L44
            goto L41
        Lbc:
            r5 = 0
            if (r6 == 0) goto L2e
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onLayout(boolean, int, int, int, int):void");
    }
}
