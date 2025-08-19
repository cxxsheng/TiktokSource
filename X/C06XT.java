package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06XT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Map map) {
        String str;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null && boolIsAnchor.booleanValue()) {
            str = "anchor";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 0) {
                str = "user";
            } else {
                str = "guest";
            }
        }
        HashMap map2 = (HashMap) map;
        map2.put("user_type", str);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        map2.put("user_id", currentUserIdStr);
    }
}
