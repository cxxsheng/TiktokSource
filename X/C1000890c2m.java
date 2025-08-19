package X;

import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000890c2m extends C465480I7b<C1000890c2m> {
    public final void LJ(String str) {
        LIZIZ("result", str, NearbyMonitorParameterType.METRIC);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1000890c2m(String eventName) {
        super(eventName, NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
