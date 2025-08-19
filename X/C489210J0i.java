package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import org.json.JSONObject;

/* renamed from: X.0J0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489210J0i {
    public static C489200J0h LIZ;

    public static JSONObject LIZ() {
        return SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_FEEDBACK_REPORT);
    }

    public static void LIZIZ() {
        LIZ = new C489200J0h(SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_FEEDBACK_REPORT));
    }
}
