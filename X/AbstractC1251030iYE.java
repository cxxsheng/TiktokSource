package X;

import android.content.Intent;
import android.os.Message;

/* renamed from: X.0iYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1251030iYE {
    public static final C1251020iYD LIZ = new C1251020iYD();

    public abstract Intent LIZ(Message message);

    public final C1251120iYN LIZIZ(Message message, boolean z) {
        Intent intentLIZ = LIZ(message);
        if (intentLIZ != null) {
            C1251120iYN.LJIIL.getClass();
            C1251120iYN c1251120iYNLIZJ = C1251090iYK.LIZJ(intentLIZ, z);
            c1251120iYNLIZJ.LIZ = C1251100iYL.LIZJ;
            return c1251120iYNLIZJ;
        }
        return null;
    }
}
