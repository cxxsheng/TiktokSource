package X;

import com.bytedance.keva.Keva;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

/* renamed from: X.11F0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11F0 {
    public static C11F0 LIZLLL;
    public final DateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public final int LIZIZ = 11;
    public final Keva LIZJ = Keva.getRepo("ug_coupon_repo");

    public static C11F0 LIZ() {
        if (LIZLLL == null) {
            synchronized (C11F0.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C11F0();
                }
            }
        }
        return LIZLLL;
    }
}
