package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import org.json.JSONObject;

/* renamed from: X.01Z7, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class C01Z7 {
    public static boolean LIZ() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("mgl_new_launch_experiment");
        if (settingJson == null) {
            settingJson = new JSONObject();
        }
        return settingJson.optBoolean("enable", false);
    }
}
