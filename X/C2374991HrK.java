package X;

/* renamed from: X.1HrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2374991HrK extends C2374981HrJ {
    public C2374991HrK() {
        super("", null, null);
    }

    @Override // X.C2374981HrJ
    public final boolean LIZIZ(char c, char c2) {
        return C2374881Hr9.LIZIZ(c, c2);
    }

    public C2374991HrK(String str, String str2, C2374981HrJ c2374981HrJ) {
        super(str, str2, c2374981HrJ);
    }

    @Override // X.C2374981HrJ
    public final C2374981HrJ LIZLLL(String str, String str2, C2374981HrJ c2374981HrJ) {
        return new C2374991HrK(str, str2, c2374981HrJ);
    }

    @Override // X.C2374981HrJ
    public final boolean LJ(int i, int i2, CharSequence charSequence) {
        int length = this.LIZ.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length > 0) {
                int i5 = i3 + 1;
                char cCharAt = this.LIZ.charAt(i3);
                int i6 = i + 1;
                if (!C2374881Hr9.LIZIZ(cCharAt, charSequence.charAt(i))) {
                    return false;
                }
                i = i6;
                length = i4;
                i3 = i5;
            } else {
                return true;
            }
        }
    }
}
