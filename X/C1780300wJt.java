package X;

import com.google.zxing.FormatException;

/* renamed from: X.0wJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780300wJt extends AbstractC1780340wJx {
    public final int LIZIZ;
    public final int LIZJ;

    public C1780300wJt(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 >= 0 && i2 <= 10 && i3 >= 0 && i3 <= 10) {
            this.LIZIZ = i2;
            this.LIZJ = i3;
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
