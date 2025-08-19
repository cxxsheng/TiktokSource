package X;

import android.graphics.Typeface;
import com.ttreader.tttext.dyreader.TTTextDefinition;

/* renamed from: X.1Bt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223201Bt5 {
    public Typeface LIZ;
    public TTTextDefinition.FontWeight LIZIZ = TTTextDefinition.FontWeight.kNormal_400;
    public TTTextDefinition.FontStyle LIZJ = TTTextDefinition.FontStyle.kNormal;

    public final int hashCode() {
        int iHashCode;
        int i = 1;
        Object[] objArr = {this.LIZ, this.LIZIZ, this.LIZJ};
        int i2 = 0;
        do {
            Object obj = objArr[i2];
            int i3 = i * 31;
            if (obj == null) {
                iHashCode = 0;
            } else {
                iHashCode = obj.hashCode();
            }
            i = i3 + iHashCode;
            i2++;
        } while (i2 < 3);
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2223201Bt5.class != obj.getClass()) {
            return false;
        }
        C2223201Bt5 c2223201Bt5 = (C2223201Bt5) obj;
        if (this.LIZIZ == c2223201Bt5.LIZIZ && this.LIZJ == c2223201Bt5.LIZJ) {
            Typeface typeface = this.LIZ;
            Typeface typeface2 = c2223201Bt5.LIZ;
            if (typeface == null) {
                if (typeface2 == null) {
                    return true;
                }
                return false;
            }
            if (typeface.equals(typeface2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
