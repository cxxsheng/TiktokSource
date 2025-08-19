package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993250bqS extends C465480I7b<C993250bqS> {
    public boolean LJFF;
    public boolean LJI;

    public final void LJFF(String str) {
        LIZIZ("fallback_error_msg", str, NearbyMonitorParameterType.METRIC);
    }

    public final void LJI(String str) {
        LIZIZ("fallback_result", str, NearbyMonitorParameterType.METRIC);
    }

    public final void LJII(String str) {
        LIZIZ("lynx_error_msg", str, NearbyMonitorParameterType.METRIC);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C993250bqS(String evenName) {
        super(evenName, NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(evenName, "evenName");
    }

    public final void LJIIIIZZ(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZIZ("lynx_raw_data_empty", str, NearbyMonitorParameterType.METRIC);
    }

    public final void LJIIIZ(String lynxResult) {
        Intrinsics.checkNotNullParameter(lynxResult, "lynxResult");
        LIZIZ("lynx_result", lynxResult, NearbyMonitorParameterType.METRIC);
    }

    public final void LJ(boolean z) {
        String str;
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZIZ("is_reuse", str, NearbyMonitorParameterType.METRIC);
        if (!this.LJFF) {
            str2 = "0";
        }
        LIZIZ("is_fallback", str2, NearbyMonitorParameterType.METRIC);
        report();
    }
}
