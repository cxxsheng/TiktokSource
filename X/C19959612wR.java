package X;

import android.text.TextUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.12wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959612wR implements InterfaceC594602Dl {
    public static final C19959612wR a = new C19959612wR();
    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"stay_time", "play_time", "enter_personal_tab", "enter_profile_visitor", "play_history_anchor_click", "show_tandian_entrance", "click_tandian_entrance", "video_play", "video_play_finish", "click_comment_button", "like", "enter_navigation", "click_add_friends"});

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return b;
    }

    public static C19960012wV LIZLLL(C19948512ue c19948512ue) {
        if (C19960012wV.LJI && TextUtils.equals("others_homepage", c19948512ue.LJIIIZ("enter_from"))) {
            C19959812wT c19959812wT = C19960012wV.LIZLLL;
            return C19959812wT.LIZIZ(LJ(c19948512ue));
        }
        return null;
    }

    public static C0ISC LIZJ(C19948512ue c19948512ue) {
        if (C19960112wW.LJFF && TextUtils.equals("personal_homepage", c19948512ue.LJIIIZ("enter_from"))) {
            C19959912wU c19959912wU = C19960112wW.LIZIZ;
            return C19959912wU.LIZ();
        }
        if (C19960012wV.LJI && TextUtils.equals("others_homepage", c19948512ue.LJIIIZ("enter_from"))) {
            C19959812wT c19959812wT = C19960012wV.LIZLLL;
            return C19959812wT.LIZIZ(LJ(c19948512ue));
        }
        return null;
    }

    public static String LJ(C19948512ue c19948512ue) {
        Aweme awemeLJIIJJI;
        User author;
        String strLJIIIZ = c19948512ue.LJIIIZ("to_user_id");
        if (strLJIIIZ == null) {
            String strLJIIIZ2 = c19948512ue.LJIIIZ("author_id");
            if (strLJIIIZ2 == null) {
                String strLJIIIZ3 = c19948512ue.LJIIIZ("feeds_group_id");
                if (strLJIIIZ3 == null) {
                    strLJIIIZ3 = c19948512ue.LJIIIZ("from_group_id");
                }
                AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(strLJIIIZ3);
                if (abstractC19939512tCLJ != null && (awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI()) != null && (author = awemeLJIIJJI.getAuthor()) != null) {
                    return author.getUid();
                }
                return null;
            }
            return strLJIIIZ2;
        }
        return strLJIIIZ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(String event, C19948512ue params) {
        C19960112wW c19960112wWLIZ;
        C19960112wW c19960112wWLIZ2;
        C0ISC c0iscLIZJ;
        C0ISC c0iscLIZJ2;
        C0ISC c0iscLIZJ3;
        C19960012wV c19960012wVLIZLLL;
        C19960012wV c19960012wVLIZLLL2;
        C0ISC c0iscLIZJ4;
        C0ISC c0iscLIZJ5;
        C0ISC c0iscLIZJ6;
        C0ISC c0iscLIZJ7;
        C19960112wW c19960112wWLIZ3;
        C19960012wV c19960012wVLIZLLL3;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!b.contains(event)) {
        }
        switch (event.hashCode()) {
            case -2048901959:
                if (event.equals("click_tandian_entrance") && (c19960012wVLIZLLL3 = LIZLLL(params)) != null) {
                    c19960012wVLIZLLL3.LIZ("clk_tandian", Float.valueOf(1.0f), false);
                    break;
                }
                break;
            case -2014291855:
                if (event.equals("enter_profile_visitor") && C19960112wW.LJFF && TextUtils.equals("personal_homepage", params.LJIIIZ("enter_from")) && (c19960112wWLIZ3 = C19959912wU.LIZ()) != null) {
                    c19960112wWLIZ3.LIZ("enter_visitor", Float.valueOf(1.0f), false);
                    break;
                }
                break;
            case -1947331341:
                if (event.equals("stay_time") && (c0iscLIZJ7 = LIZJ(params)) != null) {
                    c0iscLIZJ7.LIZ("stay_time", Integer.valueOf(C19948812uh.LIZLLL(params)), false);
                    break;
                }
                break;
            case -1877516040:
                if (event.equals("play_time") && (c0iscLIZJ6 = LIZJ(params)) != null) {
                    int iLIZLLL = C19948812uh.LIZLLL(params);
                    JSONArray jSONArrayLJI = C19948712ug.LJI(c0iscLIZJ6, "playtime");
                    if (jSONArrayLJI == null) {
                        jSONArrayLJI = new JSONArray();
                    }
                    jSONArrayLJI.put(iLIZLLL);
                    c0iscLIZJ6.LJFF(jSONArrayLJI, "playtime");
                    if (1 <= iLIZLLL && iLIZLLL < 2000) {
                        c0iscLIZJ6.LIZ(FreeSpaceBox.TYPE, 1, false);
                        break;
                    }
                }
                break;
            case -1617968008:
                if (event.equals("video_play") && (c0iscLIZJ5 = LIZJ(params)) != null) {
                    c0iscLIZJ5.LIZ("vv", 1, false);
                    break;
                }
                break;
            case -1330248535:
                if (event.equals("click_comment_button") && (c0iscLIZJ4 = LIZJ(params)) != null) {
                    c0iscLIZJ4.LIZ(UGCMonitor.EVENT_COMMENT, 1, false);
                    break;
                }
                break;
            case -1010090636:
                if (event.equals("play_history_anchor_click") && (c19960012wVLIZLLL2 = LIZLLL(params)) != null) {
                    c19960012wVLIZLLL2.LIZ("play_anchor", Float.valueOf(1.0f), false);
                    break;
                }
                break;
            case -880205852:
                if (event.equals("show_tandian_entrance") && (c19960012wVLIZLLL = LIZLLL(params)) != null) {
                    c19960012wVLIZLLL.LIZ("show_tandian", Float.valueOf(1.0f), false);
                    break;
                }
                break;
            case -399362275:
                if (event.equals("enter_personal_tab") && (c0iscLIZJ3 = LIZJ(params)) != null) {
                    c0iscLIZJ3.LJI("tab_cnt", Integer.valueOf(params.LJFF("tabs_count")), false);
                    c0iscLIZJ3.LIZ("enter_tab", Float.valueOf(1.0f), false);
                    break;
                }
                break;
            case -17674694:
                if (event.equals("video_play_finish") && (c0iscLIZJ2 = LIZJ(params)) != null) {
                    c0iscLIZJ2.LIZ("finish", 1, false);
                    break;
                }
                break;
            case 3321751:
                if (event.equals("like") && (c0iscLIZJ = LIZJ(params)) != null) {
                    c0iscLIZJ.LIZ("like", 1, false);
                    break;
                }
                break;
            case 704979419:
                if (event.equals("enter_navigation") && C19960112wW.LJFF && TextUtils.equals("personal_homepage", params.LJIIIZ("enter_from")) && (c19960112wWLIZ2 = C19959912wU.LIZ()) != null) {
                    c19960112wWLIZ2.LIZ("enter_setting", 1, false);
                    break;
                }
                break;
            case 1166823360:
                if (event.equals("click_add_friends") && C19960112wW.LJFF && TextUtils.equals("personal_homepage", params.LJIIIZ("enter_from")) && (c19960112wWLIZ = C19959912wU.LIZ()) != null) {
                    c19960112wWLIZ.LIZ("add_friend", 1, false);
                    break;
                }
                break;
        }
    }
}
