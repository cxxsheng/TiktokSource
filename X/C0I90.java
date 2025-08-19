package X;

import android.os.Build;
import java.util.Locale;

/* renamed from: X.0I90, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I90 implements InterfaceC465960I8x {
    @Override // X.InterfaceC465960I8x
    public final long LIZIZ() {
        return 100L;
    }

    @Override // X.InterfaceC465960I8x
    public final boolean LIZ() {
        boolean zContains;
        String str = Build.BRAND;
        if (str == null) {
            zContains = false;
        } else {
            zContains = str.toLowerCase(Locale.ENGLISH).contains("meizu");
        }
        return !zContains;
    }
}
