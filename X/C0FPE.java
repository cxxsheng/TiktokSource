package X;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.core.text.PrecomputedTextCompat;
import java.util.stream.IntStream;

/* renamed from: X.0FPE, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPE implements Spannable {
    public boolean a;
    public Spannable b;

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.b.codePoints();
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.b.toString();
    }

    public final void LIZ() {
        Spannable spannable = this.b;
        if (!this.a && (Build.VERSION.SDK_INT >= 28 ? (spannable instanceof PrecomputedText) || (spannable instanceof PrecomputedTextCompat) : (spannable instanceof PrecomputedTextCompat))) {
            this.b = new SpannableString(spannable);
        }
        this.a = true;
    }

    public C0FPE(Spannable spannable) {
        this.b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.b.getSpanStart(obj);
    }

    public C0FPE(CharSequence charSequence) {
        this.b = new SpannableString(charSequence);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        LIZ();
        this.b.removeSpan(obj);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return (T[]) this.b.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        LIZ();
        this.b.setSpan(obj, i, i2, i3);
    }
}
