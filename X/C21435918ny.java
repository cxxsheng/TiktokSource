package X;

import android.net.Uri;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.excitingvideo.INetworkListenerV2;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.network.BaseNetworkCallback;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21435918ny {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoCacheModel videoCacheModel, String str, final InterfaceC21436018nz callback) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ExcitingAdParamsModel adParamsModel = null;
        INetworkListenerV2 iNetworkListenerV2 = (INetworkListenerV2) BDAServiceManager.getService(INetworkListenerCompat.class, null);
        final VideoAd videoAd = videoCacheModel.getVideoAd();
        if (videoAd != null) {
            adParamsModel = videoAd.getAdParamsModel();
        }
        if (iNetworkListenerV2 == null) {
            ExcitingSdkMonitorUtils.monitorAdSend(videoAd, System.currentTimeMillis() - jCurrentTimeMillis, 0, -1, "can not get network impl", 1);
            callback.onError(-1, "can not get network impl");
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("https://ad.zijieapi.com/api/ad/v1/inspire_send/").buildUpon();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C21454418qx.LIZ(linkedHashMap, adParamsModel);
        if (adParamsModel != null) {
            BaseRequestModel baseRequestModel = new BaseRequestModel(adParamsModel);
            baseRequestModel.LIZIZ = videoCacheModel.getShowTimes();
            baseRequestModel.LIZJ = videoCacheModel.getShowTimesWithoutChangeAd();
            C21454418qx.LIZIZ(linkedHashMap, baseRequestModel);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str3 != null && str3.length() != 0) {
                builderBuildUpon.appendQueryParameter(str2, str3);
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.build().toString()");
        JSONObject jSONObject = new JSONObject();
        ExtensionsKt.safePut(jSONObject, "preload_token", str);
        iNetworkListenerV2.requestPostJson(string, jSONObject, MapsKt__MapsKt.emptyMap(), new BaseNetworkCallback() { // from class: X.18nx
            @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
            public final void onResponse(Response response) throws JSONException {
                Integer numLIZ;
                if (response == null) {
                    ExcitingSdkMonitorUtils.monitorAdSend(videoAd, System.currentTimeMillis() - jCurrentTimeMillis, 0, -2, "response not valid", 1);
                    callback.onError(-2, "response not valid");
                    return;
                }
                C01SW c01sw = (C01SW) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), response.getHttpBody(), C01SW.class);
                if (c01sw != null && (numLIZ = c01sw.LIZ()) != null && numLIZ.intValue() == 0) {
                    ExcitingSdkMonitorUtils.monitorAdSend(videoAd, System.currentTimeMillis() - jCurrentTimeMillis, 1, 0, "", 1);
                    callback.onSuccess();
                } else {
                    ExcitingSdkMonitorUtils.monitorAdSend(videoAd, System.currentTimeMillis() - jCurrentTimeMillis, 0, response.getErrorCode(), response.getErrorMessage(), 1);
                    callback.onError(response.getErrorCode(), response.getErrorMessage());
                }
            }
        });
    }
}
