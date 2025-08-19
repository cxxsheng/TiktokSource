package cn.everphohto.template_base.textedit.view;

import X.C0QSK;
import X.C0WQY;
import X.C0XNL;
import X.C1112680ex5;
import X.C1378400lrf;
import X.InterfaceC1378420lrh;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PlayerTextEditExtraView extends FrameLayout {
    public View a;
    public ImageView b;
    public View c;
    public View d;
    public EditText e;
    public View f;
    public View g;
    public View h;
    public final int i;
    public final int j;
    public InterfaceC1378420lrh k;

    public final View getEditTextLayout() {
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextLayout");
            return null;
        }
        return view;
    }

    public final View getPlayStatusViewGroup() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playStatusViewGroup");
        return null;
    }

    public final String getEditTextContent() {
        EditText editText = this.e;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
            editText = null;
        }
        Editable editableText = editText.getEditableText();
        if (editableText == null) {
            return null;
        }
        return editableText.toString();
    }

    public final void setPlayerExtraListener(InterfaceC1378420lrh interfaceC1378420lrh) {
        this.k = interfaceC1378420lrh;
    }

    public final void setPlayStatusViewGroup(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.c = view;
    }

    public final void LIZJ(boolean z) {
        int i;
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textBoxView");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // android.view.View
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

    public final void LIZ(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.b;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusImageView");
                imageView2 = null;
            }
            imageView2.setImageDrawable(getContext().getResources().getDrawable(R.drawable.__res_0x7f08314e));
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playStatusImageView");
            } else {
                imageView = imageView3;
            }
            imageView.setContentDescription(getContext().getString(R.string.__res_0x7f111ff6));
            return;
        }
        ImageView imageView4 = this.b;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusImageView");
            imageView4 = null;
        }
        imageView4.setImageDrawable(getContext().getResources().getDrawable(R.drawable.__res_0x7f08314d));
        ImageView imageView5 = this.b;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusImageView");
        } else {
            imageView = imageView5;
        }
        imageView.setContentDescription(getContext().getString(R.string.__res_0x7f111ff5));
    }

    public final void LIZIZ(boolean z, InputMethodManager inputMethodManager) {
        EditText editText = null;
        if (z) {
            EditText editText2 = this.e;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editTextView");
            } else {
                editText = editText2;
            }
            editText.requestFocus();
            if (inputMethodManager != null) {
                inputMethodManager.toggleSoftInput(0, 2);
                return;
            }
            return;
        }
        EditText editText3 = this.e;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
            editText3 = null;
        }
        editText3.clearFocus();
        if (inputMethodManager == null) {
            return;
        }
        EditText editText4 = this.e;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
        } else {
            editText = editText4;
        }
        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTextEditExtraView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2128, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        EditText editText = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0bi_res_0x7f0aaba0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ap_res_0x7f0ac4c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setPlayStatusViewGroup(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0e7_res_0x7f0aac33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b7g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view4 = this.a;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b7h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view5 = this.a;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.iqw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view6 = this.a;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0av_res_0x7f0aab85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Drawable drawableLIZ = C0QSK.LIZ(0, -13487300, 0, C0WQY.LIZ(2.0f));
        View view7 = this.d;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
            view7 = null;
        }
        view7.setBackground(drawableLIZ);
        Drawable drawableLIZ2 = C0QSK.LIZ(-1, 0, C0WQY.LIZ(1.0f), 0);
        View view8 = this.h;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textBoxView");
            view8 = null;
        }
        view8.setBackground(drawableLIZ2);
        View view9 = this.d;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
            view9 = null;
        }
        C1112680ex5.LIZ(view9, new ALambdaS860S0100000_29(this, 0));
        View view10 = this.g;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editFinishView");
            view10 = null;
        }
        C1112680ex5.LIZ(view10, new ALambdaS860S0100000_29(this, 1));
        EditText editText2 = this.e;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
        } else {
            editText = editText2;
        }
        editText.addTextChangedListener(new C1378400lrf() { // from class: X.0lre
            @Override // X.C1378400lrf, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                InterfaceC1378420lrh interfaceC1378420lrh = this.a.k;
                if (interfaceC1378420lrh != null) {
                    interfaceC1378420lrh.LIZ(s.toString());
                }
            }
        });
        this.i = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea6);
        this.j = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ea7);
    }
}
