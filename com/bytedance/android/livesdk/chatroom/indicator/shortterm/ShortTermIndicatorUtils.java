package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import X.C1627370sLE;
import X.C274780Aj3;
import android.graphics.Rect;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShortTermIndicatorUtils {
    public static final Lazy LIZ;

    static {
        new Rect(0, 0, 0, 0);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(433));
    }

    public static void LIZ(Map map, C1627370sLE icon) {
        String str;
        String str2;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(icon, "icon");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(Room.class);
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("anchor_id")) == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_anchor", str2);
    }

    public static void LIZIZ(C1627370sLE icon, String action) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type_id", String.valueOf(icon.LIZ)), TuplesKt.to(MiPushMessage.KEY_TITLE, icon.LIZLLL));
        LIZ(mapMutableMapOf, icon);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_enhanced_touch_");
        sb.append(action);
        middlewareLiveLoggerInst.sendLog(StringBuilderCache.release(sb), mapMutableMapOf, Room.class, C274780Aj3.class);
    }
}
