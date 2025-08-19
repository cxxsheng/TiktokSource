package X;

import androidx.core.text.TextUtilsCompat;
import java.util.Locale;

/* renamed from: X.1CN5, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CN5 extends C1CN6 {
    public static final C1CN5 LIZIZ = new C1CN5();

    public C1CN5() {
        super(null);
    }

    @Override // X.C1CN6
    public final boolean LIZ() {
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }
}
