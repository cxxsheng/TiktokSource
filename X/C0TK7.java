package X;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;

/* renamed from: X.0TK7, reason: invalid class name */
/* loaded from: classes11.dex */
public class C0TK7 implements InputFilter {
    public boolean a;
    public final int b;
    public final int c;
    public C0TK8 d;
    public boolean e;

    public int LIZ() {
        return 0;
    }

    public C0TK7(int i) {
        this.b = i;
        this.c = R.string.__res_0x7f117ac2;
    }

    public C0TK7(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int iLIZ = (this.b - LIZ()) - (spanned.length() - (i4 - i3));
        if (iLIZ <= 0) {
            if (!TextUtils.isEmpty(charSequence)) {
                C0TK8 c0tk8 = this.d;
                if (c0tk8 != null) {
                    c0tk8.LIZ();
                }
                if (!this.e) {
                    CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), C0QWZ.LIZ().getResources().getString(this.c, Integer.valueOf(this.b)));
                }
                this.a = true;
            }
            return "";
        }
        if (iLIZ >= i2 - i) {
            return null;
        }
        int i5 = iLIZ + i;
        if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
            C0TK8 c0tk82 = this.d;
            if (c0tk82 != null) {
                c0tk82.LIZ();
            }
            CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), C0QWZ.LIZ().getResources().getString(this.c, Integer.valueOf(this.b)));
            this.a = true;
            return "";
        }
        if (!this.e) {
            CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), C0QWZ.LIZ().getResources().getString(this.c, Integer.valueOf(this.b)));
        }
        C0TK8 c0tk83 = this.d;
        if (c0tk83 != null) {
            c0tk83.LIZ();
        }
        this.a = true;
        return charSequence.subSequence(i, i5);
    }
}
