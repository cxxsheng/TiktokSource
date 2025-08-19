package X;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ESk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2285831ESk implements TextWatcher, SpanWatcher {
    public final Object a;
    public final AtomicInteger b = new AtomicInteger(0);

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.a).afterTextChanged(editable);
    }

    public C2285831ESk(Object obj) {
        this.a = obj;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.a).beforeTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((TextWatcher) this.a).onTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (this.b.get() > 0 && (obj instanceof AbstractC2297241EpD)) {
            return;
        }
        ((SpanWatcher) this.a).onSpanAdded(spannable, obj, i, i2);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (this.b.get() > 0 && (obj instanceof AbstractC2297241EpD)) {
            return;
        }
        ((SpanWatcher) this.a).onSpanRemoved(spannable, obj, i, i2);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        int i5 = i3;
        int i6 = i;
        if (this.b.get() > 0 && (obj instanceof AbstractC2297241EpD)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (i6 > i2) {
                i6 = 0;
            }
            if (i5 > i4) {
                i5 = 0;
            }
        }
        ((SpanWatcher) this.a).onSpanChanged(spannable, obj, i6, i2, i5, i4);
    }
}
