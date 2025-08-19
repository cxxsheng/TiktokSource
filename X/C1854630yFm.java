package X;

import Y.ACallableS30S1200000_34;
import android.text.TextUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854630yFm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("total_duration", str);
        C1866710yZG.LJFF("ai_chat_consumption_time", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LJFF(String str) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str != null && str.length() != 0) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("xmoji_id", str);
        }
        C1866710yZG.LJFF("xmoji_anchor_click", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
    }

    @JvmStatic
    public static final void LJI(String str) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str != null && str.length() != 0) {
            ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("xmoji_id", str);
        }
        C1866710yZG.LJFF("xmoji_anchor_show", ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
    }

    @JvmStatic
    public static final void LIZJ(ShareVsLiveContent shareVsLiveContent) {
        Long episodeGroupId;
        String roomId;
        Long roomEpisodeId;
        String roomOwnerId;
        Long episodeSeasonId;
        Integer roomStageType;
        Integer roomRecordType;
        Integer roomRecordSubtype;
        Integer roomStageType2;
        Integer roomVideoType;
        String str;
        Integer roomStageType3;
        String str2;
        String shopGuideId;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "live_cover");
        String shopGuideId2 = null;
        if (shareVsLiveContent != null) {
            episodeGroupId = shareVsLiveContent.getEpisodeGroupId();
        } else {
            episodeGroupId = null;
        }
        c1849320y7D.LJJIFFI("vs_ep_group_id", String.valueOf(episodeGroupId));
        if (shareVsLiveContent != null) {
            roomId = shareVsLiveContent.getRoomId();
        } else {
            roomId = null;
        }
        c1849320y7D.LJJIFFI("room_id", roomId);
        if (shareVsLiveContent != null) {
            roomEpisodeId = shareVsLiveContent.getRoomEpisodeId();
        } else {
            roomEpisodeId = null;
        }
        c1849320y7D.LJI(roomEpisodeId, "vs_episode_id");
        if (shareVsLiveContent != null) {
            roomOwnerId = shareVsLiveContent.getRoomOwnerId();
        } else {
            roomOwnerId = null;
        }
        c1849320y7D.LJJIFFI("author_id", roomOwnerId);
        c1849320y7D.LJIL(1, "is_vs");
        if (shareVsLiveContent != null) {
            episodeSeasonId = shareVsLiveContent.getEpisodeSeasonId();
        } else {
            episodeSeasonId = null;
        }
        c1849320y7D.LJJIFFI("vs_season_id", String.valueOf(episodeSeasonId));
        c1849320y7D.LJJIFFI("action_type", "click");
        Map<Integer, String> map = ShareVsLiveContent.Companion.episodeStageTypeMap;
        if (shareVsLiveContent != null) {
            roomStageType = shareVsLiveContent.getRoomStageType();
        } else {
            roomStageType = null;
        }
        c1849320y7D.LJJIFFI("vs_episode_stage", map.get(roomStageType));
        Map<Integer, String> map2 = ShareVsLiveContent.Companion.episodeRecordTypeMap;
        if (shareVsLiveContent != null) {
            roomRecordType = shareVsLiveContent.getRoomRecordType();
        } else {
            roomRecordType = null;
        }
        c1849320y7D.LJJIFFI("vs_episode_type", map2.get(roomRecordType));
        Map<Integer, String> map3 = ShareVsLiveContent.Companion.episodeRecordSubtypeMap;
        if (shareVsLiveContent != null) {
            roomRecordSubtype = shareVsLiveContent.getRoomRecordSubtype();
        } else {
            roomRecordSubtype = null;
        }
        c1849320y7D.LJJIFFI("vs_episode_sub_type", map3.get(roomRecordSubtype));
        if (shareVsLiveContent != null) {
            roomStageType2 = shareVsLiveContent.getRoomStageType();
            roomVideoType = shareVsLiveContent.getRoomVideoType();
        } else {
            roomStageType2 = null;
            roomVideoType = null;
        }
        c1849320y7D.LJJIFFI("vs_play_status", ShareVsLiveContent.Companion.getPlayStatus(roomStageType2, roomVideoType));
        if (!PlatformAbility.LIZIZ.getPad().isPad()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1849320y7D.LJJIFFI("is_from_pad", str);
        if (shareVsLiveContent != null) {
            shopGuideId2 = shareVsLiveContent.getShopGuideId();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(shopGuideId2)) {
            c1849320y7D.LJJIFFI("is_from_shopping_guide", ProfileManager.VERSION);
            if (shareVsLiveContent == null || (shopGuideId = shareVsLiveContent.getShopGuideId()) == null) {
                shopGuideId = "";
            }
            c1849320y7D.LJJIFFI("shopping_guide_id", shopGuideId);
        } else {
            c1849320y7D.LJJIFFI("is_from_shopping_guide", "0");
        }
        if (shareVsLiveContent != null && (roomStageType3 = shareVsLiveContent.getRoomStageType()) != null && roomStageType3.intValue() == 1) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
            if (!(true ^ mapCreateReportParams.isEmpty())) {
                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                if (entry.getValue() != null) {
                    c1849320y7D.LJJIFFI(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (shareVsLiveContent.isMergeVS()) {
                str2 = "livesdk_live_show";
            } else {
                str2 = "vs_livesdk_live_show";
            }
            C1866710yZG.LJFF(str2, c1849320y7D.builder());
            return;
        }
        C1866710yZG.LJFF("vs_video_show", c1849320y7D.builder());
    }

    public static void LIZ(Conversation conversation, boolean z) {
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        boolean zLIZLLL = C1719990ukc.LIZIZ.LIZIZ().LIZLLL(conversation);
        String str2 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("has_pet_ai", str);
        c1849320y7D.LJJIFFI("conversation_id", conversation.getConversationId());
        if (!z) {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_invite", str2);
        C1866710yZG.LJFF("im_accept_invite_bot_pull", c1849320y7D.builder());
    }

    public static void LJ(Boolean bool, String str, Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ImTask.callInBackground("ChatRoomLoggerKt_mobDynamicMessageEvent", new ACallableS30S1200000_34(message, bool, str, 5));
    }

    @JvmStatic
    public static final void LIZIZ(String str, ShareWebContent shareWebContent, Message currentMessage, SessionInfo sessionInfo) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams2;
        String str13;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams3;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams4;
        String str14;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams5;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams6;
        String str15;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams7;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams8;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams9;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams10;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams11;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams12;
        ShareWebContent.GroupBuyTrackParams groupBuyTrackParams13;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        if (shareWebContent != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "chat");
            ShareWebContent.ImExtra imExtra = shareWebContent.getImExtra();
            String str16 = null;
            if (imExtra != null && (groupBuyTrackParams13 = imExtra.groupBuyTrackParams) != null) {
                str2 = groupBuyTrackParams13.poiId;
            } else {
                str2 = null;
            }
            c1849320y7D.LJJIFFI("poi_id", str2);
            ShareWebContent.ImExtra imExtra2 = shareWebContent.getImExtra();
            if (imExtra2 != null && (groupBuyTrackParams12 = imExtra2.groupBuyTrackParams) != null) {
                str3 = groupBuyTrackParams12.poiBackendType;
            } else {
                str3 = null;
            }
            c1849320y7D.LJJIFFI("poi_backend_type", str3);
            ShareWebContent.ImExtra imExtra3 = shareWebContent.getImExtra();
            if (imExtra3 != null && (groupBuyTrackParams11 = imExtra3.groupBuyTrackParams) != null) {
                str4 = groupBuyTrackParams11.productId;
            } else {
                str4 = null;
            }
            c1849320y7D.LJJIFFI("product_id", str4);
            ShareWebContent.ImExtra imExtra4 = shareWebContent.getImExtra();
            if (imExtra4 != null && (groupBuyTrackParams10 = imExtra4.groupBuyTrackParams) != null) {
                str5 = groupBuyTrackParams10.supplierId;
            } else {
                str5 = null;
            }
            c1849320y7D.LJJIFFI("supplier_id", str5);
            ShareWebContent.ImExtra imExtra5 = shareWebContent.getImExtra();
            if (imExtra5 != null && (groupBuyTrackParams9 = imExtra5.groupBuyTrackParams) != null) {
                str6 = groupBuyTrackParams9.serviceType;
            } else {
                str6 = null;
            }
            c1849320y7D.LJJIFFI("service_type", str6);
            c1849320y7D.LJJIFFI("conversation_id", currentMessage.getConversationId());
            if (currentMessage.isSelf()) {
                str7 = "sender";
            } else {
                str7 = "receiver";
            }
            c1849320y7D.LJJIFFI("user_role", str7);
            c1849320y7D.LJJIFFI("from_user_id", String.valueOf(currentMessage.getSender()));
            c1849320y7D.LJJIFFI("chat_type", C1854550yFe.LJJ(sessionInfo));
            c1849320y7D.LJJIFFI("group_type", C1854550yFe.LJJIII(sessionInfo));
            c1849320y7D.LJJIFFI("private_type", C1854550yFe.LJJIIJZLJL(sessionInfo));
            c1849320y7D.LJJIFFI("group_owner_type", C1854550yFe.LJJII(sessionInfo));
            ShareWebContent.ImExtra imExtra6 = shareWebContent.getImExtra();
            if (imExtra6 != null && (groupBuyTrackParams8 = imExtra6.groupBuyTrackParams) != null) {
                str8 = groupBuyTrackParams8.poiBackendType;
            } else {
                str8 = null;
            }
            if (!TextUtils.isEmpty(str8)) {
                ShareWebContent.ImExtra imExtra7 = shareWebContent.getImExtra();
                if (imExtra7 != null && (groupBuyTrackParams7 = imExtra7.groupBuyTrackParams) != null) {
                    str15 = groupBuyTrackParams7.productType;
                } else {
                    str15 = null;
                }
                c1849320y7D.LJJIFFI("product_type", str15);
            }
            ShareWebContent.ImExtra imExtra8 = shareWebContent.getImExtra();
            if (imExtra8 != null && (groupBuyTrackParams6 = imExtra8.groupBuyTrackParams) != null) {
                str9 = groupBuyTrackParams6.productBizLine;
            } else {
                str9 = null;
            }
            if (!TextUtils.isEmpty(str9)) {
                ShareWebContent.ImExtra imExtra9 = shareWebContent.getImExtra();
                if (imExtra9 != null && (groupBuyTrackParams5 = imExtra9.groupBuyTrackParams) != null) {
                    str14 = groupBuyTrackParams5.productBizLine;
                } else {
                    str14 = null;
                }
                c1849320y7D.LJJIFFI("product_bizline", str14);
            }
            ShareWebContent.ImExtra imExtra10 = shareWebContent.getImExtra();
            if (imExtra10 != null && (groupBuyTrackParams4 = imExtra10.groupBuyTrackParams) != null) {
                str10 = groupBuyTrackParams4.lifeShareExt;
            } else {
                str10 = null;
            }
            if (!TextUtils.isEmpty(str10)) {
                ShareWebContent.ImExtra imExtra11 = shareWebContent.getImExtra();
                if (imExtra11 != null && (groupBuyTrackParams3 = imExtra11.groupBuyTrackParams) != null) {
                    str13 = groupBuyTrackParams3.lifeShareExt;
                } else {
                    str13 = null;
                }
                c1849320y7D.LJJIFFI("life_share_ext", str13);
            }
            ShareWebContent.ImExtra imExtra12 = shareWebContent.getImExtra();
            if (imExtra12 != null && (groupBuyTrackParams2 = imExtra12.groupBuyTrackParams) != null) {
                str11 = groupBuyTrackParams2.cityCode;
            } else {
                str11 = null;
            }
            if (!TextUtils.isEmpty(str11)) {
                InterfaceC1854590yFi poi = PlatformAbility.LIZIZ.getPoi();
                ShareWebContent.ImExtra imExtra13 = shareWebContent.getImExtra();
                if (imExtra13 != null && (groupBuyTrackParams = imExtra13.groupBuyTrackParams) != null) {
                    str16 = groupBuyTrackParams.cityCode;
                }
                if (poi.LIZ(str16)) {
                    str12 = ProfileManager.VERSION;
                } else {
                    str12 = "0";
                }
                c1849320y7D.LJJIFFI("poi_device_samecity", str12);
            }
            C1866710yZG.LJFF(str, c1849320y7D.builder());
        }
    }
}
