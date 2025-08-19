package X;

import android.text.TextUtils;
import android.util.Pair;

/* renamed from: X.0LvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562600LvD {
    public static AbstractC1023460cdB LIZ;
    public static Pair<String, AbstractC1023460cdB> LIZIZ;
    public static AbstractC1023460cdB LIZJ;

    public static void LIZIZ(AbstractC1023460cdB abstractC1023460cdB) {
        LIZ = abstractC1023460cdB;
    }

    public static AbstractC1023460cdB LIZ(String str) {
        Pair<String, AbstractC1023460cdB> pair = LIZIZ;
        if (pair != null && TextUtils.equals((CharSequence) pair.first, str)) {
            return (AbstractC1023460cdB) LIZIZ.second;
        }
        return null;
    }
}
