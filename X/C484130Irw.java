package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Irw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484130Irw {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;

    public static void LIZ(String gameVersion, String unitySDKVersion, String unityEngineVersion) {
        Intrinsics.checkNotNullParameter(gameVersion, "gameVersion");
        Intrinsics.checkNotNullParameter(unitySDKVersion, "unitySDKVersion");
        Intrinsics.checkNotNullParameter(unityEngineVersion, "unityEngineVersion");
        LIZ = gameVersion;
        LIZIZ = unitySDKVersion;
        LIZJ = unityEngineVersion;
        HashMap map = new HashMap();
        map.put("aid", -1);
        if (map.get("aid") == null) {
            map.put("aid", -1);
        }
        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        if (hostInfo != null) {
            String channel = hostInfo.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "bdpHostInfo.channel");
            map.put("channel", channel);
            String versionCode = hostInfo.getVersionCode();
            Intrinsics.checkNotNullExpressionValue(versionCode, "bdpHostInfo.versionCode");
            map.put("version_code", versionCode);
            String updateVersionCode = hostInfo.getUpdateVersionCode();
            Intrinsics.checkNotNullExpressionValue(updateVersionCode, "bdpHostInfo.updateVersionCode");
            map.put("update_version_code", updateVersionCode);
        }
        String str = LIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            map.put("GameProjectVersion", str);
        }
        String str2 = LIZIZ;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            map.put("StarkUnitySDKVersion", str2);
        }
        String str3 = LIZJ;
        if (str3 != null) {
            Intrinsics.checkNotNull(str3);
            map.put("UnityEngineVersion", str3);
        }
        ((BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class)).updateParams(map);
    }
}
