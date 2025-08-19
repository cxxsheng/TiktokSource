package X;

import android.widget.FrameLayout;

/* renamed from: X.0QHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672110QHu {
    public boolean LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public FrameLayout.LayoutParams LJIIIIZZ;
    public FrameLayout.LayoutParams LJIIIZ;
    public boolean LJIIJ;
    public final boolean LJIIJJI = true;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;

    public static boolean LIZ(FrameLayout.LayoutParams layoutParams, FrameLayout.LayoutParams layoutParams2) {
        if (layoutParams == null && layoutParams2 == null) {
            return true;
        }
        if (layoutParams != null && layoutParams2 != null && layoutParams.width == layoutParams2.width && layoutParams.height == layoutParams2.height && layoutParams.leftMargin == layoutParams2.leftMargin && layoutParams.topMargin == layoutParams2.topMargin && layoutParams.rightMargin == layoutParams2.rightMargin && layoutParams.bottomMargin == layoutParams2.bottomMargin) {
            return true;
        }
        return false;
    }
}
