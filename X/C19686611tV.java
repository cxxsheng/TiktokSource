package X;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19686611tV {
    public final int LIZ;
    public final int LIZIZ;
    public final C19686711tW LIZJ;
    public final C19686711tW LIZLLL;

    public final int LIZ(float f) {
        if (Intrinsics.areEqual(this.LIZJ, this.LIZLLL)) {
            return this.LIZ;
        }
        if (f <= 0.0f) {
            return this.LIZ;
        }
        if (f >= 1.0f) {
            return this.LIZIZ;
        }
        C19686711tW c19686711tW = this.LIZJ;
        int i = c19686711tW.LIZLLL;
        C19686711tW c19686711tW2 = this.LIZLLL;
        return Color.argb((int) (i + ((c19686711tW2.LIZLLL - i) * f)), (int) (c19686711tW.LIZ + ((c19686711tW2.LIZ - r2) * f)), (int) (c19686711tW.LIZIZ + ((c19686711tW2.LIZIZ - r2) * f)), (int) (c19686711tW.LIZJ + ((c19686711tW2.LIZJ - r2) * f)));
    }

    public C19686611tV(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = new C19686711tW((i >> 16) & 255, (i >> 8) & 255, i & 255, (i >> 24) & 255);
        this.LIZLLL = new C19686711tW((i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255, (i2 >> 24) & 255);
    }
}
