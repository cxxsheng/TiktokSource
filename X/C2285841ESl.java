package X;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import androidx.core.util.Preconditions;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ESl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285841ESl extends SpannableStringBuilder {
    public final Class<?> a;
    public final List<C2285831ESk> b;

    public final void LIZ() {
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            ((C2285831ESk) ((ArrayList) this.b).get(i)).b.incrementAndGet();
        }
    }

    public final void LJ() {
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            ((C2285831ESk) ((ArrayList) this.b).get(i)).b.decrementAndGet();
        }
    }

    public final void LIZIZ() {
        LJ();
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            ((C2285831ESk) ((ArrayList) this.b).get(i)).onTextChanged(this, 0, length(), length());
        }
    }

    public final boolean LIZLLL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.a != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final C2285831ESk LIZJ(Object obj) {
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            C2285831ESk c2285831ESk = (C2285831ESk) ((ArrayList) this.b).get(i);
            if (c2285831ESk.a == obj) {
                return c2285831ESk;
            }
        }
        return null;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C2285831ESk c2285831ESkLIZJ;
        if (LIZLLL(obj) && (c2285831ESkLIZJ = LIZJ(obj)) != null) {
            obj = c2285831ESkLIZJ;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C2285831ESk c2285831ESkLIZJ;
        if (LIZLLL(obj) && (c2285831ESkLIZJ = LIZJ(obj)) != null) {
            obj = c2285831ESkLIZJ;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C2285831ESk c2285831ESkLIZJ;
        if (LIZLLL(obj) && (c2285831ESkLIZJ = LIZJ(obj)) != null) {
            obj = c2285831ESkLIZJ;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        C2285831ESk c2285831ESkLIZJ;
        if (LIZLLL(obj)) {
            c2285831ESkLIZJ = LIZJ(obj);
            if (c2285831ESkLIZJ != null) {
                obj = c2285831ESkLIZJ;
            }
        } else {
            c2285831ESkLIZJ = null;
        }
        super.removeSpan(obj);
        if (c2285831ESkLIZJ != null) {
            ((ArrayList) this.b).remove(c2285831ESkLIZJ);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new C2285841ESl(this.a, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.a == cls) {
            cls = C2285831ESk.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        LIZ();
        super.replace(i, i2, charSequence);
        LJ();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (this.a == cls) {
            C2285831ESk[] c2285831ESkArr = (C2285831ESk[]) super.getSpans(i, i2, C2285831ESk.class);
            T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, c2285831ESkArr.length));
            for (int i3 = 0; i3 < c2285831ESkArr.length; i3++) {
                tArr[i3] = c2285831ESkArr[i3].a;
            }
            return tArr;
        }
        return (T[]) super.getSpans(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    public C2285841ESl(Class<?> cls, CharSequence charSequence, int i, int i2) {
        super(charSequence, i, i2);
        this.b = new ArrayList();
        Preconditions.checkNotNull(cls, "watcherClass cannot be null");
        this.a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (LIZLLL(obj)) {
            C2285831ESk c2285831ESk = new C2285831ESk(obj);
            ((ArrayList) this.b).add(c2285831ESk);
            obj = c2285831ESk;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        LIZ();
        super.replace(i, i2, charSequence, i3, i4);
        LJ();
        return this;
    }
}
