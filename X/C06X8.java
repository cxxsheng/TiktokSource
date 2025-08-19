package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.06X8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06X8 {
    public static final PluginProperty<Map<String, Long>> LIZ = new PluginProperty<>("key_clear_screen_tips_users", new LinkedHashMap());
    public static final PluginProperty<Long> LIZIZ = new PluginProperty<>("key_clear_screen_tips_last_time", 0L);

    public static String LIZ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
    }
}
