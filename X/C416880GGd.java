package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416880GGd {
    public static final C416920GGh LIZ(AigcProcessResponse aigcProcessResponse) {
        String aigcServerCodeImpl;
        Intrinsics.checkNotNullParameter(aigcProcessResponse, "<this>");
        C416920GGh c416920GGh = new C416920GGh(aigcProcessResponse.getTaskIdImpl());
        c416920GGh.LIZJ = C416950GGk.LIZ(aigcProcessResponse.getRetryDetailImpl());
        AigcTaskCodeInfo codeInfoImpl = aigcProcessResponse.getCodeInfoImpl();
        if (codeInfoImpl != null) {
            aigcServerCodeImpl = codeInfoImpl.getAigcServerCodeImpl();
        } else {
            aigcServerCodeImpl = null;
        }
        c416920GGh.LJ = aigcServerCodeImpl;
        return c416920GGh;
    }

    public static final AigcProcessResponseJson LIZJ(AigcProcessResponse aigcProcessResponse) {
        Intrinsics.checkNotNullParameter(aigcProcessResponse, "<this>");
        String respJsonImpl = aigcProcessResponse.getRespJsonImpl();
        if (respJsonImpl != null) {
            try {
                return (AigcProcessResponseJson) CreativeNetworkFactory.LIZLLL().fromJson(respJsonImpl, AigcProcessResponseJson.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcProcessResponseKt", "getAigcProcessResponseJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                String msg = O.C("getAigcQueryRespJson error: ", e.getMessage());
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILJJIL(C416440GEl.LIZIZ, "response", msg);
                return null;
            }
        }
        return null;
    }

    public static final AigcProcessResponseJson LIZLLL(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        Intrinsics.checkNotNullParameter(aigcProcessTaskInfoResponse, "<this>");
        String respJsonImpl = aigcProcessTaskInfoResponse.getRespJsonImpl();
        if (respJsonImpl != null) {
            try {
                return (AigcProcessResponseJson) CreativeNetworkFactory.LIZLLL().fromJson(respJsonImpl, AigcProcessResponseJson.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcProcessResponseKt", "getAigcProcessResponseJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                String msg = O.C("getAigcQueryRespJson error: ", e.getMessage());
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILJJIL(C416440GEl.LIZIZ, "response", msg);
                return null;
            }
        }
        return null;
    }

    public static final AigcQueryResponseJson LJ(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        Intrinsics.checkNotNullParameter(aigcProcessTaskInfoResponse, "<this>");
        String respJsonImpl = aigcProcessTaskInfoResponse.getRespJsonImpl();
        if (respJsonImpl != null) {
            try {
                return (AigcQueryResponseJson) CreativeNetworkFactory.LIZLLL().fromJson(respJsonImpl, AigcQueryResponseJson.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcProcessResponseKt", "getAigcQueryRespJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                String msg = O.C("getAigcQueryRespJson error: ", e.getMessage());
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILJJIL(C416440GEl.LIZIZ, "response", msg);
                return null;
            }
        }
        return null;
    }

    public static final C416920GGh LIZIZ(AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse) {
        String aigcServerCodeImpl;
        String effectIdImpl;
        Intrinsics.checkNotNullParameter(aigcProcessTaskInfoResponse, "<this>");
        C416920GGh c416920GGh = new C416920GGh(aigcProcessTaskInfoResponse.getTaskIdImpl());
        c416920GGh.LIZJ = C416950GGk.LIZ(aigcProcessTaskInfoResponse.getRetryDetailImpl());
        c416920GGh.LIZLLL = C416950GGk.LIZIZ(aigcProcessTaskInfoResponse.getRetryInfoImpl());
        AigcTaskCodeInfo codeInfoImpl = aigcProcessTaskInfoResponse.getCodeInfoImpl();
        if (codeInfoImpl != null) {
            aigcServerCodeImpl = codeInfoImpl.getAigcServerCodeImpl();
        } else {
            aigcServerCodeImpl = null;
        }
        c416920GGh.LJ = aigcServerCodeImpl;
        c416920GGh.LJFF = aigcProcessTaskInfoResponse.getCreateTimeImpl();
        String ugcEffectIdImpl = aigcProcessTaskInfoResponse.getUgcEffectIdImpl();
        if (ugcEffectIdImpl != null && ugcEffectIdImpl.length() != 0) {
            effectIdImpl = aigcProcessTaskInfoResponse.getUgcEffectIdImpl();
        } else {
            effectIdImpl = aigcProcessTaskInfoResponse.getEffectIdImpl();
        }
        c416920GGh.LJI = effectIdImpl;
        return c416920GGh;
    }
}
