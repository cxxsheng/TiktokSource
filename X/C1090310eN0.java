package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eN0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090310eN0 {
    public static void LIZIZ(SharePackage sharePackage, String platform) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(platform, "platform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("to_user_id", "null");
        linkedHashMap.put("conversation_id", "null");
        linkedHashMap.put("enter_method", "group_invite_panel");
        linkedHashMap.put("enter_from", "chat_setting");
        linkedHashMap.put("platform", platform);
        C1866710yZG.LJFF("im_group_friend_share_click", linkedHashMap);
    }

    public static void LIZ(SharePackage sharePackage, String platform) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(platform, "platform");
        String string = sharePackage.getExtras().getString("author_id");
        long j = sharePackage.getExtras().getLong("emoji_resource_id");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "store_emoji_detail");
        c1849320y7D.LJIJJLI(j, "emoji_author_id");
        c1849320y7D.LJJIFFI("author_id", string);
        c1849320y7D.LJJIFFI("platform", platform);
        c1849320y7D.LJJIFFI("enter_method", "click_share_button");
        C1866710yZG.LJFF("share_emoji", c1849320y7D.builder());
    }
}
