package X;

import android.text.TextUtils;
import io.noties.markwon.image.ImageSize;

/* renamed from: X.1Fwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327481Fwt implements InterfaceC2327511Fww {
    public final AbstractC2327501Fwv LIZ;

    public C2327481Fwt(C2327491Fwu c2327491Fwu) {
        this.LIZ = c2327491Fwu;
    }

    public static ImageSize.Dimension LIZ(String str) throws NumberFormatException {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        int i = length - 1;
        for (int i2 = i; i2 > -1; i2--) {
            if (Character.isDigit(str.charAt(i2))) {
                int i3 = i2 + 1;
                try {
                    float f = Float.parseFloat(str.substring(0, i3));
                    if (i2 == i) {
                        strSubstring = null;
                    } else {
                        strSubstring = str.substring(i3, length);
                    }
                    return new ImageSize.Dimension(f, strSubstring);
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
        }
        return null;
    }
}
