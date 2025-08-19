package X;

import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.LinkedHashMap;

/* renamed from: X.0QEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671310QEs {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null && (interfaceC1162704ZyKl1 = previewWidgetContextLIZ.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null) {
            return C0A22.LIZ(value);
        }
        return false;
    }

    public static void LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("event_page", "live_take_page");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_theme_upload_select_click", linkedHashMap, new Object[0]);
    }
}
