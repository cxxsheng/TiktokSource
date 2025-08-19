package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134117gO {
    public static final AbstractC21137117gs LIZ(AbstractC21135017gX<? extends Object> abstractC21135017gX) {
        int i;
        Intrinsics.checkNotNullParameter(abstractC21135017gX, "<this>");
        if (abstractC21135017gX instanceof C21134317gQ) {
            C21136117gi c21136117gi = new C21136117gi();
            C21134317gQ c21134317gQ = (C21134317gQ) abstractC21135017gX;
            c21136117gi.LJIIJ(c21134317gQ.LIZ);
            c21136117gi.LJIIJJI(c21134317gQ.LIZIZ);
            c21136117gi.LJIIL(c21134317gQ.LIZJ);
            c21136117gi.LJIILIIL(c21134317gQ.LIZLLL.getType());
            return c21136117gi;
        }
        if (abstractC21135017gX instanceof C21134217gP) {
            C21136217gj c21136217gj = new C21136217gj();
            C21134217gP c21134217gP = (C21134217gP) abstractC21135017gX;
            c21136217gj.LJIIJ(c21134217gP.LIZ);
            c21136217gj.LJIIL(c21134217gP.LIZIZ);
            c21136217gj.LJIIJJI(c21134217gP.LIZJ.getType());
            return c21136217gj;
        }
        if (abstractC21135017gX instanceof C21134417gR) {
            C21136217gj c21136217gj2 = new C21136217gj();
            C21134417gR c21134417gR = (C21134417gR) abstractC21135017gX;
            c21136217gj2.LJIIJ(c21134417gR.LIZ);
            C958660awf c958660awf = c21134417gR.LIZIZ;
            Intrinsics.checkNotNullParameter(c958660awf, "<this>");
            C21136317gk c21136317gk = new C21136317gk();
            c21136317gk.LJII(c958660awf.LIZ);
            c21136317gk.LJIIIZ(c958660awf.LIZIZ);
            c21136317gk.LJIIIIZZ(c958660awf.LIZJ);
            c21136217gj2.LJIILIIL(c21136317gk);
            return c21136217gj2;
        }
        if (abstractC21135017gX instanceof C21134517gS) {
            C21136517gm c21136517gm = new C21136517gm();
            C21134517gS c21134517gS = (C21134517gS) abstractC21135017gX;
            c21136517gm.LJIIIIZZ(c21134517gS.LIZ);
            if (c21134517gS.LIZIZ) {
                i = 2;
            } else {
                i = 0;
            }
            if (c21134517gS.LIZJ) {
                i |= 1;
            }
            c21136517gm.LJIIIZ(i);
            return c21136517gm;
        }
        if (abstractC21135017gX instanceof C21134617gT) {
            throw new UnsupportedOperationException();
        }
        throw new NoWhenBranchMatchedException();
    }
}
