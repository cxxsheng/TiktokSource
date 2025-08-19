package X;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317490kHQ {
    public final Date LIZ;
    public final C1316590kFy LIZIZ;
    public final C1318460kIz<Long, C1317500kHR> LIZJ;

    public C1317490kHQ(Date now, C1316590kFy currentSession, C1318460kIz<Long, C1317500kHR> usagePeriodMap) {
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(currentSession, "currentSession");
        Intrinsics.checkNotNullParameter(usagePeriodMap, "usagePeriodMap");
        this.LIZ = now;
        this.LIZIZ = currentSession;
        this.LIZJ = usagePeriodMap;
    }
}
