package X;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.text.AllCapsTransformationMethod;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.core.widget.TextViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C840010Wqa extends CompoundButton {
    public static final C840020Wqb R;
    public static final int[] S;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final TextPaint G;
    public ColorStateList H;
    public Layout I;

    /* renamed from: J, reason: collision with root package name */
    public Layout f2394J;
    public AllCapsTransformationMethod K;
    public ObjectAnimator L;
    public final Rect M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f2395O;
    public boolean P;
    public float Q;
    public Drawable a;
    public ColorStateList b;
    public PorterDuff.Mode c;
    public boolean d;
    public boolean e;
    public Drawable f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2396m;
    public boolean n;
    public CharSequence o;
    public CharSequence p;
    public boolean q;
    public int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public float f2397t;
    public float u;
    public final VelocityTracker v;
    public final int w;
    public float x;
    public int y;
    public int z;

    public final boolean getAutoCheck() {
        return this.P;
    }

    public final ObjectAnimator getMPositionAnimator() {
        return this.L;
    }

    public final float getMThumbPosition() {
        return this.x;
    }

    public final boolean getShowText() {
        return this.q;
    }

    public final boolean getSplitTrack() {
        return this.n;
    }

    public final int getSwitchMinWidth() {
        return this.l;
    }

    public final int getSwitchPadding() {
        return this.f2396m;
    }

    public final CharSequence getTextOff() {
        return this.p;
    }

    public final CharSequence getTextOn() {
        return this.o;
    }

    public final int getThumbConstraintLeft() {
        return this.N;
    }

    public final int getThumbConstraintRight() {
        return this.f2395O;
    }

    public final Drawable getThumbDrawable() {
        return this.a;
    }

    public final int getThumbTextPadding() {
        return this.k;
    }

    public final ColorStateList getThumbTintList() {
        return this.b;
    }

    public final PorterDuff.Mode getThumbTintMode() {
        return this.c;
    }

    public final Drawable getTrackDrawable() {
        return this.f;
    }

    public final ColorStateList getTrackTintList() {
        return this.g;
    }

    public final PorterDuff.Mode getTrackTintMode() {
        return this.h;
    }

    private final boolean getTargetCheckedState() {
        if (this.Q > 0.5f) {
            return true;
        }
        return false;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        if (this.P) {
            setChecked(!isChecked());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Wqb] */
    static {
        final Class cls = Float.TYPE;
        R = new Property<C840010Wqa, Float>(cls) { // from class: X.0Wqb
            @Override // android.util.Property
            public final Float get(C840010Wqa c840010Wqa) {
                C840010Wqa object = c840010Wqa;
                Intrinsics.checkNotNullParameter(object, "object");
                return Float.valueOf(object.getMThumbPosition());
            }

            @Override // android.util.Property
            public final void set(C840010Wqa c840010Wqa, Float f) {
                C840010Wqa object = c840010Wqa;
                float fFloatValue = f.floatValue();
                Intrinsics.checkNotNullParameter(object, "object");
                object.setThumbPosition(fFloatValue);
            }
        };
        S = new int[]{R.attr.state_checked};
    }

    private final int getThumbOffset() {
        float f;
        if (ViewUtils.isLayoutRtl(this)) {
            f = 1 - this.x;
        } else {
            f = this.x;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!ViewUtils.isLayoutRtl(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.y;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.f2396m;
        }
        return compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (ViewUtils.isLayoutRtl(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.y;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f2396m;
        }
        return compoundPaddingRight;
    }

    private final int getThumbScrollRange() {
        Rect rectLIZIZ;
        Drawable drawable = this.f;
        if (drawable != null) {
            Rect rect = this.M;
            Intrinsics.checkNotNull(drawable);
            drawable.getPadding(rect);
            Drawable drawable2 = this.a;
            if (drawable2 != null) {
                rectLIZIZ = C0XNE.LIZIZ(drawable2);
                Intrinsics.checkNotNull(rectLIZIZ);
            } else {
                rectLIZIZ = C0XNE.LIZ;
                Intrinsics.checkNotNull(rectLIZIZ);
            }
            return ((((((this.y - this.A) - rect.left) - rect.right) - rectLIZIZ.left) - rectLIZIZ.right) - this.f2395O) - this.N;
        }
        return 0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.a;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            if (objectAnimator.isStarted()) {
                ObjectAnimator objectAnimator2 = this.L;
                Intrinsics.checkNotNull(objectAnimator2);
                objectAnimator2.end();
                this.L = null;
            }
        }
    }

    public final void LIZ() {
        Drawable drawable = this.a;
        if (drawable != null) {
            if (this.d || this.e) {
                Intrinsics.checkNotNull(drawable);
                Drawable drawableMutate = drawable.mutate();
                this.a = drawableMutate;
                if (this.d) {
                    Intrinsics.checkNotNull(drawableMutate);
                    DrawableCompat.setTintList(drawableMutate, this.b);
                }
                if (this.e) {
                    Drawable drawable2 = this.a;
                    Intrinsics.checkNotNull(drawable2);
                    PorterDuff.Mode mode = this.c;
                    Intrinsics.checkNotNull(mode);
                    DrawableCompat.setTintMode(drawable2, mode);
                }
                Drawable drawable3 = this.a;
                Intrinsics.checkNotNull(drawable3);
                if (drawable3.isStateful()) {
                    Drawable drawable4 = this.a;
                    Intrinsics.checkNotNull(drawable4);
                    drawable4.setState(getDrawableState());
                }
            }
        }
    }

    public final void LIZIZ() {
        Drawable drawable = this.f;
        if (drawable != null) {
            if (this.i || this.j) {
                Intrinsics.checkNotNull(drawable);
                Drawable drawableMutate = drawable.mutate();
                this.f = drawableMutate;
                if (this.i) {
                    Intrinsics.checkNotNull(drawableMutate);
                    DrawableCompat.setTintList(drawableMutate, this.g);
                }
                if (this.j) {
                    Drawable drawable2 = this.f;
                    Intrinsics.checkNotNull(drawable2);
                    PorterDuff.Mode mode = this.h;
                    Intrinsics.checkNotNull(mode);
                    DrawableCompat.setTintMode(drawable2, mode);
                }
                Drawable drawable3 = this.f;
                Intrinsics.checkNotNull(drawable3);
                if (drawable3.isStateful()) {
                    Drawable drawable4 = this.f;
                    Intrinsics.checkNotNull(drawable4);
                    drawable4.setState(getDrawableState());
                }
            }
        }
    }

    public final void setAutoCheck(boolean z) {
        this.P = z;
    }

    public final void setMPositionAnimator(ObjectAnimator objectAnimator) {
        this.L = objectAnimator;
    }

    public final void setMThumbPosition(float f) {
        this.x = f;
    }

    public final void setThumbConstraintLeft(int i) {
        this.N = i;
    }

    public final void setThumbConstraintRight(int i) {
        this.f2395O = i;
    }

    public final void setSplitTrack(boolean z) {
        this.n = z;
        invalidate();
    }

    public final void setSwitchMinWidth(int i) {
        this.l = i;
        requestLayout();
    }

    public final void setSwitchPadding(int i) {
        this.f2396m = i;
        requestLayout();
    }

    public final void setTextOff(CharSequence charSequence) {
        this.p = charSequence;
        requestLayout();
    }

    public final void setTextOn(CharSequence charSequence) {
        this.o = charSequence;
        requestLayout();
    }

    public final void setThumbPosition(float f) {
        this.x = f;
        invalidate();
    }

    public final void setThumbTextPadding(int i) {
        this.k = i;
        requestLayout();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onInitializeAccessibilityEvent(event);
        event.setClassName("android.widget.Switch");
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionModeCallback) {
        Intrinsics.checkNotNullParameter(actionModeCallback, "actionModeCallback");
        super.setCustomSelectionActionModeCallback(TextViewCompat.wrapCustomSelectionActionModeCallback(this, actionModeCallback));
    }

    public final void setShowText(boolean z) {
        if (this.q != z) {
            this.q = z;
            requestLayout();
        }
    }

    public final void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.getDrawable(getContext(), i));
    }

    public final void setThumbTintList(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        LIZ();
    }

    public final void setThumbTintMode(PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        LIZ();
    }

    public final void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.getDrawable(getContext(), i));
    }

    public final void setTrackTintList(ColorStateList colorStateList) {
        this.g = colorStateList;
        this.i = true;
        LIZIZ();
    }

    public final void setTrackTintMode(PorterDuff.Mode mode) {
        this.h = mode;
        this.j = true;
        LIZIZ();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent event) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(event);
        if (isChecked()) {
            charSequence = this.o;
        } else {
            charSequence = this.p;
        }
        if (charSequence != null) {
            event.getText().add(charSequence);
        }
    }

    public final void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            drawable2.setCallback(null);
        }
        this.a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public final void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            drawable2.setCallback(null);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && who != this.a && who != this.f) {
            return false;
        }
        return true;
    }

    public final Layout LIZJ(CharSequence charSequence) {
        int iCeil;
        CharSequence transformation = charSequence;
        if (transformation == null) {
            return null;
        }
        AllCapsTransformationMethod allCapsTransformationMethod = this.K;
        if (allCapsTransformationMethod != null) {
            Intrinsics.checkNotNull(allCapsTransformationMethod);
            transformation = allCapsTransformationMethod.getTransformation(transformation, this);
        }
        TextPaint textPaint = this.G;
        if (transformation != null) {
            iCeil = (int) Math.ceil(Layout.getDesiredWidth(transformation, textPaint));
        } else {
            iCeil = 0;
        }
        return new StaticLayout(transformation, textPaint, iCeil, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName("android.widget.Switch");
        if (isChecked()) {
            charSequence = this.o;
        } else {
            charSequence = this.p;
        }
        if (!TextUtils.isEmpty(charSequence)) {
            CharSequence text = info.getText();
            if (TextUtils.isEmpty(text)) {
                info.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            info.setText(sb);
        }
    }

    public final void setSwitchTypeface(Typeface typeface) {
        if ((this.G.getTypeface() != null && !Intrinsics.areEqual(this.G.getTypeface(), typeface)) || (this.G.getTypeface() == null && typeface != null)) {
            this.G.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        float f = 1.0f;
        if (getWindowToken() != null && ViewCompat.isLaidOut(this)) {
            if (!zIsChecked) {
                f = 0.0f;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, R, f);
            this.L = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(260L);
            }
            ObjectAnimator objectAnimator = this.L;
            if (objectAnimator != null) {
                objectAnimator.setAutoCancel(true);
            }
            ObjectAnimator objectAnimator2 = this.L;
            if (objectAnimator2 != null) {
                objectAnimator2.setInterpolator(PathInterpolatorCompat.create(0.46f, 0.81f));
            }
            ObjectAnimator objectAnimator3 = this.L;
            if (objectAnimator3 != null) {
                objectAnimator3.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator4 = this.L;
        if (objectAnimator4 != null) {
            Intrinsics.checkNotNull(objectAnimator4);
            objectAnimator4.cancel();
        }
        if (!zIsChecked) {
            f = 0.0f;
        }
        setThumbPosition(f);
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Rect rectLIZIZ;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(c, "c");
        Rect rect = this.M;
        int i3 = this.C;
        int i4 = this.D;
        int i5 = this.E;
        int i6 = this.F;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.a;
        if (drawable != null) {
            rectLIZIZ = C0XNE.LIZIZ(drawable);
        } else {
            rectLIZIZ = C0XNE.LIZ;
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectLIZIZ != null) {
                int i8 = rectLIZIZ.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectLIZIZ.top;
                int i10 = rect.top;
                if (i9 > i10) {
                    i = (i9 - i10) + i4;
                } else {
                    i = i4;
                }
                int i11 = rectLIZIZ.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectLIZIZ.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                Drawable drawable3 = this.f;
                Intrinsics.checkNotNull(drawable3);
                drawable3.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            Drawable drawable32 = this.f;
            Intrinsics.checkNotNull(drawable32);
            drawable32.setBounds(i3, i, i5, i2);
        }
        Drawable drawable4 = this.a;
        if (drawable4 != null) {
            Intrinsics.checkNotNull(drawable4);
            drawable4.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = this.N;
            int i17 = i15 + i16;
            int i18 = thumbOffset + this.A + rect.right + i16;
            int i19 = ((i6 - i4) - this.B) / 2;
            Drawable drawable5 = this.a;
            Intrinsics.checkNotNull(drawable5);
            drawable5.setBounds(i17, i19, i18, this.B + i19);
            Drawable background = getBackground();
            if (background != null) {
                DrawableCompat.setHotspotBounds(background, i17, i4, i18, i6);
            }
        }
        super.draw(c);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        int width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Rect rect = this.M;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.D;
        int i2 = this.F;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.a;
        if (drawable != null) {
            if (this.n && drawable2 != null) {
                Rect rectLIZIZ = C0XNE.LIZIZ(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectLIZIZ.left;
                rect.right -= rectLIZIZ.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            } else {
                drawable.draw(canvas);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            layout = this.I;
        } else {
            layout = this.f2394J;
        }
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.H;
            if (colorStateList != null) {
                TextPaint textPaint = this.G;
                Intrinsics.checkNotNull(colorStateList);
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.G.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0182  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C840010Wqa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public C840010Wqa(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d2e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.a;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            DrawableCompat.setHotspot(drawable, f, f2);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            DrawableCompat.setHotspot(drawable2, f, f2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int width;
        int width2;
        if (this.q) {
            if (this.I == null) {
                this.I = LIZJ(this.o);
            }
            if (this.f2394J == null) {
                this.f2394J = LIZJ(this.p);
            }
        }
        Rect rect = this.M;
        Drawable drawable = this.a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            drawable.getPadding(rect);
            Drawable drawable2 = this.a;
            Intrinsics.checkNotNull(drawable2);
            intrinsicWidth = (drawable2.getIntrinsicWidth() - rect.left) - rect.right;
            Drawable drawable3 = this.a;
            Intrinsics.checkNotNull(drawable3);
            intrinsicHeight = drawable3.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.q) {
            Layout layout = this.I;
            if (layout != null) {
                width = layout.getWidth();
            } else {
                width = 0;
            }
            Layout layout2 = this.f2394J;
            if (layout2 != null) {
                width2 = layout2.getWidth();
            } else {
                width2 = 0;
            }
            iMax = Math.max(width, width2) + (this.k * 2);
        } else {
            iMax = 0;
        }
        this.A = Math.max(iMax, intrinsicWidth);
        this.B = intrinsicHeight;
        Drawable drawable4 = this.f;
        if (drawable4 != null) {
            Intrinsics.checkNotNull(drawable4);
            drawable4.getPadding(rect);
            Drawable drawable5 = this.f;
            Intrinsics.checkNotNull(drawable5);
            intrinsicHeight2 = drawable5.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable6 = this.a;
        if (drawable6 != null) {
            Rect rectLIZIZ = C0XNE.LIZIZ(drawable6);
            iMax2 = Math.max(iMax2, rectLIZIZ.left);
            iMax3 = Math.max(iMax3, rectLIZIZ.right);
        }
        int iMax4 = Math.max(this.l, (this.A * 2) + iMax2 + iMax3);
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.y = iMax4;
        this.z = iMax5;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    public C840010Wqa(Context context, AttributeSet attributeSet, int i) {
        ViewConfiguration viewConfiguration;
        Typeface typeface;
        Typeface typefaceCreate;
        int style;
        super(context, attributeSet, i);
        this.v = VelocityTracker.obtain();
        this.M = new Rect();
        this.P = true;
        TextPaint textPaint = new TextPaint(1);
        this.G = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.textOn, R.attr.textOff, R.attr.thumb, com.ss.android.ugc.aweme.R.attr.showText, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b90, com.ss.android.ugc.aweme.R.attr.__res_0x7f040c80, com.ss.android.ugc.aweme.R.attr.switchMinWidth, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d30, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dbd, com.ss.android.ugc.aweme.R.attr.thumbTint, com.ss.android.ugc.aweme.R.attr.__res_0x7f040dbf, com.ss.android.ugc.aweme.R.attr.trackTint, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e1c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e73}, i, 0);
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(2);
        this.a = drawable;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            drawable.setCallback(this);
        }
        Drawable drawable2 = tintTypedArrayObtainStyledAttributes.getDrawable(13);
        this.f = drawable2;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            drawable2.setCallback(this);
        }
        this.o = tintTypedArrayObtainStyledAttributes.getText(0);
        this.p = tintTypedArrayObtainStyledAttributes.getText(1);
        this.q = tintTypedArrayObtainStyledAttributes.getBoolean(3, true);
        this.k = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.l = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.f2396m = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.n = tintTypedArrayObtainStyledAttributes.getBoolean(5, false);
        ColorStateList colorStateList = tintTypedArrayObtainStyledAttributes.getColorStateList(9);
        if (colorStateList != null) {
            this.b = colorStateList;
            this.d = true;
        }
        PorterDuff.Mode modeLIZJ = C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(10, -1), null);
        if (this.c != modeLIZJ) {
            this.c = modeLIZJ;
            this.e = true;
        }
        if (this.d || this.e) {
            LIZ();
        }
        ColorStateList colorStateList2 = tintTypedArrayObtainStyledAttributes.getColorStateList(11);
        if (colorStateList2 != null) {
            this.g = colorStateList2;
            this.i = true;
        }
        PorterDuff.Mode modeLIZJ2 = C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes.getInt(12, -1), null);
        if (this.h != modeLIZJ2) {
            this.h = modeLIZJ2;
            this.j = true;
        }
        if (this.i || this.j) {
            LIZIZ();
        }
        int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(7, 0);
        if (resourceId != 0) {
            TintTypedArray tintTypedArrayObtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(context, resourceId, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
            ColorStateList colorStateList3 = tintTypedArrayObtainStyledAttributes2.getColorStateList(3);
            this.H = colorStateList3 == null ? getTextColors() : colorStateList3;
            int dimensionPixelSize = tintTypedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i2 = tintTypedArrayObtainStyledAttributes2.getInt(1, -1);
            int i3 = tintTypedArrayObtainStyledAttributes2.getInt(2, -1);
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        typeface = null;
                    } else {
                        typeface = Typeface.MONOSPACE;
                    }
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            if (i3 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i3);
                } else {
                    typefaceCreate = Typeface.create(typeface, i3);
                }
                setSwitchTypeface(typefaceCreate);
                if (typefaceCreate != null) {
                    style = typefaceCreate.getStyle();
                } else {
                    style = 0;
                }
                int i4 = (~style) & i3;
                textPaint.setFakeBoldText((i4 & 1) != 0);
                textPaint.setTextSkewX((2 & i4) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            this.K = tintTypedArrayObtainStyledAttributes2.getBoolean(14, false) ? new AllCapsTransformationMethod(getContext()) : null;
            tintTypedArrayObtainStyledAttributes2.recycle();
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        if (context != null && (viewConfiguration = ViewConfiguration.get(context)) != null) {
            this.s = viewConfiguration.getScaledTouchSlop();
            this.w = viewConfiguration.getScaledMinimumFlingVelocity();
        }
        refreshDrawableState();
        setChecked(isChecked());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.a != null) {
            Rect rect = this.M;
            Drawable drawable = this.f;
            if (drawable != null) {
                Intrinsics.checkNotNull(drawable);
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectLIZIZ = C0XNE.LIZIZ(this.a);
            iMax = Math.max(0, rectLIZIZ.left - rect.left);
            iMax2 = Math.max(0, rectLIZIZ.right - rect.right);
        } else {
            iMax = 0;
        }
        if (ViewUtils.isLayoutRtl(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.y + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.y) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity == 48 || gravity != 80) {
                paddingTop = getPaddingTop();
                i5 = this.z;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.z;
                this.C = paddingLeft;
                this.D = paddingTop;
                this.F = height;
                this.E = width;
            }
        } else {
            int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i5 = this.z;
            paddingTop = paddingTop2 - (i5 / 2);
        }
        height = i5 + paddingTop;
        this.C = paddingLeft;
        this.D = paddingTop;
        this.F = height;
        this.E = width;
    }
}
