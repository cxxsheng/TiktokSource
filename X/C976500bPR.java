package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976500bPR extends C465480I7b<C976500bPR> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C976500bPR(String evenName) {
        super(evenName, NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(evenName, "evenName");
    }

    public final void LJ(String str, String str2, C993780brJ c993780brJ, boolean z, String str3) {
        LIZIZ("request_id", str, NearbyMonitorParameterType.METRIC);
        if (c993780brJ != null) {
            String str4 = c993780brJ.LIZ;
            if (str4 != null && str4.length() != 0) {
                LIZIZ("error_msg", c993780brJ.LIZ, NearbyMonitorParameterType.METRIC);
            }
            String str5 = c993780brJ.LIZIZ;
            if (str5 != null && str5.length() != 0) {
                LIZIZ("error_code", c993780brJ.LIZIZ, NearbyMonitorParameterType.METRIC);
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(str3)) {
            try {
                HashMap map = (HashMap) GsonUtil.fromJson(str3, (Class) new HashMap().getClass());
                Intrinsics.checkNotNull(map);
                for (Map.Entry entry : map.entrySet()) {
                    LIZIZ((String) entry.getKey(), (String) entry.getValue(), NearbyMonitorParameterType.METRIC);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.mon.nea122", "endre", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        LIZIZ("result", str2, NearbyMonitorParameterType.METRIC);
        LIZIZ("is_retry", String.valueOf(z ? 1 : 0), NearbyMonitorParameterType.METRIC);
        report();
    }
}
