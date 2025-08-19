package X;

import android.text.TextUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.07GT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GT {
    public static final HashMap LIZ = new HashMap();
    public static final HashMap LIZIZ = new HashMap();
    public static final HashMap<String, Integer> LIZJ = new HashMap<>();
    public static final HashMap LIZLLL = new HashMap();
    public static volatile C07GT LJ;

    public static synchronized C07GT LIZLLL() {
        if (LJ == null) {
            synchronized (C07GT.class) {
                if (LJ == null) {
                    LJ = new C07GT();
                }
            }
        }
        return LJ;
    }

    public C07GT() {
        HashMap map = LIZ;
        map.put(ToolbarButton.INTERACTION.extended(), "guest_connection");
        HashMap map2 = LIZIZ;
        map2.put(26, "guest_connection");
        map.put(ToolbarButton.LIVE_IM_ENTRANCE.extended(), "IM");
        map2.put(21, "IM");
        ToolbarButton toolbarButton = ToolbarButton.COMMERCE;
        map.put(toolbarButton.extended(), "product");
        map2.put(1, "product");
        ToolbarButton toolbarButton2 = ToolbarButton.COMMERCE_LIVE_AD;
        map.put(toolbarButton2.extended(), "windmill");
        map2.put(2, "windmill");
        ToolbarButton toolbarButton3 = ToolbarButton.GAME_PROMOTE_AUDIENCE;
        map.put(toolbarButton3.extended(), "game_promote");
        map2.put(5, "game_promote");
        map.put(ToolbarButton.GROUP_PURCHASE_AUDIENCE.extended(), "house");
        map2.put(7, "house");
        map.put(ToolbarButton.OPEN_PLATFORM_MINI_APP.extended(), "small_program");
        map2.put(3, "small_program");
        map.put(ToolbarButton.WELFARE.extended(), "charity");
        map2.put(4, "charity");
        map.put(ToolbarButton.FAST_GIFT.extended(), "shortcut_gift");
        map2.put(29, "shortcut_gift");
        map.put(ToolbarButton.GIFT.extended(), "gift");
        map2.put(28, "gift");
        map.put(ToolbarButton.CASH_EXCHANGE.extended(), "exchange");
        map2.put(30, "exchange");
        map.put(ToolbarButton.TREASURE_BOX.extended(), "treasure_box");
        map2.put(41, "treasure_box");
        map.put(ToolbarButton.MORE.extended(), "more_function");
        map2.put(24, "more_function");
        map.put(ToolbarButton.SHARE.extended(), "share");
        map2.put(20, "share");
        map.put(ToolbarButton.VR_MODE.extended(), "VR");
        map2.put(23, "VR");
        map.put(ToolbarButton.VS_MESSAGE_BOARD.extended(), "guest_book");
        map2.put(27, "guest_book");
        HashMap map3 = LIZLLL;
        map3.put("product", toolbarButton.extended());
        map3.put("windmill", toolbarButton2.extended());
        map3.put("house", ToolbarButton.GROUP_PURCHASE.extended());
        map3.put("game_promote", toolbarButton3.extended());
        HashMap<String, Integer> map4 = LIZJ;
        map4.put("product", 1);
        map4.put("windmill", 2);
        map4.put("house", 7);
        map4.put("game_promote", 5);
    }

    public static String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(int i) {
        String str = (String) LIZIZ.get(Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return Integer.toString(i);
        }
        return str;
    }

    public static int LIZIZ(int i) {
        C07GU c07guAb;
        if (ServiceManager.getService(IRoomContextService.class) != null && (c07guAb = ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L).Ab()) != null) {
            return c07guAb.getViewIndexById(i);
        }
        return -1;
    }

    public static void LJI(String str, ExtendedToolbarButton extendedToolbarButton, int i) {
        if (i != -1 && !str.isEmpty() && extendedToolbarButton != null) {
            HashMap map = LIZ;
            if (map.containsKey(extendedToolbarButton)) {
                HashMap map2 = new HashMap();
                map2.put("icon_type", map.get(extendedToolbarButton));
                map2.put("icon_order", LIZ(i));
                MiddlewareLiveLogger.inst().sendLog(str, map2, C274780Aj3.class, IRoom.class);
            }
        }
    }

    public static void LJFF(DataCenter dataCenter, String str, int i, C1888507Lc c1888507Lc) {
        if (!C1673506aA.LJFF().LJIIJJI) {
            return;
        }
        LJ(dataCenter, str, i, LIZIZ(i), c1888507Lc);
    }

    public static void LJ(DataCenter dataCenter, String str, int i, int i2, C1888507Lc c1888507Lc) {
        boolean z;
        String strValueOf;
        Room value;
        LiveToolbarData liveToolbarData;
        List<IToolbarComponentData> toolbarDataList;
        String extraData;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        if (str.isEmpty()) {
            return;
        }
        if (i == 24 || (c1888507Lc != null && c1888507Lc.LIZ == 24)) {
            z = true;
        } else {
            z = false;
        }
        if (dataCenter != null && C06KL.LIZJ(dataCenter) && z) {
            return;
        }
        String string = (String) LIZIZ.get(Integer.valueOf(i));
        if (i == 24) {
            MiddlewareRoomContext middlewareRoomContextLm1 = MiddlewareRoomContext.Lm1();
            Object obj = null;
            if (middlewareRoomContextLm1 != null) {
                value = middlewareRoomContextLm1.getRoom().getValue();
            } else {
                value = null;
            }
            if (value != null && (liveToolbarData = value.toolbarData) != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
                Iterator<T> it = toolbarDataList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((IToolbarComponentData) next).getId() == 24) {
                        obj = next;
                        break;
                    }
                }
                IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) obj;
                if (iToolbarComponentData != null && (extraData = iToolbarComponentData.getExtraData()) != null) {
                    try {
                        JsonElement jsonElement2 = C0E5W.LIZLLL.parse(extraData);
                        if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("share_icon")) != null) {
                            if (jsonElement.getAsInt() == 1) {
                                string = "share";
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv4.mo.c.b.a.li.ut.ab.MoreMixSharePanelUtils", "isMoreShareMode", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(string)) {
            string = Integer.toString(i);
        }
        HashMap map = new HashMap();
        map.put("icon_type", string);
        map.put("icon_order", LIZ(i2));
        map.put("component_type", String.valueOf(i));
        if (c1888507Lc != null) {
            strValueOf = String.valueOf(c1888507Lc.LJFF);
        } else {
            strValueOf = "0";
        }
        map.put("component_group", strValueOf);
        MiddlewareLiveLogger.inst().sendLog(str, map, C274780Aj3.class, IRoom.class);
    }
}
