package X;

import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.common.setting.config.NetworkApmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;

/* renamed from: X.12Jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19777412Jl {
    public static final C12L9 LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.12L9] */
    static {
        final NetworkApmSetting value = LiveConfigSettingKeys.LIVE_NETWORK_APM_CONFIG.getValue();
        LIZ = new Interceptor(value) { // from class: X.12L9
            public C12LC a;

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) throws Exception {
                Request request = chain.request();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    SsResponse ssResponseProceed = chain.proceed(request);
                    this.a.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, ssResponseProceed, request);
                    return ssResponseProceed;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.int2.tra71", "int", "java/lang/Exception", ProfileManager.VERSION);
                    System.currentTimeMillis();
                    this.a.LIZ(request, e);
                    throw e;
                }
            }

            {
                if (C936950aNe.LIZ.getValue().booleanValue()) {
                    this.a = new C12LC() { // from class: X.12LE
                        @Override // X.C12LC
                        public final void LIZ(Request request, Exception exc) {
                        }

                        @Override // X.C12LC
                        public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
                        }
                    };
                    return;
                }
                if (value.LJ() == 1) {
                    this.a = new C12L8(value.LIZIZ());
                } else if (value.LJ() == 2) {
                    this.a = new C12L4(value.LIZIZ(), value.LIZJ(), value.LIZLLL(), value.LIZ());
                } else {
                    this.a = new C12LC() { // from class: X.12LE
                        @Override // X.C12LC
                        public final void LIZ(Request request, Exception exc) {
                        }

                        @Override // X.C12LC
                        public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
                        }
                    };
                }
            }
        };
    }
}
