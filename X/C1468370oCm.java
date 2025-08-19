package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468370oCm {
    @JvmStatic
    public static void LIZ(String appId, String errMsg) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_success", false);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(appId, "command_live_cast_start", bundle);
    }

    @JvmStatic
    public static void LIZIZ(String appId, String errMsg) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_success", false);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(appId, "command_live_cast_stop", bundle);
    }
}
