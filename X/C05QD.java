package X;

import android.text.InputFilter;
import android.text.Spanned;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QD, reason: invalid class name */
/* loaded from: classes23.dex */
public class C05QD implements InputFilter {
    public final int a;

    public C05QD(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        Intrinsics.checkNotNullParameter(source, "source");
        int i5 = this.a;
        if (spanned != null) {
            length = spanned.length();
        } else {
            length = 0;
        }
        int i6 = i5 - (length - (i4 - i3));
        if (i6 <= 0) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111211), 0, 12);
            return "";
        }
        if (i6 >= i2 - i) {
            return null;
        }
        int i7 = i6 + i;
        C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111211), 0, 12);
        int i8 = i7 - 1;
        if (Character.isHighSurrogate(source.charAt(i8))) {
            if (i8 == i) {
                return "";
            }
            i7 = i8;
        }
        return source.subSequence(i, i7);
    }
}
