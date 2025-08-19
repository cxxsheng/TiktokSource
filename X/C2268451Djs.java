package X;

import com.xiaomi.dist.handoff.sdk.HandoffSession;

/* renamed from: X.1Djs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268451Djs {
    public final C2268501Djx LIZ;
    public final C2267571DiS LIZIZ;

    public C2268451Djs(HandoffSession handoffSession, int i) {
        this.LIZIZ = null;
        this.LIZ = new C2268501Djx(handoffSession);
        if ((i & 1) == 0) {
            this.LIZIZ = new C2267571DiS(handoffSession, i);
        }
    }
}
