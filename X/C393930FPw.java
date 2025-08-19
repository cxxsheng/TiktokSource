package X;

import android.text.Layout;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393930FPw {
    public final Layout LIZ;
    public final List<Integer> LIZIZ;
    public final List<Bidi> LIZJ;
    public final boolean[] LIZLLL;
    public char[] LJ;

    public C393930FPw(Layout layout) {
        this.LIZ = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(this.LIZ.getText(), '\n', length, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                length = this.LIZ.getText().length();
            } else {
                length = iIndexOf$default + 1;
            }
            arrayList.add(Integer.valueOf(length));
        } while (length < this.LIZ.getText().length());
        this.LIZIZ = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.LIZJ = arrayList2;
        this.LIZLLL = new boolean[this.LIZIZ.size()];
        this.LIZIZ.size();
    }

    public final float LIZ(int i, boolean z) {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, this.LIZ.getLineEnd(this.LIZ.getLineForOffset(i)));
        if (z) {
            return this.LIZ.getPrimaryHorizontal(iCoerceAtMost);
        }
        return this.LIZ.getSecondaryHorizontal(iCoerceAtMost);
    }

    public final int LIZJ(int i, int i2) {
        while (i > i2) {
            char cCharAt = this.LIZ.getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760) {
                if (Intrinsics.compare((int) cCharAt, 8192) >= 0 && Intrinsics.compare((int) cCharAt, 8202) <= 0) {
                    if (cCharAt == 8199) {
                        break;
                    }
                } else if (cCharAt != 8287 && cCharAt != 12288) {
                    break;
                }
            }
            i--;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZIZ(int r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C393930FPw.LIZIZ(int, boolean, boolean):float");
    }
}
