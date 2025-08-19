package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731950v3u {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, String str) {
        String str2;
        if (i == 0) {
            str2 = "private_chat";
        } else {
            str2 = "group_chat";
        }
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LLFII(str2, "click", str);
    }

    public static void LIZ(Aweme aweme, String enterFrom, String previousPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getDetailFeed().LJIIIZ();
        if (Intrinsics.areEqual(enterFrom, "unread_video") && aweme != null) {
            HashMap map = new HashMap();
            map.put("enter_from", enterFrom);
            map.put("previous_page", previousPage);
            String authorUid = aweme.getAuthorUid();
            String str = "";
            if (authorUid == null) {
                authorUid = "";
            }
            map.put("author_id", authorUid);
            String aid = aweme.getAid();
            if (aid != null) {
                str = aid;
            }
            map.put("group_id", str);
            map.put("section_type", "message");
            platformAbility.getFamiliar().LJIILL();
            C1866710yZG.LJFF("friend_interaction_section_click", map);
        }
    }
}
