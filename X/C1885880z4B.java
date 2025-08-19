package X;

import android.text.SpanWatcher;
import android.text.SpannableStringBuilder;

/* renamed from: X.0z4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885880z4B extends SpannableStringBuilder {
    public C1885880z4B() {
        this(0);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final /* bridge */ int length() {
        return super.length();
    }

    public C1885880z4B(CharSequence charSequence) {
        super(charSequence);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return super.charAt(i);
    }

    public C1885880z4B(int i) {
        super("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (cls == null) {
            return (T[]) new Object[0];
        }
        if (cls.equals(SpanWatcher.class)) {
            return (T[]) new SpanWatcher[0];
        }
        return (T[]) super.getSpans(i, i2, cls);
    }
}
