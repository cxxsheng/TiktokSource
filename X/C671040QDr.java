package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService;
import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import kotlin.Lazy;

/* renamed from: X.0QDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671040QDr {
    public static C0BZ7 LIZ() {
        Lazy lazy = MultiLinkSettingHelper.LIZ;
        if (((C0BZ7) lazy.getValue()).LJIIIZ()) {
            return (C0BZ7) lazy.getValue();
        }
        IMultiLinkHostService iMultiLinkHostService = (IMultiLinkHostService) ServiceManager.getService(IMultiLinkHostService.class);
        if (iMultiLinkHostService != null) {
            return (C0BZ7) iMultiLinkHostService.getClientABValueByJsonString(new ClientABTestKey<>("live_multi_scene_panel_first_frame_opt_uid_config", String.class, "", true, 1), C0BZ7.class);
        }
        return null;
    }
}
