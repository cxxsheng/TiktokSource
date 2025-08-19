package X;

import com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import org.json.JSONObject;

/* renamed from: X.0Ie0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475490Ie0 implements BdpBaseHostSettingsService {
    @Override // com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService
    public final boolean closeOpt() {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).closeOpt();
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpBaseHostSettingsService
    public final JSONObject getSettingJson(String str) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(str);
    }
}
