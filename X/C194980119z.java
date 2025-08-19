package X;

import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.119z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194980119z {
    public static volatile C194980119z LIZJ;
    public InterfaceC381620Eqz LIZ;
    public Locale LIZIZ = C0IFD.LIZ();

    public static C194980119z LIZ() {
        C194980119z c194980119z;
        C194980119z c194980119z2 = LIZJ;
        if (c194980119z2 == null) {
            synchronized (C194980119z.class) {
                c194980119z = new C194980119z();
                LIZJ = c194980119z;
            }
            return c194980119z;
        }
        return c194980119z2;
    }

    public C194980119z() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(this.LIZIZ);
        if (Build.VERSION.SDK_INT > 24) {
            if (this.LIZIZ.getLanguage().equals(Locale.CHINESE.getLanguage())) {
                this.LIZ = new C11A1(arrayList) { // from class: X.11A0
                    @Override // X.C11A1
                    public final int LIZLLL(int i, String str) {
                        int iLIZJ = LIZJ(str.substring(i, i + 1));
                        char cCharAt = str.charAt(i);
                        if (i != 0 && Character.isLowerCase(cCharAt)) {
                            iLIZJ += 26;
                        }
                        if (iLIZJ == -1) {
                            if (Character.isDigit(cCharAt)) {
                                return (((this.LIZIZ + 1) + cCharAt) - 48) + 26;
                            }
                            if (C194978119x.LJIIJ(cCharAt)) {
                                return this.LIZIZ + 1 + 36;
                            }
                            if (C194978119x.LJII(str.substring(i))) {
                                return 99;
                            }
                            return this.LIZIZ + 1 + 37;
                        }
                        return iLIZJ;
                    }
                };
                return;
            }
            if (this.LIZIZ.getLanguage().equals(Locale.ENGLISH.getLanguage())) {
                this.LIZ = new C11A1(arrayList) { // from class: X.11A0
                    @Override // X.C11A1
                    public final int LIZLLL(int i, String str) {
                        int iLIZJ = LIZJ(str.substring(i, i + 1));
                        char cCharAt = str.charAt(i);
                        if (i != 0 && Character.isLowerCase(cCharAt)) {
                            iLIZJ += 26;
                        }
                        if (iLIZJ == -1) {
                            if (Character.isDigit(cCharAt)) {
                                return (((this.LIZIZ + 1) + cCharAt) - 48) + 26;
                            }
                            if (C194978119x.LJIIJ(cCharAt)) {
                                return this.LIZIZ + 1 + 36;
                            }
                            if (C194978119x.LJII(str.substring(i))) {
                                return 99;
                            }
                            return this.LIZIZ + 1 + 37;
                        }
                        return iLIZJ;
                    }
                };
                return;
            }
            if (this.LIZIZ.getLanguage().equals(Locale.JAPANESE.getLanguage())) {
                arrayList.add(Locale.CHINESE);
                this.LIZ = new C11A1(arrayList) { // from class: X.11A2
                    @Override // X.C11A1
                    public final int LIZJ(String str) {
                        if (TextUtils.isEmpty(str)) {
                            return -1;
                        }
                        int iLIZJ = super.LIZJ(str);
                        if (iLIZJ == -1) {
                            return super.LIZJ(C194978119x.LJ(str));
                        }
                        return iLIZJ;
                    }
                };
                return;
            } else if (this.LIZIZ.getLanguage().equals(Locale.KOREAN.getLanguage())) {
                this.LIZ = new C11A1(arrayList) { // from class: X.11A3
                };
                return;
            } else {
                this.LIZ = new C11A1(arrayList);
                return;
            }
        }
        this.LIZ = new InterfaceC381620Eqz() { // from class: X.119y
            public final boolean LIZ;

            {
                boolean z;
                if (!TextUtils.equals(Locale.getDefault().getLanguage(), Locale.CHINESE.getLanguage()) && !TextUtils.equals(Locale.getDefault().getLanguage(), Locale.ENGLISH.getLanguage())) {
                    z = false;
                } else {
                    z = true;
                }
                this.LIZ = z;
            }

            @Override // X.InterfaceC381620Eqz
            public final String LIZIZ(String str) {
                return C194978119x.LIZLLL(str, "#", this.LIZ);
            }

            @Override // X.InterfaceC381620Eqz
            public final String LIZ(String str) {
                int iCharAt;
                if (TextUtils.isEmpty(str)) {
                    return "0";
                }
                StringBuilder sb = new StringBuilder();
                int i = 0;
                int i2 = 0;
                do {
                    if (i2 < str.length()) {
                        char cCharAt = str.charAt(i2);
                        if (Character.isUpperCase(cCharAt)) {
                            iCharAt = str.charAt(i2) - 'A';
                        } else if (Character.isLowerCase(cCharAt)) {
                            iCharAt = (str.charAt(i2) - 'a') + 26;
                            if (i2 == 0) {
                                iCharAt -= 26;
                            }
                        } else if (Character.isDigit(cCharAt)) {
                            iCharAt = (str.charAt(i2) - '0') + 52;
                        } else {
                            if (C194978119x.LJIIJ(cCharAt)) {
                                iCharAt = 62;
                            } else if (C194978119x.LJII(str.substring(i2))) {
                                iCharAt = 64;
                                i2++;
                            } else {
                                iCharAt = 63;
                            }
                            sb.append(String.valueOf(iCharAt));
                            i++;
                            i2++;
                        }
                        if (iCharAt >= 10) {
                            if (iCharAt == 64) {
                                i2++;
                            }
                        }
                        sb.append(String.valueOf(iCharAt));
                        i++;
                        i2++;
                    } else {
                        iCharAt = 0;
                    }
                    sb.append("0");
                    sb.append(String.valueOf(iCharAt));
                    i++;
                    i2++;
                } while (i < 12);
                return sb.toString();
            }
        };
    }
}
