package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309420Bxp extends BaseMonitor {
    public static final C309420Bxp LIZ = new C309420Bxp();

    public static boolean LJIIZILJ() {
        InterfaceC309910Byc.n2.getClass();
        if (C313420CAf.LIZ() == null) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isEngineOn()) {
                IVoiceChatAdminService.Companion.getClass();
                IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
                if (iVoiceChatAdminServiceLIZ != null && iVoiceChatAdminServiceLIZ.isEngineOn()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void LJIJJ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event_name", str);
        LiveTracingMonitor.LJ("ttlive_guest_battle_event", LiveTracingMonitor.EventModule.BIG_PARTY, jSONObject2, new JSONObject(), jSONObject);
    }

    public static void LJIJ(Throwable th, JSONObject jSONObject) {
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                jSONObject.put("error_code", apiServerException.getErrorCode());
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                jSONObject.put("error_msg", errorMsg);
                return;
            }
            jSONObject.put("error_code", -1);
            jSONObject.put("error_msg", th.toString());
        }
    }

    public final void LJIJI(String str, String str2, String str3, ExceptionResult exceptionResult) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "business_api_name", "guest_battle_sticker_load_finish");
        if (str == null) {
            str = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "effectName", str);
        if (str2 == null) {
            str2 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "effectId", str2);
        BaseMonitor.LJIILJJIL(jSONObject, "dressId", "");
        if (str3 == null) {
            str3 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "id", str3);
        if (exceptionResult != null) {
            BaseMonitor.LJIIL(jSONObject, "error_code", exceptionResult.getErrorCode());
            BaseMonitor.LJIILJJIL(jSONObject, "msg", exceptionResult.getMsg());
            BaseMonitor.LJIILJJIL(jSONObject, MiPushMessage.KEY_EXTRA, exceptionResult.toString());
            BaseMonitor.LJIILJJIL(jSONObject, "success", "0");
        } else {
            BaseMonitor.LJIILJJIL(jSONObject, "success", ProfileManager.VERSION);
        }
        LJIJJ("guest_battle_sticker_load_finish", jSONObject);
        C0CB7.LJLJJL("guest_battle_sticker_load_finish", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
    }
}
