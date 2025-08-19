package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKR extends BaseMonitor {
    public static final C0CKR LIZ = new C0CKR();

    @JvmStatic
    public static final LiveTracingMonitor.EventModule LJIJJLI() {
        return LJIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
    }

    public static boolean LJJIJL() {
        return ((Boolean) C0Q6W.LJJIJIIJI.getValue(null, C0Q6W.LIZ[31])).booleanValue();
    }

    public static boolean LJJIJLIJ() {
        ((Boolean) C0Q6W.LJJIJIIJIL.getValue(null, C0Q6W.LIZ[32])).booleanValue();
        return true;
    }

    public static void LJIJJ(long j) throws JSONException {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIILIIL(jSONObject, "msg_id", j);
        LJJIJ(eventModule, "admin_audience_join", jSONObject);
    }

    public static void LJJ(long j) {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        LJJIIZ(eventModule, "prepare_apply", j, jSONObject);
    }

    public static boolean LJJIFFI(String str) {
        return ((List) C0Q6W.LJJIJ.getValue(null, C0Q6W.LIZ[30])).contains(str);
    }

    public static void LJJJ(C0C9E dataHolder) throws JSONException {
        int i;
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        if (dataHolder instanceof C0C58) {
            C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
            if (c0c7hLJIIJ != null) {
                i = c0c7hLJIIJ.LJI;
            } else {
                i = 0;
            }
            BaseMonitor.LJIIL(jSONObject, "link_mode", i);
        }
        LJJIJIIJI(eventModule, "start_rtc", jSONObject);
    }

    @JvmStatic
    public static final LiveTracingMonitor.EventModule LJIL(Integer num) {
        Boolean boolValueOf;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value.isLiveTypeAudio());
        } else {
            boolValueOf = null;
        }
        if (num != null) {
            if (num.intValue() == 5) {
                return LiveTracingMonitor.EventModule.MULTI_AUDIO;
            }
            if (num.intValue() != 8 && num.intValue() != 12) {
                if (num.intValue() == 9) {
                    return LiveTracingMonitor.EventModule.KTV;
                }
                if (num.intValue() == 16) {
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        return LiveTracingMonitor.EventModule.MULTI_AUDIO;
                    }
                    return LiveTracingMonitor.EventModule.BIG_PARTY;
                }
            } else {
                return LiveTracingMonitor.EventModule.BIG_PARTY;
            }
        }
        return LiveTracingMonitor.EventModule.common;
    }

    public final void LJIIZILJ(JSONObject extra) {
        IRoom value;
        int i;
        long j;
        String idStr;
        LiveMode streamType;
        Intrinsics.checkNotNullParameter(extra, "extra");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String string = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (RoomKt.isValid(value) && value != null) {
            String ownerUserIdString = "0";
            if (!RoomKt.isValid(value)) {
                idStr = "0";
            } else {
                idStr = value.getIdStr();
            }
            BaseMonitor.LJIILJJIL(extra, "room_id", idStr);
            if (RoomKt.isValid(value)) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            BaseMonitor.LJIILJJIL(extra, "anchor_id", ownerUserIdString);
            if (value == null || (streamType = value.getStreamType()) == null) {
                streamType = LiveMode.UNDEFINED;
            }
            BaseMonitor.LJIIL(extra, "room_scene", streamType.ordinal());
        }
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            i = 2;
        } else {
            i = 1;
        }
        BaseMonitor.LJIIL(extra, "role_type", i);
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        BaseMonitor.LJIILJJIL(extra, "channel_id", String.valueOf(c0c58LJIIL.getChannelId()));
        BaseMonitor.LJIILJJIL(extra, "rtc_owner_user_id", c0c58LJIIL.LJ);
        BaseMonitor.LJIILJJIL(extra, "rtc_current_user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        if (c0c58LJIIL.LJJIZ) {
            j = 1;
        } else {
            j = 0;
        }
        BaseMonitor.LJIILIIL(extra, "is_client_mixstream", j);
        BaseMonitor.LJIILJJIL(extra, "rtc_extra_info", c0c58LJIIL.LJIIJ);
        IMultiRtcInfoBridge iMultiRtcInfoBridge = c0c58LJIIL.LJIILIIL;
        if (iMultiRtcInfoBridge != null) {
            string = iMultiRtcInfoBridge.toString();
        }
        BaseMonitor.LJIILJJIL(extra, "rtc_multi_extra_info", string);
    }

    public static void LJJI(Throwable th, long j) {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        LJJIIJZLJL(eventModule, "prepare_apply", th, j, jSONObject);
    }

    public static void LJJIL(long j, String str) throws JSONException {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        int i = (int) j;
        if (str == null) {
            str = "";
        }
        LJJIJIIJIL(eventModule, "rtc_error", i, str, jSONObject);
    }

    public static void LJIJ(long j, String toUserIdString) {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserIdString);
        LJJIIZ(eventModule, "prepare_apply_permit", j, jSONObject);
    }

    public static void LJIJI(String toUserIdString, Throwable th, long j) {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserIdString);
        LJJIIJZLJL(eventModule, "prepare_apply_permit", th, j, jSONObject);
    }

    public static void LJJIII(int i, long j, String str) {
        String str2;
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject, "duration", j);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "join_channel_type", str2);
        int i2 = 1;
        if (str != null && str.length() > 0) {
            if (!Intrinsics.areEqual(str, "apply")) {
                i2 = 2;
            }
            i += i2 * 1000;
        }
        LJJIIZI(eventModule, "interaction_mode_audience_connection_success", i, jSONObject);
    }

    public static void LJJIJ(LiveTracingMonitor.EventModule eventModule, String businessApiName, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(businessApiName, "businessApiName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LJJIFFI(businessApiName)) {
            return;
        }
        BaseMonitor.LJIILJJIL(extra, "business_api_name", businessApiName);
        LJJIJLIJ();
        LiveTracingMonitor.LIZLLL("ttlive_audience_interactive_bussiness", eventModule, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, null, null, extra);
    }

    public static void LJJIJIIJI(LiveTracingMonitor.EventModule eventModule, String sdkApiName, JSONObject extra) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(sdkApiName, "sdkApiName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LJJIFFI(sdkApiName)) {
            return;
        }
        BaseMonitor.LJIILJJIL(extra, "sdk_api_name", sdkApiName);
        LJJIJLIJ();
        LiveTracingMonitor.LIZLLL("ttlive_interact_sdk_api_call", eventModule, LiveTracingMonitor.EventType.SDK_INTERFACE_CALL, null, null, extra);
    }

    public static void LJJIJIL(LiveTracingMonitor.EventModule eventModule, String sdkCallbackName, JSONObject extra) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(sdkCallbackName, "sdkCallbackName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LJJIFFI(sdkCallbackName)) {
            return;
        }
        BaseMonitor.LJIILJJIL(extra, "sdk_callback_name", sdkCallbackName);
        LJJIJLIJ();
        LiveTracingMonitor.LIZLLL("ttlive_interact_sdk_callback", eventModule, LiveTracingMonitor.EventType.SDK_CALLBACK, null, null, extra);
    }

    public static void LJJIZ(long j, C0C9E dataHolder, String linkmicId) throws JSONException {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIILJJIL(jSONObject, "guest_linkmic_id", linkmicId);
        if (j > 0) {
            BaseMonitor.LJIILIIL(jSONObject, "duration", System.currentTimeMillis() - j);
        }
        LJJIJIL(eventModule, "first_remote_audio_of_uid", jSONObject);
    }

    public static void LJJJI(long j, C0C9E dataHolder, String str) throws JSONException {
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        int i = (int) j;
        if (str == null) {
            str = "";
        }
        LJJIJIIJIL(eventModule, "rtc_connect_failure", i, str, jSONObject);
    }

    public static void LJJII(int i, long j, String str) throws JSONException {
        String str2;
        LiveTracingMonitor.EventModule eventModule = LJIJJLI();
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILIIL(jSONObject, "duration", j);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "join_channel_type", str2);
        int i2 = i + 10;
        if (C0Q6Z.LIZ()) {
            i2 += 100;
        }
        int i3 = 1;
        if (str != null && str.length() > 0) {
            if (!Intrinsics.areEqual(str, "apply")) {
                i3 = 2;
            }
            i2 += i3 * 1000;
        }
        LJJIIZI(eventModule, "interaction_mode_anchor_connection_success", i2, jSONObject);
    }

    public static void LJJIIZ(LiveTracingMonitor.EventModule eventModule, String apiPath, long j, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJJIIJ(eventModule, apiPath, 0, "", j, extra);
    }

    public static void LJJIIZI(LiveTracingMonitor.EventModule eventModule, String businessApiName, int i, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(businessApiName, "businessApiName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LJJIFFI(businessApiName)) {
            return;
        }
        BaseMonitor.LJIILJJIL(extra, "business_api_name", businessApiName);
        LJJIJLIJ();
        LiveTracingMonitor.LIZIZ("ttlive_audience_interactive_bussiness", eventModule, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, i, "", null, null, extra);
    }

    @JvmStatic
    public static final void LJJJIL(long j, int i, String supportedScene, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(supportedScene, "supportedScene");
        LiveTracingMonitor.EventModule eventModule = LJIL(Integer.valueOf(i));
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIILJJIL(jSONObject, "supported_scene", supportedScene);
        BaseMonitor.LJIIL(jSONObject, "request_scene", i);
        LJJIIJZLJL(eventModule, "init/v2", th, j, jSONObject);
    }

    @JvmStatic
    public static final void LJJJJ(int i, int i2, long j, String supportedScene) throws JSONException {
        Intrinsics.checkNotNullParameter(supportedScene, "supportedScene");
        LiveTracingMonitor.EventModule eventModule = LJIL(Integer.valueOf(i));
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        JSONObject jSONObject = new JSONObject();
        LIZ.LJIIZILJ(jSONObject);
        BaseMonitor.LJIIL(jSONObject, "response_scene", i);
        BaseMonitor.LJIILJJIL(jSONObject, "supported_scene", supportedScene);
        BaseMonitor.LJIIL(jSONObject, "request_scene", i2);
        LJJIIZ(eventModule, "init/v2", j, jSONObject);
    }

    public static void LJJIJIIJIL(LiveTracingMonitor.EventModule eventModule, String str, int i, String str2, JSONObject jSONObject) throws JSONException {
        if (LJJIFFI(str)) {
            return;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "sdk_callback_name", str);
        LJJIJLIJ();
        LiveTracingMonitor.LIZIZ("ttlive_interact_sdk_callback", eventModule, LiveTracingMonitor.EventType.SDK_CALLBACK, i, str2, null, null, jSONObject);
    }

    public static void LJJIIJZLJL(LiveTracingMonitor.EventModule eventModule, String apiPath, Throwable th, long j, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (LJJIFFI(apiPath)) {
            return;
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            LJJIIJ(eventModule, apiPath, errorCode, errorMsg, j, extra);
            return;
        }
        if (!LJJIJL()) {
            return;
        }
        LJJIIJ(eventModule, apiPath, 1, String.valueOf(th), j, extra);
    }

    public static void LJJIIJ(LiveTracingMonitor.EventModule eventModule, String str, int i, String str2, long j, JSONObject jSONObject) throws JSONException {
        if (LJJIFFI(str)) {
            return;
        }
        BaseMonitor.LJIILIIL(jSONObject, "duration", j);
        BaseMonitor.LJIILJJIL(jSONObject, "server_api_name", str);
        LJJIJLIJ();
        LiveTracingMonitor.LIZIZ("ttlive_audience_interactive_api_call", eventModule, LiveTracingMonitor.EventType.SERVER_API_CALL, i, str2, null, null, jSONObject);
    }
}
