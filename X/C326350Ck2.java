package X;

import com.bytedance.android.ec.core.imagex.ImageSettings;

/* renamed from: X.0Ck2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326350Ck2 {
    public static int LIZ(int i) {
        ImageSettings.INSTANCE.getClass();
        int iIntValue = ((Number) ImageSettings.LJIIIIZZ.getValue()).intValue();
        if (i <= 0) {
            return 0;
        }
        if (i % iIntValue == 0) {
            return i;
        }
        return ((i / iIntValue) * iIntValue) + iIntValue;
    }
}
