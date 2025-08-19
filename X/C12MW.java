package X;

import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.android.livesdk.model.NetworkApmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;

/* renamed from: X.12MW, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12MW {
    public static final C12MV LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.12MV] */
    static {
        final NetworkApmSetting value = C19784212Mb.LIZ.getValue();
        LIZ = new Interceptor(value) { // from class: X.12MV
            public C12MZ a;

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) throws Exception {
                Request request = chain.request();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    SsResponse ssResponseProceed = chain.proceed(request);
                    this.a.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, ssResponseProceed, request);
                    return ssResponseProceed;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.int2.tra71", "int", "java/lang/Exception", ProfileManager.VERSION);
                    System.currentTimeMillis();
                    this.a.LIZ(request, e);
                    throw e;
                }
            }

            {
                if (LiveEventMonitorUtils.sCanSlardarReport) {
                    this.a = new C12MZ() { // from class: X.12Ma
                        @Override // X.C12MZ
                        public final void LIZ(Request request, Exception exc) {
                        }

                        @Override // X.C12MZ
                        public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
                        }
                    };
                    return;
                }
                if (value.getStrategy() == 1) {
                    this.a = new C12LO(value.getInterval());
                } else if (value.getStrategy() == 2) {
                    this.a = new C12LJ(value.getInterval(), value.getMaxNetworkLog(), value.getMinNetworkLog(), value.getIgnorePaths());
                } else {
                    this.a = new C12MZ() { // from class: X.12Ma
                        @Override // X.C12MZ
                        public final void LIZ(Request request, Exception exc) {
                        }

                        @Override // X.C12MZ
                        public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
                        }
                    };
                }
            }
        };
    }
}
