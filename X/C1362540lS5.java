package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362540lS5 {
    public final int LIZ;
    public final C1362550lS6 LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public C1362540lS5() {
        this(0, 3);
    }

    public C1362540lS5(int i, C1362550lS6 mSentence) {
        Intrinsics.checkNotNullParameter(mSentence, "mSentence");
        this.LIZ = i;
        this.LIZIZ = mSentence;
    }

    public /* synthetic */ C1362540lS5(int i, int i2) {
        C1362550lS6 c1362550lS6;
        i = (i2 & 1) != 0 ? 3 : i;
        if ((i2 & 2) != 0) {
            c1362550lS6 = new C1362550lS6("");
        } else {
            c1362550lS6 = null;
        }
        this(i, c1362550lS6);
    }
}
