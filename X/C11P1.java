package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11P1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11P1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map) {
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setIsAd(false);
        AdDownloadModel adDownloadModelBuild = builder.build();
        AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
        builder2.setClickButtonTag("game_res");
        builder2.setClickItemTag("game_res");
        builder2.setIsEnableV3Event(true);
        builder2.setIsEnableClickEvent(false);
        AdDownloadEventConfig adDownloadEventConfigBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigBuild, "build(...)");
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                if (((CharSequence) entry.getKey()).length() > 0 && entry.getValue() != null) {
                    jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("biz_type", "douyingame");
            jSONObject.put("product_type", "live_union");
            jSONObject.put("params_for_special", "game_platform");
            AdEventHandler.getInstance().sendEvent("game_res", "pre_download_remove_res", jSONObject, adDownloadModelBuild, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gg", "sengares4reme", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZ(int i, String str, String str2) {
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setIsAd(false);
        AdDownloadModel adDownloadModelBuild = builder.build();
        AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
        builder2.setClickButtonTag("game_res");
        builder2.setClickItemTag("game_res");
        builder2.setIsEnableV3Event(true);
        builder2.setIsEnableClickEvent(false);
        AdDownloadEventConfig adDownloadEventConfigBuild = builder2.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigBuild, "build(...)");
        try {
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                JSONObject jSONObject2 = new JSONObject(str2);
                jSONObject.put("game_id", jSONObject2.optString("game_id"));
                jSONObject.put("type", jSONObject2.optInt("type"));
                jSONObject.put("exist_file_path", jSONObject2.optString("exist_file_path"));
            }
            jSONObject.put("fail_reason", i);
            jSONObject.put("biz_type", "douyingame");
            jSONObject.put("product_type", "live_union");
            jSONObject.put("params_for_special", "game_platform");
            AdEventHandler.getInstance().sendEvent("game_res", str, jSONObject, adDownloadModelBuild, adDownloadEventConfigBuild, new AdDownloadController.Builder().build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gg", "sengares4dowe", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
