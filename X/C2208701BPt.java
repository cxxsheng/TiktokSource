package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请勿修改、新增调用")
/* renamed from: X.1BPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208701BPt {
    public static final Map<String, C20191813sn> LIZ;
    public static final Map<String, String> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("homepage_home", new C20191813sn("homepage_home", -1, "HOME", "", null, 16));
        linkedHashMap.put("homepage_familiar", new C20191813sn("homepage_familiar", 22, "FAMILIAR", "", "homepage_familiar"));
        linkedHashMap.put("homepage_publish", new C20191813sn("homepage_publish", -1, "PUBLISH", "", null, 16));
        linkedHashMap.put("homepage_profile", new C20191813sn("homepage_profile", -1, "USER", "", null, 16));
        linkedHashMap.put("homepage_notification", new C20191813sn("homepage_notification", -1, "NOTIFICATION", "", null, 16));
        linkedHashMap.put("homepage_friends", new C20191813sn("homepage_friends", -1, "FRIENDS", "", null, 16));
        linkedHashMap.put("homepage_theater", new C20191813sn("homepage_theater", -1, "THEATER", "", null, 16));
        linkedHashMap.put("homepage_more", new C20191813sn("homepage_more", 44, "", "", ""));
        linkedHashMap.put("homepage_hot_container", new C20191813sn("homepage_hot_container", -1, "", "", null, 16));
        linkedHashMap.put("homepage_hot", new C20191813sn("homepage_hot", 0, "", "", "homepage_hot"));
        linkedHashMap.put("homepage_square", new C20191813sn("homepage_square", -1, "", "", null, 16));
        linkedHashMap.put("homepage_follow", new C20191813sn("homepage_follow", 1, "FOLLOW", "", "homepage_follow"));
        linkedHashMap.put("homepage_nearby", new C20191813sn("homepage_nearby", 7, "NEARBY", "nearby", "nearby"));
        linkedHashMap.put("homepage_mall", new C20191813sn("homepage_mall", 37, "MALL", "douyin_mall", null, 16));
        linkedHashMap.put("homepage_learning", new C20191813sn("homepage_learning", 31, "", "learn", "homepage_learn"));
        linkedHashMap.put("homepage_pad_hot", new C20191813sn("homepage_pad_hot", 54, "", "hotspot", "homepage_pad_hot"));
        linkedHashMap.put("homepage_hangout", new C20191813sn("homepage_hangout", 39, "", "hangout", "homepage_hangout"));
        linkedHashMap.put("activity", new C20191813sn("activity", -1, "", "", null, 16));
        linkedHashMap.put("homepage_tablive", new C20191813sn("homepage_tablive", 49, "", "live", "homepage_tablive"));
        linkedHashMap.put("homepage_flower", new C20191813sn("homepage_flower", 38, "", "flower", null, 16));
        linkedHashMap.put("homepage_olympic", new C20191813sn("homepage_olympic", 38, "", "hotspot_olympic", null, 16));
        linkedHashMap.put("homepage_shopping_lite", new C20191813sn("homepage_shopping_lite", 52, "SHOPPING", "", "homepage_shopping_lite"));
        linkedHashMap.put("homepage_novel_lite", new C20191813sn("homepage_novel_lite", 64, "", "", "homepage_novel_lite"));
        linkedHashMap.put("homepage_pad_game", new C20191813sn("homepage_pad_game", 50, "", "homepage_pad_game", "homepage_pad_game"));
        linkedHashMap.put("homepage_pad_campaign", new C20191813sn("homepage_pad_campaign", 53, "", "", "homepage_pad_campaign"));
        linkedHashMap.put("homepage_pad_web", new C20191813sn("homepage_pad_web", 55, "", "", "homepage_pad_web"));
        linkedHashMap.put("homepage_pad_cinema", new C20191813sn("homepage_pad_cinema", 57, "", "", "homepage_pad_cinema"));
        linkedHashMap.put("homepage_pad_kids", new C20191813sn("homepage_pad_kids", 73, "", "", "homepage_pad_kids"));
        linkedHashMap.put("homepage_fusion_content", new C20191813sn("homepage_fusion_content", 70, "", "", "homepage_multiple_content"));
        linkedHashMap.put("homepage_video_hotsoon", new C20191813sn("homepage_video_hotsoon", 72, "", "", null, 16));
        linkedHashMap.put("homepage_mediumvideo", new C20191813sn("homepage_mediumvideo", 74, "", "", null, 16));
        linkedHashMap.put("homepage_left_sidebar", new C20191813sn("homepage_left_sidebar", -1, "", "", null, 16));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("homepage_activity", "activity_topic_tab");
        linkedHashMap2.put("homepage_activity2", "activity2_topic_tab");
        linkedHashMap2.put("homepage_activity3", "activity3_topic_tab");
        LIZIZ = linkedHashMap2;
    }

    @JvmStatic
    public static final C20191813sn LIZ(String str) {
        if (str == null) {
            return null;
        }
        C20191813sn c20191813sn = (C20191813sn) ((LinkedHashMap) LIZ).get(str);
        if (c20191813sn != null) {
            return c20191813sn;
        }
        C1BTA c1bta = C1BTA.LIZIZ;
        if (!c1bta.LJIJJ(str)) {
            return null;
        }
        return new C20191813sn(str, c1bta.LJIJI(str), null, null, (String) ((LinkedHashMap) LIZIZ).get(str), 12);
    }

    @JvmStatic
    public static final String LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (Intrinsics.areEqual(((C20191813sn) entry.getValue()).LJ, eventType)) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LIZJ(int i) {
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (((C20191813sn) entry.getValue()).LIZIZ == i) {
                return (String) entry.getKey();
            }
        }
        return C1BTA.LIZIZ.getTabId(i);
    }

    @JvmStatic
    public static final String LIZLLL(String str) {
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (Intrinsics.areEqual(((C20191813sn) entry.getValue()).LIZLLL, str)) {
                return (String) entry.getKey();
            }
        }
        return null;
    }
}
