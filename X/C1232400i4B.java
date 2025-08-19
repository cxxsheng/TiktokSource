package X;

import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232400i4B {
    public static final IPerfService LIZ;

    static {
        new C1232400i4B();
        IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iPerfServiceLIZ, "getService(...)");
        LIZ = iPerfServiceLIZ;
    }
}
