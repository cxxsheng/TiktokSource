package androidx.appcompat.widget;

import X.C0XNL;
import X.C1CIK;
import X.C1CKK;
import X.C2232601CJr;
import X.C2233051CLk;
import X.C2233081CLn;
import X.C2233091CLo;
import X.DialogInterfaceOnClickListenerC2232641CJv;
import X.InterfaceC2233061CLl;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.view.TintableBackgroundView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes43.dex */
public final class AppCompatSpinner extends Spinner implements TintableBackgroundView {
    public static final int[] i = {R.attr.spinnerMode};
    public final C2233051CLk a;
    public final Context b;
    public final C2233081CLn c;
    public SpinnerAdapter d;
    public final boolean e;
    public final InterfaceC2233061CLl f;
    public int g;
    public final Rect h;

    public final InterfaceC2233061CLl getInternalPopup() {
        return this.f;
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LIZ();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            return interfaceC2233061CLl.V8();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            return interfaceC2233061CLl.P8();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        if (this.f != null) {
            return this.g;
        }
        return super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            return interfaceC2233061CLl.getBackground();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            return interfaceC2233061CLl.getHintText();
        }
        return super.getPrompt();
    }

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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null && interfaceC2233061CLl.isShowing()) {
            this.f.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null && interfaceC2233061CLl.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        savedState.a = z;
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            if (!interfaceC2233061CLl.isShowing()) {
                this.f.U8(getTextDirection(), getTextAlignment());
                return true;
            }
            return true;
        }
        return super.performClick();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1CVC
            @Override // android.os.Parcelable.Creator
            public final AppCompatSpinner.SavedState[] newArray(int i) {
                return new AppCompatSpinner.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AppCompatSpinner.SavedState createFromParcel(Parcel parcel) {
                return new AppCompatSpinner.SavedState(parcel);
            }
        };
        public boolean a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            boolean z;
            super(parcel);
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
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

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJ();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        C2233051CLk c2233051CLk = this.a;
        if (c2233051CLk != null) {
            c2233051CLk.LJFF(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            interfaceC2233061CLl.Q8(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.f != null) {
            this.g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            interfaceC2233061CLl.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(AppCompatResources.getDrawable(getPopupContext(), i2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            interfaceC2233061CLl.R8(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.a && (viewTreeObserver = getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1CLm
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (!this.a.getInternalPopup().isShowing()) {
                        AppCompatSpinner appCompatSpinner = this.a;
                        appCompatSpinner.f.U8(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                    }
                    ViewTreeObserver viewTreeObserver2 = this.a.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        InterfaceC2233061CLl interfaceC2233061CLl = this.f;
        if (interfaceC2233061CLl != null) {
            interfaceC2233061CLl.S8(i2);
            this.f.T8(i2);
        } else {
            super.setDropDownHorizontalOffset(i2);
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2233081CLn c2233081CLn = this.c;
        if (c2233081CLn != null && c2233081CLn.onTouch(this, motionEvent)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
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

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.e) {
            this.d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f != null) {
            Context context = this.b;
            if (context == null) {
                context = getContext();
            }
            this.f.W8(new C2233091CLo(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f != null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), LIZ(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    public final int LIZ(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable != null) {
            drawable.getPadding(this.h);
            Rect rect = this.h;
            return iMax2 + rect.left + rect.right;
        }
        return iMax2;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1CLn] */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.h = new Rect();
        C1CIK.LIZ(getContext());
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.entries, R.attr.popupBackground, R.attr.prompt, R.attr.dropDownWidth, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a05}, i2, 0);
        this.a = new C2233051CLk(this);
        int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            this.b = new ContextThemeWrapper(context, resourceId);
        } else {
            this.b = context;
        }
        int i3 = -1;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i, i2, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
            } catch (Throwable th) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
                throw th;
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            throw th2;
        }
        if (i3 != 0) {
            if (i3 == 1) {
                final C2232601CJr c2232601CJr = new C2232601CJr(this, this.b, attributeSet, i2);
                TintTypedArray tintTypedArrayObtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(this.b, attributeSet, new int[]{R.attr.entries, R.attr.popupBackground, R.attr.prompt, R.attr.dropDownWidth, com.ss.android.ugc.aweme.R.attr.__res_0x7f040a05}, i2, 0);
                this.g = tintTypedArrayObtainStyledAttributes2.LIZIZ.getLayoutDimension(3, -2);
                c2232601CJr.setBackgroundDrawable(tintTypedArrayObtainStyledAttributes2.getDrawable(1));
                c2232601CJr.C = tintTypedArrayObtainStyledAttributes.LJ(2);
                tintTypedArrayObtainStyledAttributes2.recycle();
                this.f = c2232601CJr;
                this.c = new C1CKK(this) { // from class: X.1CLn
                    @Override // X.C1CKK
                    public final C1CK5 LIZIZ() {
                        return c2232601CJr;
                    }

                    @Override // X.C1CKK
                    public final boolean LIZJ() {
                        if (!this.k.getInternalPopup().isShowing()) {
                            AppCompatSpinner appCompatSpinner = this.k;
                            appCompatSpinner.f.U8(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                            return true;
                        }
                        return true;
                    }
                };
            }
        } else {
            DialogInterfaceOnClickListenerC2232641CJv dialogInterfaceOnClickListenerC2232641CJv = new DialogInterfaceOnClickListenerC2232641CJv(this);
            this.f = dialogInterfaceOnClickListenerC2232641CJv;
            dialogInterfaceOnClickListenerC2232641CJv.c = tintTypedArrayObtainStyledAttributes.LJ(2);
        }
        CharSequence[] textArray = tintTypedArrayObtainStyledAttributes.LIZIZ.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d35bc);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        this.e = true;
        SpinnerAdapter spinnerAdapter = this.d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.d = null;
        }
        this.a.LIZLLL(attributeSet, i2);
    }
}
