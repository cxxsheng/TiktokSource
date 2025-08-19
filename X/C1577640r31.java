package X;

import android.net.Uri;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AIClone;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577640r31 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String source) {
        String str;
        String str2;
        InterfaceC1702406ep<InterfaceC1577120r2B> interfaceC1702406epZW0;
        InterfaceC1577120r2B value;
        String schema;
        InterfaceC1702406ep<AIClone> interfaceC1702406epBc0;
        AIClone value2;
        List<AICloneConvItem> list;
        AICloneConvItem aICloneConvItem;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map3 = filter.getMap()) == null || (str = map3.get("enter_method")) == null) {
            str = "";
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter2 == null || (map2 = filter2.getMap()) == null || (str2 = map2.get("enter_from_merge")) == null) {
            str2 = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", source), TuplesKt.to("live_enter_method", str), TuplesKt.to("enter_from", str2));
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epBc0 = interfaceC1583400rCJLJ.Bc0()) != null && (value2 = interfaceC1702406epBc0.getValue()) != null && (list = value2.aiCloneList) != null && (aICloneConvItem = (AICloneConvItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (map = aICloneConvItem.getMap()) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    String value3 = entry.getValue();
                    if (value3 == null) {
                        value3 = "";
                    }
                    mapMutableMapOf.put(key, value3);
                }
            }
        }
        try {
            InterfaceC1583400rCJ interfaceC1583400rCJLJ2 = C1578090r3k.LJ();
            Unit unit = null;
            if (interfaceC1583400rCJLJ2 != null && (interfaceC1702406epZW0 = interfaceC1583400rCJLJ2.ZW0()) != null && (value = interfaceC1702406epZW0.getValue()) != null) {
                AICloneConvItem aICloneConvItemLIZ = value.LIZ();
                if (aICloneConvItemLIZ != null) {
                    schema = aICloneConvItemLIZ.getSchema();
                } else {
                    schema = null;
                }
                String queryParameter = Uri.parse(schema).getQueryParameter("im_bot_id");
                if (queryParameter != null && queryParameter.length() > 0) {
                    mapMutableMapOf.put("format_digital_human_id", queryParameter);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.api.ai.aic10", "senforents", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        MiddlewareLiveLogger.inst().sendLogNoPrefix("format_entrance_show", mapMutableMapOf, IRoom.class, C274780Aj3.class);
    }

    public static void LIZ(String pressType, String clickArea, Map map) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(pressType, "pressType");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        HashMap map2 = new HashMap();
        String str = "";
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (key != null) {
                    Object value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
            }
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            str = currentUserIdStr;
        }
        map2.put("user_id", str);
        map2.put("press_type", pressType);
        map2.put("click_area", clickArea);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ai_qa_screen_message_click", map2, IRoom.class, C274780Aj3.class);
    }
}
