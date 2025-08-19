package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208691BPs {
    public static final C2208691BPs LIZ = new C2208691BPs();
    public static final HashBiMap<String, Integer> LIZIZ;
    public static int LIZJ;

    static {
        HashBiMap<String, Integer> map = HashBiMap.create();
        LIZIZ = map;
        LIZJ = EnvDetectWindow.WINDOW_MASK;
        Intrinsics.checkNotNullExpressionValue(map, "map");
        map.put("homepage_nearby", 7);
        map.put("homepage_follow", 1);
        map.put("homepage_hot", 0);
        map.put("homepage_familiar", 22);
        map.put("homepage_mall", 37);
        map.put("homepage_activity", 51);
        map.put("homepage_activity2", 61);
        map.put("homepage_activity3", 62);
        map.put("homepage_hangout", 39);
        map.put("homepage_tablive", 49);
        map.put("homepage_mediumvideo", 74);
        map.put("homepage_video_hotsoon", 72);
        map.put("homepage_shopping_lite", 52);
        map.put("homepage_novel_lite", 64);
        map.put("homepage_fusion_content", 70);
        map.put("homepage_pad_hot", 54);
        map.put("homepage_pad_game", 50);
        map.put("homepage_pad_campaign", 53);
        map.put("homepage_pad_web", 55);
        map.put("homepage_pad_cinema", 57);
        map.put("homepage_pad_kids", 73);
        map.put("homepage_groupon", 76);
        map.put("homepage_theater", 81);
        synchronized (C2208691BPs.class) {
            LIZ("homepage_hot_container");
            LIZ("homepage_square");
            LIZ("homepage_playlet_stream");
            LIZ("homepage_playlet_cinema");
            LIZ("homepage_pad_kids_v2");
            LIZ("homepage_mediumvideo_feed");
            LIZ("homepage_live_double");
        }
    }

    public static String LIZJ(int i) {
        return LIZIZ.inverse().get(Integer.valueOf(i));
    }

    public static String LJ(String str) {
        if (str == null) {
            return "";
        }
        String str2 = (String) ((HashMap) InterfaceC1147250fqq.LIZ).get(LIZIZ.get(str));
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static void LIZ(String str) {
        HashBiMap<String, Integer> map = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(map, "map");
        map.put(str, Integer.valueOf(LIZJ));
        Map<Integer, String> sFeedListTypeMap = InterfaceC1147250fqq.LIZ;
        Intrinsics.checkNotNullExpressionValue(sFeedListTypeMap, "sFeedListTypeMap");
        ((HashMap) sFeedListTypeMap).put(Integer.valueOf(LIZJ), str);
        LIZJ++;
    }

    public static String LIZLLL(String tetrisPageName) {
        Intrinsics.checkNotNullParameter(tetrisPageName, "tetrisPageName");
        Map<Integer, String> sFeedListTypeMap = InterfaceC1147250fqq.LIZ;
        Intrinsics.checkNotNullExpressionValue(sFeedListTypeMap, "sFeedListTypeMap");
        for (Map.Entry entry : ((HashMap) sFeedListTypeMap).entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), tetrisPageName)) {
                return LIZIZ.inverse().get(entry.getKey());
            }
        }
        return null;
    }

    public static int LIZIZ(String str) {
        int i;
        if (str == null) {
            return -1;
        }
        HashBiMap<String, Integer> hashBiMap = LIZIZ;
        Integer num = hashBiMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (C2208691BPs.class) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" getFeedListType ");
            sb.append(LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg.getClass();
                PLog.LJFF("FeedListTypeIdConverter", strRelease);
            }
            hashBiMap.put(str, Integer.valueOf(LIZJ));
            Map<Integer, String> sFeedListTypeMap = InterfaceC1147250fqq.LIZ;
            Intrinsics.checkNotNullExpressionValue(sFeedListTypeMap, "sFeedListTypeMap");
            ((HashMap) sFeedListTypeMap).put(Integer.valueOf(LIZJ), str);
            i = LIZJ;
            LIZJ = i + 1;
        }
        return i;
    }
}
