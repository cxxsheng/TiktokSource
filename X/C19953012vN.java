package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19953012vN implements InterfaceC594602Dl {
    public static final C19953012vN a = new C19953012vN();
    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_homepage_hot", "enter_homepage_ecom", "enter_homepage_follow", "enter_homepage_familiar", "enter_homepage_fresh", "enter_homepage_message", "enter_personal_homepage", "enter_personal_detail", "enter_homepage_friends", "enter_homepage_hangout", "enter_homepage_trending", "enter_homepage_learn", "enter_homepage_baike", "shoot", "enter_search", "click_comment_button", "enter_personal_detail", "enter_music_detail", "click_more_button", "enter_tag_detail", "poi_click", "enter_home_sidebar", "video_play", "livesdk_live_play", "enter_homepage_square", "publish", "post_comment"});
    public static final Map<String, String> c = MapsKt__MapsKt.mapOf(new Pair("enter_homepage_hot", "hot"), new Pair("enter_homepage_ecom", "ecom"), new Pair("enter_homepage_follow", "follow"), new Pair("enter_homepage_message", "message"), new Pair("enter_homepage_friends", "friends"), new Pair("enter_homepage_fresh", "fresh"), new Pair("enter_homepage_familiar", "familiar"), new Pair("enter_personal_homepage", "personal"), new Pair("shoot", "shoot"), new Pair("enter_search", "search"), new Pair("enter_home_sidebar", "slide"), new Pair("click_comment_button", UGCMonitor.EVENT_COMMENT), new Pair("click_more_button", "more"), new Pair("enter_personal_detail", "detail"), new Pair("enter_music_detail", "music"), new Pair("enter_homepage_hangout", "hangout"), new Pair("enter_homepage_trending", "trending"), new Pair("enter_homepage_learn", "learn"), new Pair("enter_homepage_baike", "baike"), new Pair("livesdk_live_play", "live"), new Pair("enter_homepage_square", "square"));
    public static final Map<String, String> d = MapsKt__MapsKt.mapOf(new Pair("homepage_hot", "hot"), new Pair("others_homepage", "detail"), new Pair("homepage_follow", "follow"), new Pair("homepage_familiar", "familiar"), new Pair("homepage_fresh", "fresh"), new Pair("personal_homepage", "personal"), new Pair("compilation_play", "compilation"), new Pair("homepage_hangout", "hangout"), new Pair("homepage_trending", "trending"), new Pair("search_result", "search"), new Pair("message", "message"), new Pair("chat", "friends"), new Pair("homepage_square", "square"));
    public static final Map<String, String> e = MapsKt__MapsKt.mapOf(new Pair("publish", "publish"), new Pair("post_comment", "post_comment"));

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return b;
    }

    public final boolean LIZJ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.hashCode()) {
            case -1617968008:
                if (!event.equals("video_play")) {
                    return true;
                }
                return false;
            case -1330248535:
                if (!event.equals("click_comment_button")) {
                    return true;
                }
                return false;
            case -1213756323:
                if (!event.equals("enter_tag_detail")) {
                    return true;
                }
                return false;
            case -1115125979:
                if (!event.equals("click_more_button")) {
                    return true;
                }
                return false;
            case -795864119:
                if (!event.equals("enter_personal_detail")) {
                    return true;
                }
                return false;
            case 1120107347:
                if (!event.equals("poi_click")) {
                    return true;
                }
                return false;
            case 1438590386:
                if (!event.equals("enter_music_detail")) {
                    return true;
                }
                return false;
            case 1499179894:
                if (!event.equals("livesdk_live_play")) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(String event, C19948512ue params) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!b.contains(event)) {
            return;
        }
        if (LIZJ(event)) {
            C19950012ut.LIZIZ.LIZ(event, Float.valueOf(1.0f), false);
        }
        Map<String, String> map = e;
        if (map.containsKey(event)) {
            C19950012ut c19950012ut = C19950012ut.LIZIZ;
            String str = map.get(event);
            c19950012ut.getClass();
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("latest_");
                sb.append(str);
                sb.append("_time_ms");
                C199926134f.LJIIL(StringBuilderCache.release(sb), System.currentTimeMillis());
            }
        }
        Map<String, String> map2 = c;
        if (map2.containsKey(event)) {
            C19950012ut c19950012ut2 = C19950012ut.LIZIZ;
            String str2 = map2.get(event);
            c19950012ut2.getClass();
            C19950012ut.LJIIIZ(str2);
            return;
        }
        if (!Intrinsics.areEqual("video_play", event) || (strLJIIIZ = params.LJIIIZ("enter_from")) == null) {
            return;
        }
        C19950012ut c19950012ut3 = C19950012ut.LIZIZ;
        String str3 = d.get(strLJIIIZ);
        c19950012ut3.getClass();
        C19950012ut.LJIIIZ(str3);
    }
}
