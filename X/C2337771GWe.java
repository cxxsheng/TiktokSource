package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337771GWe extends AbstractC2337781GWf {
    public final OkHttpClient LIZLLL;

    @Override // X.InterfaceC2337931GWu
    public final C2337881GWp LIZ() throws JSONException {
        MediaType mediaType = MediaType.parse("application/json");
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "aid", this.LIZ.getAid());
        if (this.LIZ.getAid() == null) {
            MonitorLog.e("ISettingRequestService", "monitor setting aid should not be null");
        }
        JsonUtils.safePut(jSONObject, "os", this.LIZ.LIZJ);
        JsonUtils.safePut(jSONObject, "os_version", this.LIZ.LIZLLL);
        JsonUtils.safePut(jSONObject, "install_id", this.LIZ.LJ);
        JsonUtils.safePut(jSONObject, "device_id", this.LIZ.LJFF);
        JsonUtils.safePut(jSONObject, "channel", this.LIZ.getChannel());
        JsonUtils.safePut(jSONObject, "version_code", this.LIZ.getVersionCode());
        JsonUtils.safePut(jSONObject, "update_version_code", this.LIZ.LJIIIIZZ);
        JsonUtils.safePut(jSONObject, "region", this.LIZ.LJIIIZ);
        JsonUtils.safePut(jSONObject, "language", this.LIZ.LJIIJ);
        JsonUtils.safePut(jSONObject, "device_model", Build.MODEL);
        JsonUtils.safePut(jSONObject, "sdk_version", "9.2.0");
        JsonUtils.safePut(jSONObject, "device_brand", Build.BRAND);
        RequestBody requestBodyCreate = RequestBody.create(mediaType, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Request.Builder builder = new Request.Builder();
        new StringBuilder();
        builder.url(O.C(this.LIZ.getHost(), "/monitor_web/settings/hybrid-settings"));
        builder.method("POST", requestBodyCreate);
        builder.addHeader("Content-Type", "application/json");
        try {
            String strString = this.LIZLLL.newCall(builder.build()).execute().body().string();
            C2305671F6s c2305671F6s = C2305671F6s.LJI;
            C2305671F6s.LIZIZ(strString);
            return LIZJ(strString);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.hyb1.hyb37", "steonefre", "java/io/IOException", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", e);
            return null;
        }
    }

    public C2337771GWe(HybridSettingInitConfig hybridSettingInitConfig) {
        super(hybridSettingInitConfig);
        this.LIZLLL = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
    }
}
