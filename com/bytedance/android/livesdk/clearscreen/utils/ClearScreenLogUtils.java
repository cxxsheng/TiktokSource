package com.bytedance.android.livesdk.clearscreen.utils;

import X.C04YG;
import X.C06WE;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ClearScreenLogUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {

        public enum Event {
            GoneInClearNotShow;

            public final String eventName = "ttlive_clear_widget_not_show";
            public final LiveTracingMonitor.EventModule moduleName;

            public final String getEventName() {
                return this.eventName;
            }

            public final LiveTracingMonitor.EventModule getModuleName() {
                return this.moduleName;
            }

            Event(LiveTracingMonitor.EventModule eventModule) {
                this.moduleName = eventModule;
            }
        }

        public static String LIZ() {
            InterfaceC1162204Zt<Integer> cleanMode;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && cleanMode.getValue().intValue() == 3) {
                return ProfileManager.VERSION;
            }
            return "0";
        }

        public static String LIZIZ() {
            InterfaceC1162204Zt<Integer> cleanMode;
            InterfaceC1162204Zt<Integer> cleanMode2;
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (cleanMode2 = roomContextLIZLLL.getCleanMode()) != null && cleanMode2.getValue().intValue() == 2) {
                return "2";
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (cleanMode = roomContextLIZLLL2.getCleanMode()) != null && cleanMode.getValue().intValue() == 3 && CleanScreenABUtils.enableIntroduceCard()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }

        public static void LJ(String toolbarIcon) {
            String str;
            Intrinsics.checkNotNullParameter(toolbarIcon, "toolbarIcon");
            HashMap map = new HashMap();
            map.put("tool_bar", toolbarIcon);
            if (CleanScreenABUtils.enableIntroduceCard()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("if_pop_up_card", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_clear_mode_simple_type_enter", map, new C274780Aj3(), Room.class);
        }

        public static void LJI(ArrayList list) {
            InterfaceC1162204Zt<Room> room;
            Intrinsics.checkNotNullParameter(list, "list");
            Iterator it = list.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String widgetName = (String) it.next();
                String str = C06WE.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ClearScreen error!! not show is ");
                sb.append(widgetName);
                sb.append(" .");
                ALogger.e(str, StringBuilderCache.release(sb));
                Event event = Event.GoneInClearNotShow;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(widgetName, "widgetName");
                Room value = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                }
                C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getModuleName());
                if (value != null) {
                    c944720aaB.LJIIIIZZ(String.valueOf(value.getRoomId()), "room_id");
                }
                c944720aaB.LJ("status", String.valueOf(0));
                c944720aaB.LJ("widget_name", widgetName);
                c944720aaB.LIZ().LIZ();
            }
        }

        public static void LIZJ(String event, HashMap logMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            C2359291HGy.LIZLLL().sendLog(event, logMap, new C274780Aj3(), Room.class);
        }

        @JvmStatic
        public static void LIZLLL(DataCenter dataCenter, String clearType, Map map) {
            InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
            Intrinsics.checkNotNullParameter(clearType, "clearType");
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            map2.put("clear_type", clearType);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtFl1 = roomContextLIZLLL.Fl1()) != null) {
                interfaceC1162204ZtFl1.setValue(clearType);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_screen_clear", map2, C274780Aj3.class, Room.class);
        }

        @JvmStatic
        public static void LJFF(DataCenter dataCenter, String clearType, Map map) {
            InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
            Intrinsics.checkNotNullParameter(clearType, "clearType");
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            map2.put("clear_type", clearType);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtFl1 = roomContextLIZLLL.Fl1()) != null) {
                interfaceC1162204ZtFl1.setValue(clearType);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_screen_clear_cancel", map2, C274780Aj3.class, Room.class);
        }
    }

    static {
        new Companion();
    }
}
