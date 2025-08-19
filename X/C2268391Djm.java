package X;

import com.lynx.animax.ui.ObjectFit;

/* renamed from: X.1Djm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268391Djm {
    public static ObjectFit LIZ(String str) {
        ObjectFit objectFit = ObjectFit.CONTAIN;
        if ("cover".equals(str)) {
            return ObjectFit.COVER;
        }
        if ("center".equals(str)) {
            return ObjectFit.CENTER;
        }
        if (!"fill".equals(str)) {
            return objectFit;
        }
        return ObjectFit.FILL;
    }
}
