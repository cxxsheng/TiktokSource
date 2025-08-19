package androidx.appcompat.widget;

import X.C0XNL;
import X.C14RO;
import X.C1CIK;
import X.C1CIO;
import X.C1CMQ;
import X.C2233051CLk;
import X.C2233461CMz;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class AppCompatButton extends Button implements TintableBackgroundView, AutoSizeableTextView, TintableCompoundDrawablesView {
    public final C2233051CLk mBackgroundTintHelper;
    public final C1CMQ mTextHelper;

    public boolean androidx_appcompat_widget_AppCompatButton__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_appcompat_widget_AppCompatButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZIZ();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            return c2233051CLk.LIZJ();
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public ColorStateList getSupportCompoundDrawablesTintList() {
        C1CIO c1cio = this.mTextHelper.LJII;
        if (c1cio != null) {
            return c1cio.LIZ;
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C1CIO c1cio = this.mTextHelper.LJII;
        if (c1cio != null) {
            return c1cio.LIZIZ;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            c1cmq.LIZIZ();
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeMaxTextSize() {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            return super.getAutoSizeMaxTextSize();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            return Math.round(c1cmq.LJIIIIZZ.LJ);
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeMinTextSize() {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            return super.getAutoSizeMinTextSize();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            return Math.round(c1cmq.LJIIIIZZ.LIZLLL);
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeStepGranularity() {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            return super.getAutoSizeStepGranularity();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            return Math.round(c1cmq.LJIIIIZZ.LIZJ);
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            return c1cmq.LJIIIIZZ.LJFF;
        }
        return new int[0];
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeTextType() {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            if (super.getAutoSizeTextType() != 1) {
                return 0;
            }
            return 1;
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq == null) {
            return 0;
        }
        return c1cmq.LJIIIIZZ.LIZ;
    }

    public AppCompatButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.wrapCustomSelectionActionModeCallback(this, callback));
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJII(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJIIIIZZ(mode);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq == null) {
            return;
        }
        c1cmq.LJII(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2233051CLk c2233051CLk = this.mBackgroundTintHelper;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i);
        }
    }

    public void setSupportAllCaps(boolean z) {
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            c1cmq.LIZ.setAllCaps(z);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        boolean z;
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq.LJII == null) {
            c1cmq.LJII = new C1CIO();
        }
        C1CIO c1cio = c1cmq.LJII;
        c1cio.LIZ = colorStateList;
        if (colorStateList != null) {
            z = true;
        } else {
            z = false;
        }
        c1cio.LIZLLL = z;
        c1cmq.LIZIZ = c1cio;
        c1cmq.LIZJ = c1cio;
        c1cmq.LIZLLL = c1cio;
        c1cmq.LJ = c1cio;
        c1cmq.LJFF = c1cio;
        c1cmq.LJI = c1cio;
        c1cmq.LIZIZ();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        boolean z;
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq.LJII == null) {
            c1cmq.LJII = new C1CIO();
        }
        C1CIO c1cio = c1cmq.LJII;
        c1cio.LIZIZ = mode;
        if (mode != null) {
            z = true;
        } else {
            z = false;
        }
        c1cio.LIZJ = z;
        c1cmq.LIZIZ = c1cio;
        c1cmq.LIZJ = c1cio;
        c1cmq.LIZLLL = c1cio;
        c1cmq.LJ = c1cio;
        c1cmq.LJFF = c1cio;
        c1cmq.LJI = c1cio;
        c1cmq.LIZIZ();
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.__res_0x7f0402fe);
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq == null) {
            return;
        }
        c1cmq.LJI(iArr, i);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null) {
            c1cmq.LJ(i, context);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            super.setTextSize(i, f);
            return;
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq == null) {
            return;
        }
        C2233461CMz c2233461CMz = c1cmq.LJIIIIZZ;
        if (c2233461CMz.LJII() && c2233461CMz.LIZ != 0) {
            return;
        }
        c1cmq.LJIIIIZZ.LJ(f, i);
    }

    public static boolean androidx_appcompat_widget_AppCompatButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppCompatButton appCompatButton, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appCompatButton.androidx_appcompat_widget_AppCompatButton__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appCompatButton);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C14RO.LIZ(context);
        C1CIK.LIZ(getContext());
        C2233051CLk c2233051CLk = new C2233051CLk(this);
        this.mBackgroundTintHelper = c2233051CLk;
        c2233051CLk.LIZLLL(attributeSet, i);
        C1CMQ c1cmq = new C1CMQ(this);
        this.mTextHelper = c1cmq;
        this.mTextHelper.LIZLLL(attributeSet, i);
        c1cmq.LIZIZ();
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq == null) {
            return;
        }
        c1cmq.LJFF(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null && !AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            C2233461CMz c2233461CMz = c1cmq.LJIIIIZZ;
            if (c2233461CMz.LJII() && c2233461CMz.LIZ != 0) {
                this.mTextHelper.LJIIIIZZ.LIZ();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1CMQ c1cmq = this.mTextHelper;
        if (c1cmq != null && !AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            c1cmq.LJIIIIZZ.LIZ();
        }
    }
}
