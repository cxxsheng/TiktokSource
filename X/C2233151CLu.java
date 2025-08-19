package X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ToggleButton;
import androidx.core.view.TintableBackgroundView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.1CLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233151CLu extends ToggleButton implements TintableBackgroundView {
    public final C2233051CLk a;
    public final C1CMQ b;

    @Override // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZIZ();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZJ();
        }
        return null;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
        C1CMQ c1cmq = this.b;
        if (c1cmq != null) {
            c1cmq.LIZIZ();
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJII(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJIIIIZZ(mode);
        }
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2233151CLu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        C1CIK.LIZ(getContext());
        C2233051CLk c2233051CLk = new C2233051CLk(this);
        this.a = c2233051CLk;
        c2233051CLk.LIZLLL(attributeSet, R.attr.buttonStyleToggle);
        this.b = new C1CMQ(this);
        this.b.LIZLLL(attributeSet, R.attr.buttonStyleToggle);
    }
}
