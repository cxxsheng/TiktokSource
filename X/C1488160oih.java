package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488160oih {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Drawable LIZLLL;
    public final int LJ;
    public final Drawable LJFF;
    public final Drawable LJI;

    public C1488160oih() {
        this(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1488160oih(int i) {
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061eb1);
        int iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f061eb5);
        C1621630sBy.LJ(R.color.__res_0x7f061eb0);
        int iLJ3 = C1621630sBy.LJ(R.color.__res_0x7f061eb5);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08607f);
        int iLJ4 = C1621630sBy.LJ(R.color.__res_0x7f061eae);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08608c);
        Drawable drawableLJIIJJI3 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868a1);
        C1621630sBy.LJ(R.color.__res_0x7f061eb7);
        this(iLJ, iLJ2, iLJ3, drawableLJIIJJI, iLJ4, drawableLJIIJJI2, drawableLJIIJJI3);
    }

    public C1488160oih(int i, int i2, int i3, Drawable auditingBgDrawable, int i4, Drawable auditFailedBgDrawable, Drawable arrowDrawable) {
        Intrinsics.checkNotNullParameter(auditingBgDrawable, "auditingBgDrawable");
        Intrinsics.checkNotNullParameter(auditFailedBgDrawable, "auditFailedBgDrawable");
        Intrinsics.checkNotNullParameter(arrowDrawable, "arrowDrawable");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = auditingBgDrawable;
        this.LJ = i4;
        this.LJFF = auditFailedBgDrawable;
        this.LJI = arrowDrawable;
    }
}
