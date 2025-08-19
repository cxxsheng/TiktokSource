package X;

import bytekn.foundation.concurrent.lock.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Fct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315081Fct {
    public static final C2315741Fdx LIZ = new C2315741Fdx();
    public static final C2316701FfV<String, C2315481FdX> LIZIZ = new C2316701FfV<>(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static volatile boolean LIZLLL;

    @JvmStatic
    public static final void LIZ() {
        C2315741Fdx c2315741Fdx = LIZ;
        c2315741Fdx.LIZ();
        try {
            LIZIZ.clear();
            LIZJ.setValue(false);
            LIZLLL = false;
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }
}
