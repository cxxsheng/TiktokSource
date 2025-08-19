package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698200uBT {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static Pair<Integer, Integer> LIZIZ = new Pair<>(0, 0);

    public static void LIZJ(String str, Aweme aweme, PocketDialogShowType pocketDialogShowType) {
        String str2;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (pocketDialogShowType == PocketDialogShowType.AUTO) {
            str2 = "auto";
        } else {
            str2 = "click";
        }
        linkedHashMap.put("open_way", str2);
        if (C1695110u6U.LIZ()) {
            str3 = "lynx";
        } else {
            str3 = "native";
        }
        linkedHashMap.put("container", str3);
        C1697090u9g.LJIILJJIL(str, "playlet_episode_dialog_container_show", linkedHashMap, aweme, null);
    }

    public static void LIZ(Aweme aweme, int i, PocketDialogShowType pocketDialogShowType, boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("in_frequency_control", str);
        linkedHashMap.put("update_type", String.valueOf(i));
        if (pocketDialogShowType == PocketDialogShowType.AUTO) {
            str2 = "auto";
        } else {
            str2 = "click";
        }
        linkedHashMap.put("open_way", str2);
        C1697090u9g.LJIILJJIL("playlet", "playlet_lynx_episode_panel_client_receive_load_more", linkedHashMap, aweme, null);
    }

    public static void LIZLLL(C1698240uBX c1698240uBX, long j, PocketDialogShowType pocketDialogShowType, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(c1698240uBX, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("process_duration", String.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("update_type", String.valueOf(c1698240uBX.LIZLLL.getValue()));
        if (pocketDialogShowType == PocketDialogShowType.AUTO) {
            str = "auto";
        } else {
            str = "click";
        }
        linkedHashMap.put("open_way", str);
        C1697090u9g.LJIILJJIL("playlet", "playlet_lynx_episode_panel_process_playlet_list", linkedHashMap, aweme, null);
    }

    public static void LIZIZ(String scheme, long j, Aweme aweme, boolean z, PocketDialogShowType pocketDialogShowType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("load_url", scheme);
        linkedHashMap.put("load_duration", String.valueOf(j));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("load_result", str);
        if (pocketDialogShowType == PocketDialogShowType.AUTO) {
            str2 = "auto";
        } else {
            str2 = "click";
        }
        linkedHashMap.put("open_way", str2);
        C1697090u9g.LJIILJJIL("playlet", "playlet_lynx_episode_panel_load_result", linkedHashMap, aweme, null);
    }

    public static void LJ(long j, String switchAwemeId, String consumeType, PocketDialogShowType pocketDialogShowType, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(switchAwemeId, "switchAwemeId");
        Intrinsics.checkNotNullParameter(consumeType, "consumeType");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("switch_aweme_id", switchAwemeId);
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("consume_type", consumeType);
        if (pocketDialogShowType == PocketDialogShowType.AUTO) {
            str = "auto";
        } else {
            str = "click";
        }
        linkedHashMap.put("open_way", str);
        C1697090u9g.LJIILJJIL("playlet", "playlet_episode_receive_switch_episode", linkedHashMap, aweme, null);
    }
}
