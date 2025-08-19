package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724780usL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map extraMap, SingleSessionInfo sessionInfo, int i) {
        String creativeId;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMAdLog imAdLog = sessionInfo.getImAdLog();
        String logExtra = null;
        if (imAdLog != null) {
            creativeId = imAdLog.getCreativeId();
        } else {
            creativeId = null;
        }
        IMAdLog imAdLog2 = sessionInfo.getImAdLog();
        if (imAdLog2 != null) {
            logExtra = imAdLog2.getLogExtra();
        }
        String enterFromForMob = sessionInfo.getEnterFromForMob();
        int enterFrom = sessionInfo.getEnterFrom();
        String enterMethodForMob = sessionInfo.getEnterMethodForMob();
        IMChatExt chatExt = sessionInfo.getChatExt();
        String str3 = "";
        if (chatExt == null || (str = chatExt.commerceScene) == null) {
            str = "";
        }
        IMChatExt chatExt2 = sessionInfo.getChatExt();
        if (chatExt2 == null || (str2 = chatExt2.objectId) == null) {
            str2 = "";
        }
        if (Intrinsics.areEqual(enterFromForMob, "ad_native_video") && Intrinsics.areEqual(enterMethodForMob, "slide_left")) {
            if (creativeId == null) {
                creativeId = "";
            }
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "ad_video_left_slide");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "ad_native_video") && Intrinsics.areEqual(enterMethodForMob, "click_head")) {
            if (creativeId == null) {
                creativeId = "";
            }
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "ad_video_click_avatar");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "ad_native_video") && Intrinsics.areEqual(enterMethodForMob, "ad_feed")) {
            if (creativeId == null) {
                creativeId = "";
            }
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "ad_video_click_store_name");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (i == 2) {
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "ad_native_video") && Intrinsics.areEqual(enterMethodForMob, "ad_anchor") && Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            if (creativeId == null) {
                creativeId = "";
            }
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "ad_video_click_consult_btn");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "ad_native_video") && Intrinsics.areEqual(enterMethodForMob, "") && Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            if (creativeId == null) {
                creativeId = "";
            }
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "ad_video_click_text");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "others_homepage") && Intrinsics.areEqual(enterMethodForMob, "video_anchor_label") && Intrinsics.areEqual(str, "comment_link")) {
            if (creativeId != null) {
                str3 = creativeId;
            }
            extraMap.put("commerce:ad_creative_id", str3);
            if (creativeId != null && creativeId.length() != 0 && !Intrinsics.areEqual(creativeId, "null") && logExtra != null && logExtra.length() != 0) {
                extraMap.put("commerce:enter_from", "ad_video_click_consult_anchor");
            } else {
                extraMap.put("commerce:enter_from", "aweme_click_consult_anchor");
            }
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "live_card") && Intrinsics.areEqual(enterMethodForMob, "card_consult_button") && Intrinsics.areEqual(str, "live")) {
            extraMap.put("commerce:enter_from", "live_click_consult_anchor");
            extraMap.put("commerce:live_room_id", str2);
            return;
        }
        if (Intrinsics.areEqual(enterFromForMob, "general_search") && Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && creativeId != null && creativeId.length() != 0 && logExtra != null && logExtra.length() != 0) {
            extraMap.put("commerce:ad_creative_id", creativeId);
            extraMap.put("commerce:enter_from", "search_ad");
            extraMap.put("commerce:aweme_id", str2);
            return;
        }
        if (enterFrom != 11 && enterFrom != 13 && enterFrom != 14) {
            if (!Intrinsics.areEqual(enterFromForMob, "others_homepage")) {
                return;
            }
            String secondPreviousPage = sessionInfo.getSecondPreviousPage();
            if (Intrinsics.areEqual(secondPreviousPage, "live")) {
                extraMap.put("commerce:enter_from", "live_user_profile_page");
                extraMap.put("commerce:live_room_id", str2);
                return;
            } else if (Intrinsics.areEqual(secondPreviousPage, "general_search")) {
                extraMap.put("commerce:enter_from", "search_user_profile_page");
                return;
            } else if (str2.length() > 0) {
                extraMap.put("commerce:enter_from", "aweme_user_profile_page");
                extraMap.put("commerce:aweme_id", str2);
                return;
            } else {
                extraMap.put("commerce:enter_from", "other_user_profile_page");
                return;
            }
        }
        extraMap.put("commerce:enter_from", "im_click_msg_push");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.Map r6, com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r7, com.ss.android.ugc.aweme.im.service.model.IMUser r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1724780usL.LIZIZ(java.util.Map, com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo, com.ss.android.ugc.aweme.im.service.model.IMUser, boolean, boolean):void");
    }
}
