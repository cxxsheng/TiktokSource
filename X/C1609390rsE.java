package X;

import android.animation.TimeInterpolator;
import android.view.animation.AccelerateDecelerateInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1609390rsE {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final TimeInterpolator LJI;
    public final TimeInterpolator LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final TimeInterpolator LJIILJJIL;
    public final long LJIILL;

    public C1609390rsE(int i, int i2, float f, float f2, float f3, TimeInterpolator avatarPathInterpolator, TimeInterpolator avatarAlphaInterpolator, TimeInterpolator normalPathInterpolator, int i3) {
        float f4;
        int i4;
        long j;
        i = (i3 & 1) != 0 ? C1608980rrZ.LIZ : i;
        i2 = (i3 & 2) != 0 ? C1608980rrZ.LIZ : i2;
        f = (i3 & 4) != 0 ? 0.6f : f;
        if ((i3 & 8) != 0) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        f2 = (i3 & 16) != 0 ? 0.0f : f2;
        f3 = (i3 & 32) != 0 ? 0.0f : f3;
        avatarPathInterpolator = (i3 & 64) != 0 ? new AccelerateDecelerateInterpolator() : avatarPathInterpolator;
        avatarAlphaInterpolator = (i3 & 128) != 0 ? new AccelerateDecelerateInterpolator() : avatarAlphaInterpolator;
        if ((i3 & 256) != 0) {
            i4 = C1608980rrZ.LIZIZ;
        } else {
            i4 = 0;
        }
        int i5 = (i3 & 512) != 0 ? C1608980rrZ.LIZIZ : 0;
        normalPathInterpolator = (i3 & 16384) != 0 ? new AccelerateDecelerateInterpolator() : normalPathInterpolator;
        if ((i3 & 32768) != 0) {
            j = 1000;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(avatarPathInterpolator, "avatarPathInterpolator");
        Intrinsics.checkNotNullParameter(avatarAlphaInterpolator, "avatarAlphaInterpolator");
        Intrinsics.checkNotNullParameter(normalPathInterpolator, "normalPathInterpolator");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f4;
        this.LJ = f2;
        this.LJFF = f3;
        this.LJI = avatarPathInterpolator;
        this.LJII = avatarAlphaInterpolator;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = i5;
        this.LJIIJ = 0.0f;
        this.LJIIJJI = 0.0f;
        this.LJIIL = 0.0f;
        this.LJIILIIL = 0.0f;
        this.LJIILJJIL = normalPathInterpolator;
        this.LJIILL = j;
    }
}
