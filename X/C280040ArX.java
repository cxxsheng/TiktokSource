package X;

import com.bytedance.android.livelite.feed.LiveFeedDynamicConfig;
import com.bytedance.android.livelite.feed.LiveFeedUrlLiveMergeClickConfig;
import com.bytedance.android.livelite.feed.LiveInnerUrl;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ArX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280040ArX {
    public static final /* synthetic */ C280040ArX LIZ = new C280040ArX();
    public static final C280080Arb<LiveFeedUrlLiveMergeClickConfig> LIZIZ = new C280080Arb<>("live_feed_live_merge_click", LiveFeedUrlLiveMergeClickConfig.class, new LiveFeedUrlLiveMergeClickConfig("", "https://webcast-open.douyin.com/webcast/content_open/feed/?is_draw=1&channel_id=160001"));
    public static final C280030ArW LIZJ = new C280030ArW("live_check_json_total_switch", true);
    public static final C280030ArW LIZLLL = new C280030ArW("live_check_json_switch", true);
    public static final C279080Apz LJ = new C279080Apz();
    public static final C280080Arb<LiveFeedDynamicConfig> LJFF = new C280080Arb<>("live_feed_dynamic_config_v2", LiveFeedDynamicConfig.class, new LiveFeedDynamicConfig(true, null, null, null));
    public static final C280030ArW LJI = new C280030ArW("live_bundle_opt_switch", true);
    public static final C280080Arb<List<C278040AoJ>> LJII;
    public static final C280080Arb<List<LiveInnerUrl>> LJIIIIZZ;
    public static final C280030ArW LJIIIZ;
    public static final C280070Ara LJIIJ;
    public static final C280030ArW LJIIJJI;
    public static final C280080Arb<List<String>> LJIIL;

    static {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Type type = new TypeToken<List<? extends C278040AoJ>>() { // from class: X.0ArY
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        LJII = new C280080Arb<>("feed_drawer_urls", type, listEmptyList);
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        Type type2 = new TypeToken<List<? extends LiveInnerUrl>>() { // from class: X.0ArZ
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        LJIIIIZZ = new C280080Arb<>("draw_urls", type2, listEmptyList2);
        LJIIIZ = new C280030ArW("live_enable_handle_sei_frequency_control", false);
        LJIIJ = new C280070Ara();
        LJIIJJI = new C280030ArW("live_enable_handle_source_switch", true);
        new C280030ArW("live_enable_net_log", true);
        LJIIL = new C280080Arb<>("live_sei_source_list", List.class, Arrays.asList("TTLiveSDK_Android", "TTLiveSDK_IOS", "TTLiveSDK_Windows", "app_data", "ktv_sei", "ktv_midi_sei", "ktv_hot_sei", "ktv_score_sei", "interact_video_sei", "ktv_midi_feedback_sei", "ktv_order_song_sei"));
    }
}
