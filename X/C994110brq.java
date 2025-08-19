package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;

/* renamed from: X.0brq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994110brq {
    public static final C994120brr LIZ(C992170boi c992170boi, int i, int i2, int i3) {
        int iIntValue;
        if (c992170boi == null) {
            return null;
        }
        C994120brr c994120brr = new C994120brr();
        GuessLikeBizData guessLikeBizDataLJJI = c992170boi.LJJI();
        if (guessLikeBizDataLJJI != null) {
            c994120brr.LJIIIZ(guessLikeBizDataLJJI.getRoomId());
            c994120brr.LJII(guessLikeBizDataLJJI.getPoiId());
            c994120brr.LJIIIIZZ(guessLikeBizDataLJJI.getProductId());
            c994120brr.LJI(guessLikeBizDataLJJI.getPoiBrand());
            c994120brr.LJIIJJI(guessLikeBizDataLJJI.getTypeCodeL1());
            c994120brr.LJIIL(guessLikeBizDataLJJI.getTypeCodeL2());
            c994120brr.LJIILIIL(guessLikeBizDataLJJI.getTypeCodeL3());
            c994120brr.LJFF(guessLikeBizDataLJJI.getVideoId());
            c994120brr.LIZJ(guessLikeBizDataLJJI.getAuthorId());
        }
        Integer numLJJII = c992170boi.LJJII();
        if (numLJJII != null) {
            iIntValue = numLJJII.intValue();
        } else {
            iIntValue = 0;
        }
        c994120brr.LJ(iIntValue);
        c994120brr.LIZLLL(i2);
        c994120brr.LJIIJ(i);
        c994120brr.LIZIZ(i3);
        return c994120brr;
    }
}
