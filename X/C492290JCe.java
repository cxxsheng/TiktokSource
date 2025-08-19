package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.settings.BdpAppSettingsService;
import com.bytedance.bdp.appbase.settings.SettingsRequest;
import com.bytedance.bdp.appbase.settings.SettingsResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492290JCe implements BdpAppSettingsService {
    public final String a = "BdpAppSettingsServiceImpl";
    public final AtomicInteger b = new AtomicInteger(1);

    @Override // com.bytedance.bdp.appbase.settings.BdpAppSettingsService
    public final SettingsResponse requestBdpSettings(Context context, SettingsRequest request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int andIncrement = this.b.getAndIncrement();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start request settings: ");
        sb.append(request);
        BdpLogger.i(str, Integer.valueOf(andIncrement), StringBuilderCache.release(sb), new Throwable("stack"));
        String url = request.toUrl();
        Intrinsics.checkNotNullExpressionValue(url, "request.toUrl()");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(url, BdpFromSource.settings);
        builder.dyeTagType(Boolean.valueOf(request.getDyeTagType()));
        builder.requestLibType(BdpRequestType.HOST);
        builder.addBdpCommonParams(true);
        builder.get();
        BdpNetResponse bdpNetResponseExecute = BdpNetworkManager.Companion.with(context).newCall(builder.build()).execute();
        SettingsResponse settingsResponse = new SettingsResponse();
        settingsResponse.code = bdpNetResponseExecute.getCode();
        settingsResponse.message = bdpNetResponseExecute.getMessage();
        try {
            String strStringBody = bdpNetResponseExecute.stringBody();
            JSONObject jSONObject = new JSONObject(strStringBody);
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Settings are: ");
            sb2.append(strStringBody);
            BdpLogger.i(str2, Integer.valueOf(andIncrement), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), StringBuilderCache.release(sb2));
            boolean zEquals = TextUtils.equals("success", JSONObjectProtectorUtils.getString(jSONObject, "message"));
            settingsResponse.LIZ = zEquals;
            if (zEquals) {
                settingsResponse.LIZJ = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "ctx_infos");
                settingsResponse.LIZIZ = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "vid_info");
                settingsResponse.LIZLLL = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optLong("settings_time", 0L);
                settingsResponse.settings = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "settings");
                return settingsResponse;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.bdp77", "rebdpset1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.a, "Some keys may not found in settings response JSON.", e);
        }
        return settingsResponse;
    }
}
