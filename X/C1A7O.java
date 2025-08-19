package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1A7O, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7O {
    public final List<String> LIZ = new ArrayList(20);

    public final C1A7S LIZLLL() {
        return new C1A7S(this);
    }

    public final void LIZIZ(String str) {
        int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR, 1);
        if (iIndexOf != -1) {
            LIZJ(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } else if (str.startsWith(Constants.COLON_SEPARATOR)) {
            LIZJ("", str.substring(1));
        } else {
            LIZJ("", str);
        }
    }

    public final void LJFF(String str) {
        int i = 0;
        while (i < ((ArrayList) this.LIZ).size()) {
            if (str.equalsIgnoreCase((String) ((ArrayList) this.LIZ).get(i))) {
                ((ArrayList) this.LIZ).remove(i);
                ((ArrayList) this.LIZ).remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public final void LIZ(String str, String str2) {
        LJ(str, str2);
        LIZJ(str, str2);
    }

    public final void LIZJ(String str, String str2) {
        ((ArrayList) this.LIZ).add(str);
        ((ArrayList) this.LIZ).add(str2.trim());
    }

    public static void LJ(String str, String str2) {
        if (str != null) {
            if (!str.isEmpty()) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= 31 || cCharAt >= 127) {
                        throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                    }
                }
                if (str2 != null) {
                    int length2 = str2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        char cCharAt2 = str2.charAt(i2);
                        if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                            throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str2));
                        }
                    }
                    return;
                }
                throw new IllegalArgumentException("value == null");
            }
            throw new IllegalArgumentException("name is empty");
        }
        throw new IllegalArgumentException("name == null");
    }
}
