package androidx.appcompat.widget;

import X.C0XNL;
import X.C14RO;
import X.C1CIK;
import X.C1CMQ;
import X.C2233051CLk;
import X.C2233161CLv;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RadioButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundButton;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class AppCompatRadioButton extends RadioButton implements TintableCompoundButton, TintableBackgroundView {
    public final C2233161CLv a;
    public final C2233051CLk b;
    public final C1CMQ c;

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            c2233161CLv.getClass();
        }
        return compoundPaddingLeft;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZIZ();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZJ();
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public ColorStateList getSupportButtonTintList() {
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            return c2233161CLv.LIZIZ;
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public PorterDuff.Mode getSupportButtonTintMode() {
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            return c2233161CLv.LIZJ;
        }
        return null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
        C1CMQ c1cmq = this.c;
        if (c1cmq != null) {
            c1cmq.LIZIZ();
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            c2233051CLk.LJII(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            c2233051CLk.LJIIIIZZ(mode);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2233051CLk c2233051CLk = this.b;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AppCompatResources.getDrawable(getContext(), i));
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            c2233161CLv.LIZIZ = colorStateList;
            c2233161CLv.LIZLLL = true;
            c2233161CLv.LIZ();
        }
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            c2233161CLv.LIZJ = mode;
            c2233161CLv.LJ = true;
            c2233161CLv.LIZ();
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C2233161CLv c2233161CLv = this.a;
        if (c2233161CLv != null) {
            if (c2233161CLv.LJFF) {
                c2233161CLv.LJFF = false;
            } else {
                c2233161CLv.LJFF = true;
                c2233161CLv.LIZ();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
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

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f040a8c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C14RO.LIZ(context);
        C1CIK.LIZ(getContext());
        C2233161CLv c2233161CLv = new C2233161CLv(this);
        this.a = c2233161CLv;
        c2233161CLv.LIZIZ(attributeSet, i);
        C2233051CLk c2233051CLk = new C2233051CLk(this);
        this.b = c2233051CLk;
        c2233051CLk.LIZLLL(attributeSet, i);
        this.c = new C1CMQ(this);
        this.c.LIZLLL(attributeSet, i);
    }
}
