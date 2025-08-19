package X;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19952912vM implements InterfaceC594602Dl {
    public static final C19952912vM a = new C19952912vM();
    public static List<String> b = new ArrayList();
    public static final Set<String> c = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_homepage_hot", "enter_homepage_ecom", "enter_homepage_follow", "enter_homepage_familiar", "enter_homepage_fresh", "enter_homepage_message", "enter_personal_homepage", "enter_personal_detail", "enter_homepage_friends", "enter_homepage_hangout", "enter_homepage_trending", "enter_homepage_learn", "enter_homepage_baike", "shoot", "enter_search", "click_comment_button", "enter_personal_detail", "enter_music_detail", "click_more_button", "enter_tag_detail", "poi_click", "enter_home_sidebar", "video_play", "livesdk_live_play", "share", "like", "follow", "favourite_video"});

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return c;
    }

    public final boolean LIZJ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.hashCode()) {
            case -1617968008:
                if (!event.equals("video_play")) {
                    return false;
                }
                return true;
            case -1330248535:
                if (!event.equals("click_comment_button")) {
                    return false;
                }
                return true;
            case -1268958287:
                if (!event.equals("follow")) {
                    return false;
                }
                return true;
            case -1213756323:
                if (!event.equals("enter_tag_detail")) {
                    return false;
                }
                return true;
            case -1115125979:
                if (!event.equals("click_more_button")) {
                    return false;
                }
                return true;
            case -795864119:
                if (!event.equals("enter_personal_detail")) {
                    return false;
                }
                return true;
            case -405326491:
                if (!event.equals("favourite_video")) {
                    return false;
                }
                return true;
            case 3321751:
                if (!event.equals("like")) {
                    return false;
                }
                return true;
            case 109400031:
                if (!event.equals("share")) {
                    return false;
                }
                return true;
            case 1120107347:
                if (!event.equals("poi_click")) {
                    return false;
                }
                return true;
            case 1438590386:
                if (!event.equals("enter_music_detail")) {
                    return false;
                }
                return true;
            case 1499179894:
                if (!event.equals("livesdk_live_play")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(String event, C19948512ue params) throws ParseException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (c.contains(event) && LIZJ(event)) {
            if (Intrinsics.areEqual(event, "video_play")) {
                b = new ArrayList();
                C19952712vK.LIZIZ.getClass();
                C19952712vK.LJIIIZ(event);
            } else {
                if (((ArrayList) b).contains(event)) {
                    return;
                }
                ((ArrayList) b).add(event);
                C19952712vK.LIZIZ.getClass();
                C19952712vK.LJIIIZ(event);
            }
        }
    }
}
