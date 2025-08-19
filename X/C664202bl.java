package X;

import com.bytedance.keva.Keva;
import java.util.HashMap;

/* renamed from: X.02bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C664202bl {
    public static C664202bl LIZIZ;
    public final Keva LIZ;

    public C664202bl() {
        new HashMap();
        this.LIZ = Keva.getRepo("UpdateConfigTime");
    }

    public static C664202bl LIZ() {
        if (LIZIZ == null) {
            synchronized (C664202bl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C664202bl();
                }
            }
        }
        return LIZIZ;
    }
}
