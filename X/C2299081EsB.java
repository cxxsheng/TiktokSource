package X;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1EsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299081EsB implements Appendable, CharSequence {
    public final Deque<C2299101EsD> b = new ArrayDeque(8);
    public final StringBuilder a = new StringBuilder((CharSequence) "");

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.a.toString();
    }

    public C2299081EsB() {
        LIZLLL(0, "");
    }

    public final C2299111EsE LJII() {
        C2299111EsE c2299111EsE = new C2299111EsE(this.a);
        Iterator it = ((ArrayDeque) this.b).iterator();
        while (it.hasNext()) {
            C2299101EsD c2299101EsD = (C2299101EsD) it.next();
            c2299111EsE.setSpan(c2299101EsD.LIZ, c2299101EsD.LIZIZ, c2299101EsD.LIZJ, c2299101EsD.LIZLLL);
        }
        return c2299111EsE;
    }

    @Override // java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        LIZIZ(charSequence);
        return this;
    }

    public final void LIZ(char c) {
        this.a.append(c);
    }

    public final void LIZJ(String str) {
        this.a.append(str);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.a.append(c);
        return this;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.a.charAt(i);
    }

    public final void LIZIZ(CharSequence charSequence) {
        LIZLLL(length(), charSequence);
        this.a.append(charSequence);
    }

    public final C2299111EsE LJ(int i) {
        C2299101EsD c2299101EsD;
        int i2;
        int length = length();
        C2299111EsE c2299111EsE = new C2299111EsE(this.a.subSequence(i, length));
        Iterator it = ((ArrayDeque) this.b).iterator();
        while (it.hasNext() && (c2299101EsD = (C2299101EsD) it.next()) != null) {
            int i3 = c2299101EsD.LIZIZ;
            if (i3 >= i && (i2 = c2299101EsD.LIZJ) <= length) {
                c2299111EsE.setSpan(c2299101EsD.LIZ, i3 - i, i2 - i, 33);
                it.remove();
            }
        }
        this.a.replace(i, length, "");
        return c2299111EsE;
    }

    public final void LIZLLL(int i, CharSequence charSequence) {
        int length;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z = spanned instanceof C2299111EsE;
            int i2 = 0;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            if (spans != null && (length = spans.length) > 0) {
                if (!z) {
                    do {
                        Object obj = spans[i2];
                        ((ArrayDeque) this.b).push(new C2299101EsD(spanned.getSpanStart(obj) + i, spanned.getSpanEnd(obj) + i, spanned.getSpanFlags(obj), obj));
                        i2++;
                    } while (i2 < length);
                    return;
                }
                while (true) {
                    length--;
                    if (length >= 0) {
                        Object obj2 = spans[length];
                        ((ArrayDeque) this.b).push(new C2299101EsD(spanned.getSpanStart(obj2) + i, spanned.getSpanEnd(obj2) + i, spanned.getSpanFlags(obj2), obj2));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        List<C2299101EsD> listEmptyList;
        int i3;
        int length = length();
        if (i2 > i && i >= 0 && i2 <= length) {
            if (i == 0 && length == i2) {
                ArrayList arrayList = new ArrayList(this.b);
                Collections.reverse(arrayList);
                listEmptyList = Collections.unmodifiableList(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(0);
                Iterator itDescendingIterator = ((ArrayDeque) this.b).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    C2299101EsD c2299101EsD = (C2299101EsD) itDescendingIterator.next();
                    int i4 = c2299101EsD.LIZIZ;
                    if ((i4 >= i && i4 < i2) || (((i3 = c2299101EsD.LIZJ) <= i2 && i3 > i) || (i4 < i && i3 > i2))) {
                        arrayList2.add(c2299101EsD);
                    }
                }
                listEmptyList = Collections.unmodifiableList(arrayList2);
            }
        } else {
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return this.a.subSequence(i, i2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.subSequence(i, i2));
        int length2 = spannableStringBuilder.length();
        for (C2299101EsD c2299101EsD2 : listEmptyList) {
            int iMax = Math.max(0, c2299101EsD2.LIZIZ - i);
            spannableStringBuilder.setSpan(c2299101EsD2.LIZ, iMax, Math.min(length2, (c2299101EsD2.LIZJ - c2299101EsD2.LIZIZ) + iMax), c2299101EsD2.LIZLLL);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        LIZLLL(length(), charSequenceSubSequence);
        this.a.append(charSequenceSubSequence);
        return this;
    }

    public static void LJFF(C2299081EsB c2299081EsB, Object obj, int i, int i2) {
        if (obj != null) {
            int length = c2299081EsB.length();
            if (i2 > i && i >= 0 && i2 <= length) {
                LJI(c2299081EsB, obj, i, i2);
            }
        }
    }

    public static void LJI(C2299081EsB c2299081EsB, Object obj, int i, int i2) {
        if (obj != null) {
            if (obj.getClass().isArray()) {
                for (Object obj2 : (Object[]) obj) {
                    LJI(c2299081EsB, obj2, i, i2);
                }
                return;
            }
            ((ArrayDeque) c2299081EsB.b).push(new C2299101EsD(i, i2, 33, obj));
        }
    }
}
