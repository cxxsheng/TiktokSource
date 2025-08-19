package X;

import androidx.compose.animation.core.RepeatMode;

/* renamed from: X.0Ey6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386030Ey6 {
    public static C386080EyB LIZ(InterfaceC386140EyH interfaceC386140EyH, RepeatMode repeatMode, int i) {
        long j;
        if ((i & 2) != 0) {
            repeatMode = RepeatMode.Restart;
        }
        if ((i & 4) != 0) {
            j = 0;
        } else {
            j = 0;
        }
        return new C386080EyB(interfaceC386140EyH, repeatMode, j);
    }

    public static C386310EyY LIZIZ(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new C386310EyY(obj, f, f2);
    }

    public static C386070EyA LIZJ(int i, int i2, C0ESX c0esx, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            c0esx = C370850EZc.LIZ;
        }
        return new C386070EyA(i, i2, c0esx);
    }
}
