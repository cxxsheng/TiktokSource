package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459470HtG {
    public static volatile C459470HtG LIZLLL;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public final Map<String, Exception> LIZJ = new HashMap();

    public static C459470HtG LIZ() {
        if (LIZLLL == null) {
            synchronized (C459470HtG.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C459470HtG();
                }
            }
        }
        return LIZLLL;
    }
}
