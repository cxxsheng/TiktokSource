package X;

import java.util.HashMap;

/* renamed from: X.104l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192288104l implements C104R {
    public static final C192288104l LIZ = new C192288104l();

    @Override // X.C104R
    public final boolean LIZ(int i, int i2, int i3) {
        if (i2 - i == 12) {
            return i3 == 3 || i3 == 9 || i3 == 26 || i3 == -2;
        }
        return false;
    }

    @Override // X.C104R
    public final int LIZIZ(int i) {
        if (i == -2) {
            return 15;
        }
        if (i == 1) {
            return 10;
        }
        if (i == 3 || i == 9) {
            return 15;
        }
        if (i == 15) {
            return 10;
        }
        if (i != 26) {
            return i != 31 ? 0 : 10;
        }
        return 15;
    }

    static {
        new HashMap();
    }
}
