package X;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FMF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMF extends AbstractC392790FLm {
    public static C0FMF LIZLLL;
    public BreakIterator LIZJ;

    public C0FMF(Locale locale) {
        this.LIZJ = BreakIterator.getCharacterInstance(locale);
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

    @Override // X.C0FN8
    public final int[] LIZ(int i) {
        int length = LIZLLL().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        do {
            BreakIterator breakIterator = this.LIZJ;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            if (!breakIterator.isBoundary(i)) {
                BreakIterator breakIterator2 = this.LIZJ;
                if (breakIterator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator2 = null;
                }
                i = breakIterator2.preceding(i);
            } else {
                BreakIterator breakIterator3 = this.LIZJ;
                if (breakIterator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator3 = null;
                }
                int iPreceding = breakIterator3.preceding(i);
                if (iPreceding == -1) {
                    return null;
                }
                return LIZJ(iPreceding, i);
            }
        } while (i != -1);
        return null;
    }

    @Override // X.C0FN8
    public final int[] LIZIZ(int i) {
        int length = LIZLLL().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        do {
            BreakIterator breakIterator = this.LIZJ;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            if (!breakIterator.isBoundary(i)) {
                BreakIterator breakIterator2 = this.LIZJ;
                if (breakIterator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator2 = null;
                }
                i = breakIterator2.following(i);
            } else {
                BreakIterator breakIterator3 = this.LIZJ;
                if (breakIterator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator3 = null;
                }
                int iFollowing = breakIterator3.following(i);
                if (iFollowing == -1) {
                    return null;
                }
                return LIZJ(i, iFollowing);
            }
        } while (i != -1);
        return null;
    }
}
