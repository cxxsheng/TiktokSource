package X;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.network.ws.XrWsHttpMixManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.DispatchInfoRequest;
import com.bytedance.android.xr.xrsdk_api.model.DispatchRequest;
import com.bytedance.android.xr.xrsdk_api.model.MultiCreateRoomRequest;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantExtInfoRequest;
import com.bytedance.android.xr.xrsdk_api.model.PatchVoipRequestV2;
import com.bytedance.android.xr.xrsdk_api.model.PutVoipRequest;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xrsdk.api.model.ws.XRtcWsPSM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816600xGR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(MultiCreateRoomRequest request, AbstractC1816710xGc callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRoomXrApi ");
        sb.append(request);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/call/create/", new ArrayList(), request, callback, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xGS
        }.getType(), false, 192);
    }

    public static void LIZJ(PutVoipRequest request, AbstractC1816710xGc callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putXrApiV2 ");
        sb.append(request);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/put/v2/", new ArrayList(), request, callback, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xGU
        }.getType(), false, 192);
    }

    public static void LIZLLL(ParticipantExtInfoRequest request, AbstractC1816710xGc callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportParticipantExtInfo ");
        sb.append(request);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/participant/ext_info/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), request, callback, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xGV
        }.getType(), false, 192);
    }

    public static void LJ(DispatchRequest request, C1815560xEl callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrApiManager", "sharingDispatch", null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "/maya/item_sharing/dispatch/v1/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), request, callback, new TypeToken<ResultData<Object>>() { // from class: X.0xGW
        }.getType(), false, 192);
    }

    public static void LJFF(DispatchInfoRequest request, C1815570xEm callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrApiManager", "sharingDispatchInfo", null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "/maya/item_sharing/info/dispatch/v2/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), request, callback, new TypeToken<ResultData<Object>>() { // from class: X.0xGX
        }.getType(), false, 192);
    }

    public static void LIZIZ(PatchVoipRequestV2 request, boolean z, AbstractC1816710xGc callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patchXrApiV3 ");
        sb.append(request);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        XrWsHttpMixManager xrWsHttpMixManager = XrWsHttpMixManager.LIZ;
        int i = XRtcWsPSM.LIZLLL;
        XRtcWsPSM.WsRequestMethod wsRequestMethod = XRtcWsPSM.WsRequestMethod.PATCH;
        if (XrWsHttpMixManager.LIZ(i, wsRequestMethod.getMETHOD())) {
            xrWsHttpMixManager.LJIIJ(request, i, wsRequestMethod.getMETHOD(), callback, z);
        } else {
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/patch/v3/", new ArrayList(), request, callback, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xGT
            }.getType(), z, 64);
        }
    }
}
