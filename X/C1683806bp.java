package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;

/* renamed from: X.06bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1683806bp {
    public static void LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_link_setting_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
