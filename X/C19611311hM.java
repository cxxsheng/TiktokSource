package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.FmpCalculator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19611311hM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FmpCalculator fmpCalculator) {
        Intrinsics.checkNotNullParameter(fmpCalculator, "fmpCalculator");
        HostProxy.getHostService().getHostFmpCalculatorService().startMonitorFmp(fmpCalculator);
    }
}
