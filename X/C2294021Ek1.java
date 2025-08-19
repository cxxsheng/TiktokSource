package X;

import android.os.Build;
import android.text.StaticLayout;

/* renamed from: X.1Ek1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294021Ek1 implements C0FQ1 {
    @Override // X.C0FQ1
    public StaticLayout LIZ(C2294031Ek2 c2294031Ek2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c2294031Ek2.LIZ, c2294031Ek2.LIZIZ, c2294031Ek2.LIZJ, c2294031Ek2.LIZLLL, c2294031Ek2.LJ);
        builderObtain.setTextDirection(c2294031Ek2.LJFF);
        builderObtain.setAlignment(c2294031Ek2.LJI);
        builderObtain.setMaxLines(c2294031Ek2.LJII);
        builderObtain.setEllipsize(c2294031Ek2.LJIIIIZZ);
        builderObtain.setEllipsizedWidth(c2294031Ek2.LJIIIZ);
        builderObtain.setLineSpacing(c2294031Ek2.LJIIJJI, c2294031Ek2.LJIIJ);
        builderObtain.setIncludePad(c2294031Ek2.LJIILIIL);
        builderObtain.setBreakStrategy(c2294031Ek2.LJIILL);
        builderObtain.setHyphenationFrequency(c2294031Ek2.LJIJ);
        builderObtain.setIndents(c2294031Ek2.LJIJI, c2294031Ek2.LJIJJ);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            C1CUB.LIZ(builderObtain, c2294031Ek2.LJIIL);
            if (i >= 28) {
                C1CUC.LIZ(builderObtain, c2294031Ek2.LJIILJJIL);
                if (i >= 33) {
                    C393920FPv.LIZIZ(builderObtain, c2294031Ek2.LJIILLIIL, c2294031Ek2.LJIIZILJ);
                }
            }
        }
        return builderObtain.build();
    }
}
