package X;

import android.view.animation.Animation;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588619Ub {
    public static C21588719Uc LIZ(C21588719Uc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C21588519Ua c21588519Ua = new C21588519Ua(config.LIZ, config.LIZIZ, config.LIZJ);
        int i = config.LIZLLL;
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LIZLLL = i;
        c21588719Uc.LJ = config.LJ;
        c21588719Uc.LJFF = config.LJFF;
        c21588719Uc.LJI = config.LJI;
        c21588719Uc.LJII = config.LJII;
        c21588519Ua.LIZJ(config.LJIILLIIL);
        long j = config.LJIIJ;
        C21588719Uc c21588719Uc2 = c21588519Ua.LIZ;
        c21588719Uc2.LJIIJ = j;
        c21588719Uc2.LJIIJJI = config.LJIIJJI;
        c21588719Uc2.LJIIIIZZ = config.LJIIIIZZ;
        c21588719Uc2.LJIIIZ = config.LJIIIZ;
        Interpolator interpolator = config.LJIIL;
        if (interpolator != null) {
            c21588519Ua.LIZIZ(interpolator);
        }
        Interpolator interpolator2 = config.LJIILIIL;
        if (interpolator2 != null) {
            c21588519Ua.LIZ(interpolator2);
        }
        Animation.AnimationListener animationListener = config.LJIILJJIL;
        if (animationListener != null) {
            c21588519Ua.LIZ.LJIILJJIL = animationListener;
        }
        Animation.AnimationListener animationListener2 = config.LJIILL;
        if (animationListener2 != null) {
            c21588519Ua.LIZ.LJIILL = animationListener2;
        }
        Aweme aweme = config.LJIIZILJ;
        if (aweme != null) {
            c21588519Ua.LIZ.LJIIZILJ = aweme;
        }
        return c21588519Ua.LIZ;
    }
}
