package X;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;

/* renamed from: X.0FCP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCP {
    public static final Typeface LIZ(Typeface typeface, Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (typeface == null) {
                return null;
            }
            throw null;
        }
        return typeface;
    }
}
