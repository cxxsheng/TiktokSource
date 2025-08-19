package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1427005bV extends FrameLayout {
    public TextWatcher a;
    public TextView.OnEditorActionListener b;
    public View.OnFocusChangeListener c;
    public TextView d;
    public EditText e;
    public TextView f;
    public int g;
    public String h;
    public String i;
    public boolean j;
    public float k;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL(TypedArray typedArray);

    public abstract void LJ();

    public abstract int getLayoutID();

    public final InterfaceC1426905bU getMOnClearListener() {
        return null;
    }

    public final void setMOnClearListener(InterfaceC1426905bU interfaceC1426905bU) {
    }

    public final void setOnClearListener(InterfaceC1426905bU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final TextView.OnEditorActionListener getMOnEditorActionListener() {
        return this.b;
    }

    public final View.OnFocusChangeListener getMOnFocusChangeListener() {
        return this.c;
    }

    public final TextWatcher getMTextWatcher() {
        return this.a;
    }

    public final EditText getEditText() {
        return getMEditText();
    }

    public final EditText getMEditText() {
        EditText editText = this.e;
        if (editText != null) {
            return editText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        return null;
    }

    public final TextView getMErrorHintTv() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mErrorHintTv");
        return null;
    }

    public final String getValue() {
        Editable editableText = getMEditText().getEditableText();
        if (editableText != null) {
            return editableText.toString();
        }
        return null;
    }

    public final void LJFF() {
        if (this.g != 0) {
            getMEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.g)});
            TextView textView = null;
            if (this.j) {
                TextView textView2 = this.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMaxNumberTv");
                    textView2 = null;
                }
                textView2.setVisibility(0);
                int length = getMEditText().length();
                TextView textView3 = this.f;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMaxNumberTv");
                } else {
                    textView = textView3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(length);
                sb.append('/');
                sb.append(this.g);
                textView.setText(StringBuilderCache.release(sb));
                return;
            }
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMaxNumberTv");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
        }
    }

    public final void setMOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.b = onEditorActionListener;
    }

    public final void setMOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.c = onFocusChangeListener;
    }

    public final void setMTextWatcher(TextWatcher textWatcher) {
        this.a = textWatcher;
    }

    public void LIZ(Editable editable) {
        TextWatcher textWatcher = this.a;
        if (textWatcher != null) {
            textWatcher.afterTextChanged(editable);
        }
    }

    public final void setCursorColor(int i) {
        LJI(getMEditText(), i);
    }

    public final void setEditFocusChangeListener(View.OnFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setInputType(int i) {
        getMEditText().setInputType(i);
    }

    public final void setMEditText(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<set-?>");
        this.e = editText;
    }

    public final void setMErrorHintTv(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
    }

    public final void setMaxNumber(int i) {
        this.g = i;
        LJFF();
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void setTextWatcher(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        this.a = watcher;
    }

    public final void setHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getMEditText().setHint(hint);
    }

    public final void setTextSize(float f) {
        this.k = f;
        getMEditText().setTextSize(1, this.k);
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
                CatcherTrace.reportThrowable(e, "c.b.a.uic.inp.v.inp9", "com_bytedance_android_uicomponent_input_view_InputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setErrorHint(String str) {
        if (str == null) {
            getMErrorHintTv().setVisibility(8);
            getMErrorHintTv().setText((CharSequence) null);
            LIZIZ();
        } else {
            getMErrorHintTv().setVisibility(0);
            getMErrorHintTv().setText(str);
            LIZJ();
        }
    }

    public final void setValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMEditText().setText(value);
        Editable text = getMEditText().getText();
        if (text != null) {
            getMEditText().setSelection(text.toString().length());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:4:0x0014, B:14:0x002b, B:17:0x004a, B:19:0x0053, B:21:0x0060, B:12:0x0024, B:8:0x001c, B:3:0x0009), top: B:26:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.widget.TextView r11, int r12) {
        /*
            r10 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "securdra1col"
            java.lang.String r4 = "c.b.a.uic.inp.v.inp9"
            r8 = 1
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r0 = "mEditor"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L1b
            r0.setAccessible(r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r3 = r0.get(r11)     // Catch: java.lang.Throwable -> L75
            if (r3 != 0) goto L24
            goto L20
        L1b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L75
            r0 = 0
        L20:
            r3 = r11
            if (r0 != 0) goto L24
            goto L29
        L24:
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L75
            goto L2b
        L29:
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
        L2b:
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r0 = "mCursorDrawableRes"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L75
            r0.setAccessible(r8)     // Catch: java.lang.Throwable -> L75
            int r9 = r0.getInt(r11)     // Catch: java.lang.Throwable -> L75
            android.content.Context r1 = r10.getContext()     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L75
            android.graphics.drawable.Drawable r9 = r1.getDrawable(r9)     // Catch: java.lang.Throwable -> L75
            if (r9 != 0) goto L4a
            return
        L4a:
            r9.setTint(r12)     // Catch: java.lang.Throwable -> L75
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L75
            r0 = 28
            if (r1 < r0) goto L60
            java.lang.String r0 = "mDrawableForCursor"
            java.lang.reflect.Field r0 = r2.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L75
            r0.setAccessible(r8)     // Catch: java.lang.Throwable -> L75
            r0.set(r3, r9)     // Catch: java.lang.Throwable -> L75
            return
        L60:
            java.lang.String r0 = "mCursorDrawable"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L75
            r2.setAccessible(r8)     // Catch: java.lang.Throwable -> L75
            r0 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r0]     // Catch: java.lang.Throwable -> L75
            r0 = 0
            r1[r0] = r9     // Catch: java.lang.Throwable -> L75
            r1[r8] = r9     // Catch: java.lang.Throwable -> L75
            r2.set(r3, r1)     // Catch: java.lang.Throwable -> L75
            return
        L75:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1427005bV.LJI(android.widget.TextView, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1427005bV(Context context, AttributeSet attributes) throws Throwable {
        super(context, attributes);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.k = 15.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutID(), this, true);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributes, new int[]{R.attr.__res_0x7f040580, R.attr.__res_0x7f04064c, R.attr.__res_0x7f040716, R.attr.__res_0x7f04071a, R.attr.__res_0x7f040765, R.attr.__res_0x7f0408df, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040c44, R.attr.__res_0x7f040dd8, R.attr.__res_0x7f040ddf, R.attr.__res_0x7f040ee9});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.j = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.i = typedArrayObtainStyledAttributes.getString(10);
        this.h = typedArrayObtainStyledAttributes.getString(1);
        this.k = typedArrayObtainStyledAttributes.getDimension(2, C06SV.LIZ(getContext(), 15.0f));
        LIZLLL(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lyx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setMErrorHintTv((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lyw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setMEditText((EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        getMEditText().setTextSize(0, this.k);
        getMEditText().addTextChangedListener(new TextWatcher() { // from class: X.05bW
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.LIZ(editable);
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextWatcher textWatcher = this.a.a;
                if (textWatcher != null) {
                    textWatcher.beforeTextChanged(charSequence, i, i2, i3);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractC1427005bV abstractC1427005bV = this.a;
                TextWatcher textWatcher = abstractC1427005bV.a;
                if (textWatcher != null) {
                    textWatcher.onTextChanged(charSequence, i, i2, i3);
                }
                abstractC1427005bV.LJFF();
            }
        });
        getMEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05bX
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                TextView.OnEditorActionListener mOnEditorActionListener = this.a.getMOnEditorActionListener();
                if (mOnEditorActionListener != null) {
                    return mOnEditorActionListener.onEditorAction(textView, i, keyEvent);
                }
                return false;
            }
        });
        getMEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.05bY
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                View.OnFocusChangeListener mOnFocusChangeListener = this.a.getMOnFocusChangeListener();
                if (mOnFocusChangeListener != null) {
                    mOnFocusChangeListener.onFocusChange(view, z);
                }
            }
        });
        LJI(getMEditText(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622cd));
        String str = this.h;
        if (str != null) {
            getMEditText().setHint(str);
        }
        String str2 = this.i;
        if (str2 != null) {
            getMEditText().setText(str2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ly1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LJFF();
        LJ();
    }
}
