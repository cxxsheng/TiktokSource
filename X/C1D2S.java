package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2S, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2S implements C1D2N, C1D2D {
    public static final /* synthetic */ int LJII = 0;
    public final View LIZ;
    public final EditText LIZIZ;
    public final FrameLayout LIZJ;
    public final C1D2D LIZLLL;
    public C1D2W LJ;
    public C1D2V LJFF;
    public final C1D2L LJI;

    @Override // X.C1D2U
    public final void LIZ(int i) {
        this.LIZLLL.LIZ(i);
    }

    @Override // X.C1D2U
    public final void LIZIZ(boolean z) {
        this.LIZLLL.LIZIZ(z);
    }

    @Override // X.C1D2U
    public final int LIZJ() {
        return this.LIZLLL.LIZJ();
    }

    @Override // X.C1D2U
    public final int LJFF() {
        return this.LIZLLL.LJFF();
    }

    @Override // X.C1D2D
    public final void LJIIJ(String textContent) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        this.LIZLLL.LJIIJ(textContent);
    }

    @Override // X.C1D2D
    public final C1D2J LLJI() {
        return this.LIZLLL.LLJI();
    }

    @Override // X.C1D2U
    public final View asView() {
        return this.LIZLLL.asView();
    }

    @Override // X.C1D2N
    public final void LJI() {
        this.LIZIZ.requestFocus();
        KeyboardUtils.openKeyboardImplicit(this.LIZIZ);
    }

    @Override // X.C1D2N
    public final CharSequence getInput() {
        Editable text = this.LIZIZ.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // X.C1D2N
    public final void LJ(FREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1 fREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1) {
        this.LJFF = fREditPostscriptDialogFragmentGridStyle$initInputView$1$3$1;
    }

    @Override // X.C1D2N
    public final void LIZLLL(int i) {
        this.LIZIZ.setSelection(i);
    }

    @Override // X.C1D2N, X.C1D2D
    public final void setContent(String textContent) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        if (textContent.length() == 0) {
            this.LJ.reset();
        }
        this.LIZIZ.setText(textContent);
    }

    public C1D2S(Context context, View originView, C1D2H c1d2h, C1D2J c1d2j, C1D2L c1d2l, TypedArray noteTypedArray, TypedArray textTypedArray, TypedArray inputTypedArray, EditText editText, FrameLayout frameLayout, ImageView imageView) {
        Integer num;
        C1D2L c1d2l2 = c1d2l;
        C1D2R c1d2r = new C1D2R(context, originView, c1d2h, c1d2j, noteTypedArray, textTypedArray, editText, frameLayout, imageView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(noteTypedArray, "noteTypedArray");
        Intrinsics.checkNotNullParameter(textTypedArray, "textTypedArray");
        Intrinsics.checkNotNullParameter(inputTypedArray, "inputTypedArray");
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.LIZ = originView;
        this.LIZIZ = editText;
        this.LIZJ = frameLayout;
        this.LIZLLL = c1d2r;
        TextWatcher textWatcher = new TextWatcher() { // from class: X.1D2T
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable != null && (string = editable.toString()) != null) {
                    this.a.LIZLLL.LJIIJ(string);
                    C1D2S c1d2s = this.a;
                    C1D2V c1d2v = c1d2s.LJFF;
                    if (c1d2v != null) {
                        c1d2s.LJ.length();
                        c1d2v.onTextChange(string);
                    }
                    if (string.length() == 0) {
                        this.a.LIZIZ.setGravity(19);
                    } else {
                        this.a.LIZIZ.setGravity(17);
                    }
                }
            }
        };
        if (c1d2l2 == null) {
            c1d2l2 = new C1D2L(null);
            String string = inputTypedArray.getString(3);
            c1d2l2.LIZ = string == null ? "" : string;
            c1d2l2.LIZIZ = inputTypedArray.getColor(1, ViewCompat.MEASURED_STATE_MASK);
            c1d2l2.LIZJ = inputTypedArray.getInt(4, 100);
        }
        this.LJI = c1d2l2;
        Function1<? super Integer, ? extends C1D2W> function1 = c1d2l2.LJ;
        C1D2W c1883100yzh = (function1 == null || (c1883100yzh = function1.invoke(Integer.valueOf(c1d2l2.LIZJ))) == null) ? new C1883100yzh(c1d2l2.LIZJ, new ALambdaS932S0100000_48(this, 99)) : c1883100yzh;
        this.LJ = c1883100yzh;
        editText.setFilters(new C1D2W[]{c1883100yzh});
        this.LJ = this.LJ;
        editText.setHint(c1d2l2.LIZ);
        editText.setHintTextColor(c1d2l2.LIZIZ);
        editText.removeTextChangedListener(textWatcher);
        editText.addTextChangedListener(textWatcher);
        editText.setGravity(3);
        if (Build.VERSION.SDK_INT >= 29 && (num = c1d2l2.LIZLLL) != null) {
            editText.setTextCursorDrawable(ContextCompat.getDrawable(context, num.intValue()));
        }
        editText.setBackgroundColor(0);
        TextView.OnEditorActionListener onEditorActionListener = c1d2l2.LJFF;
        if (onEditorActionListener != null) {
            editText.setOnEditorActionListener(onEditorActionListener);
        }
        View.OnFocusChangeListener onFocusChangeListener = c1d2l2.LJI;
        if (onFocusChangeListener != null) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        editText.setCursorVisible(true);
    }
}
