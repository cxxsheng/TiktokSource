package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2282291EEu {
    public final C1ED0 LIZ;
    public int LIZIZ;

    public C2282291EEu(C1ED0 behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.LIZ = behavior;
        this.LIZIZ = 1;
    }

    public void LIZ(int i) {
        if (i != 3) {
            if (i != 5) {
                if (i != 3) {
                    if (i == 4) {
                        int i2 = this.LIZIZ;
                        if (i2 == 1 || i2 == 3) {
                            this.LIZ.LIZLLL(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                this.LIZ.setSkipCollapsed(false);
                return;
            }
        } else {
            int i3 = this.LIZIZ;
            if (i3 == 3 || i3 == 2) {
                this.LIZ.setSkipCollapsed(true);
            }
        }
        this.LIZ.LIZLLL(false);
    }
}
