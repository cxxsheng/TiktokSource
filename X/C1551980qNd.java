package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginType;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.tt.miniapp.change.DdlTimeType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0qNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551980qNd {
    public static String LIZ;
    public static boolean LIZIZ;
    public static final TokenCert LIZJ = TokenCert.with("bpea-crossplatform_app_info_get_network_type");

    public static Map<String, String> LIZ(List<String> list) {
        boolean z;
        HashMap map = new HashMap();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        map.put("appVersion", appContextManager.getBussinessVersionName());
        map.put("device_id", TeaAgent.getServerDeviceId());
        map.put("netType", NetworkUtils.getNetworkAccessTypeWithCert(appContextManager.getApplicationContext(), LIZJ));
        map.put("appName", appContextManager.getAppName());
        map.put("aid", String.valueOf(appContextManager.getAppId()));
        map.put("user_id", AccountProxyService.userService().getCurUserId());
        map.put(DdlTimeType.versionCode, String.valueOf(appContextManager.getBussinessVersionCode()));
        map.put("channel", appContextManager.getChannel());
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("device_platform", "android");
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        boolean zCheckPluginInstalled = iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(MiniAppPluginSelector.LIZIZ(bizType, pluginType).LIZJ());
        if (zCheckPluginInstalled && LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = zCheckPluginInstalled;
        if (!z || TextUtils.isEmpty(LIZ)) {
            C1552000qNf.LIZ().getIntegration_control().LIZ.getClass();
            C1552000qNf.LIZ().getIntegration_control().LIZ.getClass();
            LIZ = String.valueOf(OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled(MiniAppPluginSelector.LIZIZ(bizType, pluginType).LIZJ()));
        }
        map.put("ironManSupported", LIZ);
        map.put("prefetch_enable", ProfileManager.VERSION);
        map.put("device_type", Build.MODEL);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                map.remove(it.next());
            }
        }
        return map;
    }
}
