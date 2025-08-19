package X;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FME, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FME extends AbstractC392790FLm {
    public static C0FME LIZLLL;
    public BreakIterator LIZJ;

    public C0FME(Locale locale) {
        this.LIZJ = BreakIterator.getWordInstance(locale);
    }

    public final void LJ(String str) {
        this.LIZ = str;
        BreakIterator breakIterator = this.LIZJ;
        if (breakIterator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    public final boolean LJFF(int i) {
        if (i > 0 && LJI(i - 1)) {
            if (i == LIZLLL().length() || !LJI(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI(int i) {
        if (i >= 0 && i < LIZLLL().length()) {
            return Character.isLetterOrDigit(LIZLLL().codePointAt(i));
        }
        return false;
    }

    @Override // X.C0FN8
    public final int[] LIZ(int i) {
        int length = LIZLLL().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && !LJI(i - 1) && !LJFF(i)) {
            BreakIterator breakIterator = this.LIZJ;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i = breakIterator.preceding(i);
            if (i == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.LIZJ;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i);
        if (iPreceding == -1 || !LJI(iPreceding) || (iPreceding != 0 && LJI(iPreceding - 1))) {
            return null;
        }
        return LIZJ(iPreceding, i);
    }

    @Override // X.C0FN8
    public final int[] LIZIZ(int i) {
        if (LIZLLL().length() <= 0 || i >= LIZLLL().length()) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (!LJI(i) && (!LJI(i) || (i != 0 && LJI(i - 1)))) {
            BreakIterator breakIterator = this.LIZJ;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i = breakIterator.following(i);
            if (i == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.LIZJ;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i);
        if (iFollowing == -1 || !LJFF(iFollowing)) {
            return null;
        }
        return LIZJ(i, iFollowing);
    }
}
