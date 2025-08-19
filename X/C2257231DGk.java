package X;

import com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig;

/* renamed from: X.1DGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257231DGk {
    public static volatile C2257231DGk LIZJ;
    public static volatile boolean LIZLLL;
    public C1DJ2 LIZ;
    public UnifyMessageConfig LIZIZ;

    public static C2257231DGk LIZ() {
        if (LIZJ == null) {
            synchronized (C2257231DGk.class) {
                if (LIZJ == null) {
                    LIZJ = new C2257231DGk();
                }
            }
        }
        return LIZJ;
    }
}
