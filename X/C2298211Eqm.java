package X;

import com.larus.business.markdown.api.model.OrderedSymbol;

/* renamed from: X.1Eqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2298211Eqm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OrderedSymbol.values().length];
        try {
            iArr[OrderedSymbol.DECIMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OrderedSymbol.LOWERCASE_ALPHABET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OrderedSymbol.LOWERCASE_ROMAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        LIZ = iArr;
    }
}
