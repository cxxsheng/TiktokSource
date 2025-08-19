package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1780740wKb implements BdpMapService {
    @Override // com.bytedance.bdp.serviceapi.defaults.map.BdpMapService
    public final boolean use3DMap() {
        return BdpInnerSettingsHelper.getMiniAppSettings().optBoolean("bdp_map_3d", true);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.map.BdpMapService
    public final boolean support3DMap() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdp.service.plug.map3d.TmaMapInstance");
            return true;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.map1.am.bdp83", "support3DMap", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }
}
