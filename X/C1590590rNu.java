package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590590rNu {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public C1590590rNu(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = prefix;
    }

    public final void LIZ(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        T t2 = message.LIZIZ;
        long receiveTime = 0;
        if (t2 != 0 && t2.getReceiveTime() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            T t3 = message.LIZIZ;
            if (t3 != 0) {
                receiveTime = t3.getReceiveTime();
            }
            this.LIZJ++;
            this.LIZLLL += jCurrentTimeMillis - receiveTime;
        }
    }
}
