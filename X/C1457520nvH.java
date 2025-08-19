package X;

import android.text.Spannable;

/* renamed from: X.0nvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457520nvH {
    public final String LIZ;
    public final Spannable LIZIZ;
    public final AbstractC1587520rIx<?> LIZJ;

    public C1457520nvH() {
        this(null, null, null, 7);
    }

    public C1457520nvH(String str, Spannable spannable, AbstractC1587520rIx abstractC1587520rIx, int i) {
        str = (i & 1) != 0 ? null : str;
        spannable = (i & 2) != 0 ? null : spannable;
        abstractC1587520rIx = (i & 4) != 0 ? null : abstractC1587520rIx;
        this.LIZ = str;
        this.LIZIZ = spannable;
        this.LIZJ = abstractC1587520rIx;
    }
}
