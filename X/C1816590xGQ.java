package X;

import android.util.LongSparseArray;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.RtcAckResponse;
import com.bytedance.android.xr.xrsdk_api.model.AckVoipRequest;
import com.bytedance.android.xrsdk.api.model.ws.XRtcWsPSM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816590xGQ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LongSparseArray();
    }

    public static void LIZ(long j, long j2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String strValueOf = String.valueOf(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAckByWs ack ");
        sb.append(j);
        sb.append(',');
        sb.append(j2);
        xrRtcLogger.LIZIZ(strValueOf, "PushMessageChecker", StringBuilderCache.release(sb));
        AckVoipRequest ackVoipRequest = new AckVoipRequest(j, j2);
        AbstractC1816510xGI<ResultData<RtcAckResponse>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<RtcAckResponse>>() { // from class: X.0xGJ
            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestAckByWs onSuccess ");
                sb2.append(obj);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "PushMessageChecker", StringBuilderCache.release(sb2), 1);
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestAckByWs onError ");
                sb2.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "PushMessageChecker", StringBuilderCache.release(sb2), 1);
            }
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ackXrApi ");
        sb2.append(ackVoipRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb2), null, 4);
        XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
        int i = XRtcWsPSM.LIZLLL;
        XRtcWsPSM.WsRequestMethod wsRequestMethod = XRtcWsPSM.WsRequestMethod.PERSONAL_ACK;
        if (XrWsHttpMixManager.LIZ(i, wsRequestMethod.getMETHOD())) {
            XrWsHttpMixManager.LIZ.LJIIJ(ackVoipRequest, i, wsRequestMethod.getMETHOD(), abstractC1816510xGI, true);
        } else {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/call/ack/", new ArrayList(), ackVoipRequest, abstractC1816510xGI, new TypeToken<ResultData<RtcAckResponse>>() { // from class: X.0xG2
            }.getType(), false, 192);
        }
    }
}
