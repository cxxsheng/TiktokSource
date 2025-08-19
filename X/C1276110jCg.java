package X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;

/* renamed from: X.0jCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276110jCg {
    public static volatile boolean LIZ;
    public static final Object LIZIZ = new Object();
    public static TypedValue LIZJ = new TypedValue();
    public static InterfaceC1276080jCd LIZLLL;

    public static void LIZIZ(TypedValue typedValue) {
        synchronized (LIZIZ) {
            if (LIZJ == null) {
                LIZJ = typedValue;
            }
        }
    }

    public static void LIZ(Drawable drawable, int i, Resources resources) {
        InterfaceC1276080jCd interfaceC1276080jCd;
        TypedValue typedValue;
        if (LIZ && (interfaceC1276080jCd = LIZLLL) != null && (drawable instanceof BitmapDrawable)) {
            synchronized (LIZIZ) {
                typedValue = LIZJ;
                if (typedValue != null) {
                    LIZJ = null;
                } else {
                    typedValue = null;
                }
            }
            if (typedValue == null) {
                typedValue = new TypedValue();
            }
            try {
                resources.getValue(i, typedValue, true);
                int i2 = typedValue.assetCookie;
                int i3 = typedValue.data;
                int i4 = typedValue.density;
                CharSequence charSequence = typedValue.string;
                LIZIZ(typedValue);
                ((C1276050jCa) interfaceC1276080jCd).LIZ(i, i2, i3, i4, charSequence);
            } catch (Throwable th) {
                LIZIZ(typedValue);
                throw th;
            }
        }
    }
}
