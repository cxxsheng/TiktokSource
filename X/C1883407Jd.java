package X;

import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.livesdk.model.MultiCameraUIConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;

/* renamed from: X.07Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883407Jd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DataCenter dataCenter) {
        MultiCameraLinkedRoomContext multiCameraLinkedRoomContext;
        HashMap<String, Long> openPanelFromUser;
        if (dataCenter == null || !C1883707Jg.LJIIIZ(C1883907Ji.LJ(dataCenter))) {
            return;
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(dataCenter);
        if (!(interfaceC1784806s7LIZ instanceof MultiCameraLinkedRoomContext) || (multiCameraLinkedRoomContext = (MultiCameraLinkedRoomContext) interfaceC1784806s7LIZ) == null || multiCameraLinkedRoomContext.bl1().getValue().booleanValue()) {
            return;
        }
        multiCameraLinkedRoomContext.bl1().setValue(Boolean.TRUE);
        PluginProperty<MultiCameraUIConfig> pluginProperty = LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG;
        MultiCameraUIConfig multiCameraUIConfigLIZ = pluginProperty.LIZ();
        if (multiCameraUIConfigLIZ == null || (openPanelFromUser = multiCameraUIConfigLIZ.getOpenPanelFromUser()) == null) {
            return;
        }
        openPanelFromUser.put(String.valueOf(C1883907Ji.LJ(dataCenter).getId()), Long.valueOf(System.currentTimeMillis()));
        multiCameraUIConfigLIZ.setOpenPanelFromUser(openPanelFromUser);
        C289910BHu.LJ(pluginProperty, multiCameraUIConfigLIZ);
    }
}
