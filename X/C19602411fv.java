package X;

import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19602411fv {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(int i, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        HashMap map = new HashMap();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (i != 0) {
            String str22 = "";
            if (i != 1) {
                if (i == 2) {
                    map.put("promote_scene", "official");
                    if (c19602311fu == null || (str13 = c19602311fu.C) == null) {
                        str13 = "";
                    }
                    map.put("official_enter_from", str13);
                    if (c19602311fu == null || (str14 = c19602311fu.E) == null) {
                        str14 = "";
                    }
                    map.put("launch_from", str14);
                    if (c19602311fu == null || (str15 = c19602311fu.F) == null) {
                        str15 = "";
                    }
                    map.put("location", str15);
                    if (c19602311fu == null || (str16 = c19602311fu.G) == null) {
                        str16 = "";
                    }
                    map.put(Scene.SCENE_SERVICE, str16);
                    if (c19602311fu == null || (str17 = c19602311fu.g) == null) {
                        str17 = "";
                    }
                    map.put("enter_from", str17);
                    if (c19602311fu == null || (str18 = c19602311fu.o) == null) {
                        str18 = "";
                    }
                    map.put("ad_plan_id", str18);
                    if (c19602311fu == null || (str19 = c19602311fu.x) == null) {
                        str19 = "";
                    }
                    map.put("is_other_channel", str19);
                    if (c19602311fu == null || (str20 = c19602311fu.y) == null) {
                        str20 = "";
                    }
                    map.put("log_extra", str20);
                    if (c19602311fu != null && (str21 = c19602311fu.z) != null) {
                        str22 = str21;
                    }
                    map.put("value", str22);
                }
                return map;
            }
            if (z) {
                if (c19602311fu == null || (str9 = c19602311fu.f) == null) {
                    str9 = "";
                }
                map.put("author_id", str9);
                if (c19602311fu == null || (str10 = c19602311fu.A) == null) {
                    str10 = "";
                }
                map.put("shoot_way", str10);
                if (c19602311fu == null || (str11 = c19602311fu.B) == null) {
                    str11 = "";
                }
                map.put("creation_id", str11);
                if (c19602311fu != null && (str12 = c19602311fu.g) != null) {
                    str22 = str12;
                }
                map.put("enter_from", str22);
                map.put("promote_scene", UGCMonitor.TYPE_VIDEO);
                return map;
            }
            if (c19602311fu == null || (str = c19602311fu.f) == null) {
                str = "";
            }
            map.put("author_id", str);
            if (c19602311fu == null || (str2 = c19602311fu.h) == null) {
                str2 = "";
            }
            map.put("enter_from", str2);
            if (c19602311fu == null || (str3 = c19602311fu.i) == null) {
                str3 = "";
            }
            map.put("log_pb", str3);
            if (c19602311fu == null || (str4 = c19602311fu.k) == null) {
                str4 = "";
            }
            map.put("group_id", str4);
            if (c19602311fu == null || (str5 = c19602311fu.f3983m) == null) {
                str5 = "";
            }
            map.put("enter_method", str5);
            if (c19602311fu == null || (str6 = c19602311fu.n) == null) {
                str6 = "";
            }
            map.put("game_promote_entrance_from", str6);
            map.put("promote_scene", UGCMonitor.TYPE_VIDEO);
            if (c19602311fu == null || (str7 = c19602311fu.o) == null) {
                str7 = "";
            }
            map.put("ad_plan_id", str7);
            if (c19602311fu != null && (str8 = c19602311fu.p) != null) {
                str22 = str8;
            }
            map.put("is_from_ad", str22);
            return map;
        }
        return C19552811Vb.LIZLLL("Room", "PageSourceLog", "LiveAdLog");
    }

    public static void LIZIZ(boolean z, int i, String eventName, Map logMap, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
        HashMap<String, String> map2 = null;
        if (!(c1627510sLSLJFF instanceof C19602311fu)) {
            c1627510sLSLJFF = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
        if (c19602311fu != null) {
            map2 = c19602311fu.M;
        }
        HashMap map3 = new HashMap();
        if (map2 != null && (!map2.isEmpty())) {
            map3.putAll(map2);
        }
        if (!logMap.isEmpty()) {
            map3.putAll(logMap);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Object obj = map3.get("enter_from");
                    if (obj != null) {
                        map3.put("game_promote_enter_from", obj);
                    }
                    map3.remove("anchor_id");
                    map3.remove("room_id");
                    map3.remove("live_type");
                    map3.remove("function_type");
                    map3.putAll(LIZ(2, false));
                    if (map != null && (!map.isEmpty())) {
                        map3.putAll(map);
                    }
                    C19552811Vb.LJI(eventName, new String[0], map3);
                    return;
                }
                return;
            }
            Object obj2 = map3.get("enter_from");
            if (obj2 != null) {
                map3.put("game_promote_enter_from", obj2);
            }
            map3.remove("anchor_id");
            map3.remove("room_id");
            map3.remove("live_type");
            map3.remove("function_type");
            map3.putAll(LIZ(1, z));
            if (map != null && (!map.isEmpty())) {
                map3.putAll(map);
            }
            C19552811Vb.LJI(eventName, new String[0], map3);
            return;
        }
        map3.put("promote_scene", "live");
        C19552811Vb.LJI(eventName, new String[]{"Room", "PageSourceLog", "LiveAdLog"}, map3);
    }
}
