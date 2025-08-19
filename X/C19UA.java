package X;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;

/* renamed from: X.19UA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UA implements SpanWatcher, TextWatcher {
    public final Drawable.Callback a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C19UA(C19U8 c19u8) {
        this.a = c19u8;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable != null) {
            editable.setSpan(this, 0, editable.length(), 6553618);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if (obj instanceof C19U8) {
            ((C19U8) obj).getDrawable().setCallback(this.a);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if (obj instanceof C19U8) {
            ((C19U8) obj).getDrawable().setCallback(null);
        }
    }
}
