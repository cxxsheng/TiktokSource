package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465930o8q implements InterfaceC1466240o9L {
    public String LIZ;
    public Long LIZIZ;

    @Override // X.InterfaceC1466240o9L
    public final boolean LIZ(InterfaceC1390105Pk message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof C1466180o9F) || (message instanceof C1465830o8g)) {
            return false;
        }
        C1466180o9F c1466180o9F = (C1466180o9F) message;
        if (c1466180o9F.LIZJ == -1) {
            return false;
        }
        if ((message instanceof C1465920o8p) && ((C1465920o8p) message).LJFF == 1) {
            return false;
        }
        String str = this.LIZ;
        if (str != null && this.LIZIZ != null && Intrinsics.areEqual(c1466180o9F.LIZ, str)) {
            long j = c1466180o9F.LIZJ;
            Long l = this.LIZIZ;
            if (l != null && j == l.longValue()) {
                return false;
            }
            return true;
        }
        return true;
    }
}
