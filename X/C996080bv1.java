package X;

import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996080bv1 extends C978470bSc {
    public final HashMap<String, String> LJI;
    public Map<String, String> LJII;
    public Map<String, String> LJIIIIZZ;

    @Override // X.C465480I7b, X.InterfaceC976370bPE
    public final void report() {
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            LIZ(map, NearbyMonitorParameterType.METRIC);
        }
        Map<String, String> map2 = this.LJII;
        if (map2 != null) {
            LIZ(map2, NearbyMonitorParameterType.METRIC);
        }
        LIZ(this.LJI, NearbyMonitorParameterType.METRIC);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C996080bv1(String evenName) {
        super(evenName, NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(evenName, "evenName");
        this.LJI = new HashMap<>();
    }

    public final void LJFF(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJI.put(key, str);
    }
}
