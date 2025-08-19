package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976560bPX extends C978470bSc {
    public final GuessLikeInnerFeedParam LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public String LJIIJ;

    @Override // X.C465480I7b, X.InterfaceC976370bPE
    public final void report() {
        long j = this.LJIIIIZZ;
        long j2 = this.LJII;
        long j3 = j - j2;
        if (j2 > 0 && j3 > 0) {
            LJFF("total_request_time", String.valueOf(j3));
        }
        Map<String, String> trackParamsPage = this.LJI.getTrackParamsPage();
        if (trackParamsPage != null) {
            for (Map.Entry<String, String> entry : trackParamsPage.entrySet()) {
                LIZIZ(entry.getKey(), String.valueOf(entry.getValue()), NearbyMonitorParameterType.METRIC);
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.LJIIJ)) {
            try {
                HashMap map = (HashMap) C021T.LIZ(this.LJIIJ, new HashMap().getClass());
                Intrinsics.checkNotNull(map);
                for (Map.Entry entry2 : map.entrySet()) {
                    LIZIZ((String) entry2.getKey(), (String) entry2.getValue(), NearbyMonitorParameterType.METRIC);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.mon.gue20", "r", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        LIZ(this.LJIIIZ, NearbyMonitorParameterType.METRIC);
        super.report();
    }

    public final void LJFF(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJIIIZ.put(key, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C976560bPX(GuessLikeInnerFeedParam params, String evenName) {
        super(evenName, NearbyBaseMonitorType.REPORT_TEA);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(evenName, "evenName");
        this.LJI = params;
        this.LJIIIZ = new HashMap<>();
    }
}
