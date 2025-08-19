package X;

import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.Author;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740800vIB {
    public static List<String> LIZ;

    public static String LJ(String authorSecId) {
        List<String> list;
        Intrinsics.checkNotNullParameter(authorSecId, "authorSecId");
        List<String> list2 = LIZ;
        if (list2 != null && !list2.isEmpty() && (list = LIZ) != null && list.contains(authorSecId)) {
            return "activated";
        }
        return "nonactivated";
    }

    public static String[] LIZJ(List list) {
        String secUid;
        ArrayList arrayList = new ArrayList();
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Author author = ((Emoji) it.next()).getAuthor();
                if (author != null && (secUid = author.getSecUid()) != null && !arrayList.contains(secUid)) {
                    arrayList.add(secUid);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String LIZLLL(int i, boolean z) {
        if (i == 0) {
            if (z) {
                return "group";
            }
            return "private";
        }
        if (1 == i) {
            return "video_comment";
        }
        return null;
    }

    public static void LJFF(String authorId, String showType) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(showType, "showType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("anchor_id", authorId);
        c1849320y7DLJI.LJJIFFI("livevip_status", LJ(authorId));
        c1849320y7DLJI.LJJIFFI("show_type", showType);
        platformAbility.getMobEvent().onEventV3("livesdk_livevip_emoji_show", c1849320y7DLJI.builder());
    }

    public static void LIZIZ(String authorId, String showType, String buttonType) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("anchor_id", authorId);
        c1849320y7DLJI.LJJIFFI("room_id", "");
        c1849320y7DLJI.LJJIFFI("show_type", showType);
        c1849320y7DLJI.LJJIFFI("btn_type", buttonType);
        c1849320y7DLJI.LJJIFFI("livevip_status", LJ(authorId));
        platformAbility.getMobEvent().onEventV3("livesdk_livevip_emoji_transfer_page_click", c1849320y7DLJI.builder());
    }

    public static void LIZ(String enterFrom, int i, boolean z, List list) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJI(LIZJ(list), "anchor_id");
        String strLIZLLL = LIZLLL(i, z);
        if (strLIZLLL != null) {
            c1849320y7DLJI.LJJIFFI("chat_type", strLIZLLL);
        }
        c1849320y7DLJI.LJJIFFI("enter_from", enterFrom);
        c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, "chat");
        platformAbility.getMobEvent().onEventV3("add_emoji_from_store", c1849320y7DLJI.builder());
    }
}
