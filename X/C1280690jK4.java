package X;

import android.net.Uri;
import java.util.Locale;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280690jK4 {
    public final Uri LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;

    public final boolean LIZJ() {
        LIZLLL();
        if (this.LIZLLL < this.LIZIZ.length() && this.LIZIZ.charAt(this.LIZLLL) == '=') {
            this.LIZLLL++;
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        while (this.LIZLLL < this.LIZIZ.length()) {
            if (this.LIZIZ.charAt(this.LIZLLL) != ' ' && this.LIZIZ.charAt(this.LIZLLL) != '\t') {
                return;
            } else {
                this.LIZLLL++;
            }
        }
    }

    public final int LIZ(Character[] chArr) {
        int length = this.LIZIZ.length();
        for (int i = this.LIZLLL; i < length; i++) {
            if (ArraysKt___ArraysKt.indexOf(chArr, Character.valueOf(this.LIZIZ.charAt(i))) != -1) {
                return i;
            }
        }
        return this.LIZIZ.length();
    }

    public final String LIZIZ(boolean z) {
        String str;
        String strSubstring;
        LIZLLL();
        int iLIZ = LIZ(C1280670jK2.LIZ);
        if (z) {
            str = this.LIZJ;
        } else {
            str = this.LIZIZ;
        }
        int i = this.LIZLLL;
        if (i < iLIZ) {
            strSubstring = str.substring(i, iLIZ);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        this.LIZLLL = iLIZ;
        return strSubstring;
    }

    public C1280690jK4(Uri uri, String input) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(input, "input");
        this.LIZ = uri;
        this.LIZIZ = input;
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = input.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.LIZJ = lowerCase;
    }
}
