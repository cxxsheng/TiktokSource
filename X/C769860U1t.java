package X;

import android.text.InputFilter;
import android.text.Spanned;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;

/* renamed from: X.0U1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769860U1t implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String string;
        String string2;
        if (spanned == null || (string = spanned.toString()) == null) {
            string = "";
        }
        int iLIZ = C769870U1u.LIZ(string);
        if (charSequence == null || (string2 = charSequence.toString()) == null) {
            string2 = "";
        }
        int iLIZ2 = C769870U1u.LIZ(string2);
        if (i < i2) {
            if (iLIZ >= 20) {
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), "字数已达上限，不可再继续输入");
                return "";
            }
            if (iLIZ + iLIZ2 > 20) {
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), "字数已达上限，不可再继续输入");
                return "";
            }
            return null;
        }
        return null;
    }
}
