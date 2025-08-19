package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214130hai {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public C1214130hai() {
        this(null, 7);
    }

    public C1214130hai(String searchWord, int i) {
        int i2;
        if ((i & 2) != 0) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        searchWord = (i & 4) != 0 ? "" : searchWord;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        this.LIZ = 0;
        this.LIZIZ = i2;
        this.LIZJ = searchWord;
    }
}
