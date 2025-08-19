package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06a7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1673206a7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map, C1627370sLE icon) {
        String str;
        String currentUserIdStr;
        String str2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(icon, "icon");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("anchor_id")) == null) {
            str = "";
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (Intrinsics.areEqual(str, currentUserIdStr)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_anchor", str2);
    }
}
