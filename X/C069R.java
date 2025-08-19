package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069R, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069R {
    public static void LIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 8)) {
            logMap.put("interact_function", "chat_room");
        } else {
            if (!C270180Abd.LIZ(linkMode, 32)) {
                return;
            }
            logMap.put("interact_function", "chat_room");
        }
    }
}
