package X;

import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLabelModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.19cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21621719cq {
    public static boolean LJIIL(int i) {
        return i == 21;
    }

    public static boolean LJIJJLI(int i) {
        return i == 9 || i == 44;
    }

    public static boolean LJIL(int i) {
        return i == 7 || i == 8 || i == 43;
    }

    public static boolean LJJII(int i) {
        return i == 1 || i == 3;
    }

    public static int LJJIIJ(int i, int i2) {
        if (i != 3) {
            if (i == 0) {
                if (i2 <= 0) {
                    return 0;
                }
            } else {
                if (i == 1) {
                    return 1;
                }
                if (i == 2) {
                    return 11;
                }
                if (i != 3 && i != 146) {
                    return 0;
                }
            }
        }
        return 14;
    }

    public static Aweme LIZJ(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder == null) {
            return null;
        }
        return iFeedViewHolder.getAweme();
    }

    public static boolean LJIIJ(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJJI(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 31) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        if (aweme.getAwemeType() == 101) {
            return true;
        }
        return false;
    }

    public static boolean LJIILL(Aweme aweme) {
        if (!(aweme instanceof LocalImagesMemoryAweme) && !(aweme instanceof LocalVideoMemoryAweme) && !(aweme instanceof LocalThemeVideoMemoryAweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILLIIL(Aweme aweme) {
        return FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIILIIL(aweme);
    }

    public static boolean LJIIZILJ(VideoItemParams videoItemParams) {
        if (videoItemParams == null) {
            return false;
        }
        return LJIILLIIL(videoItemParams.getAweme());
    }

    public static boolean LJIJ(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams)) {
            return false;
        }
        return LJIIZILJ((VideoItemParams) qModel);
    }

    public static boolean LJIJJ(boolean z) {
        if (PlayerSettingCenter.INSTANCE.getEnableSpecialSceneSkipSetSurface() && !z) {
            return false;
        }
        return true;
    }

    public static boolean LJJ(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder != null && LJIL(iFeedViewHolder.getViewHolderType())) {
            return true;
        }
        return false;
    }

    public static String LJIIIIZZ(VideoItemParams videoItemParams) {
        if (videoItemParams == null) {
            return null;
        }
        return LJII(videoItemParams.getAweme(), videoItemParams.LJJ());
    }

    public static boolean LJIILJJIL(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder != null && iFeedViewHolder.getFeedPlayerView() != null && iFeedViewHolder.getFeedPlayerView().getContentType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJJI(Aweme aweme) {
        if (aweme != null && aweme.getUploadMiscInfoStruct().vpaInfo != null && aweme.getUploadMiscInfoStruct().vpaInfo.getInfoBarType() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LJJIFFI(Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && aweme.getAid().length() > 4) {
            return true;
        }
        return false;
    }

    public static boolean LJJIII(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder != null && iFeedViewHolder.getFeedPlayerView() != null && LJJII(iFeedViewHolder.getFeedPlayerView().getContentType())) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            return "private";
        }
        if (iMContact instanceof IMConversation) {
            int conversationType = ((IMConversation) iMContact).getConversationType();
            if (conversationType == 1) {
                return "private";
            }
            if (conversationType != 2) {
                return "";
            }
            return "group";
        }
        if (iMContact.getUserSource() != IMContact.UserSource.Flow) {
            return "";
        }
        return "ai";
    }

    public static List<String> LJI(Aweme aweme) {
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        ArrayList arrayList = new ArrayList();
        if (C21629519e6.LJJLIIIJLJLI(aweme) && (storyGroup = aweme.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
            for (int i = 0; i < storyIdList.size(); i++) {
                StoryIdStruct storyIdStruct = storyIdList.get(i);
                if (storyIdStruct != null) {
                    String storyId = storyIdStruct.getStoryId();
                    if (!TextUtils.isEmpty(storyId)) {
                        arrayList.add(storyId);
                    }
                }
            }
        }
        return arrayList;
    }

    public static InterfaceC1067450dm8 LJIIIZ(VideoItemParams videoItemParams) {
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder viewHolderByAwemeId;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || TextUtils.isEmpty(aweme.getAid()) || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aweme.getAid())) == null) {
            return null;
        }
        return viewHolderByAwemeId.getTrackNode();
    }

    public static boolean LJIJI(Aweme aweme) {
        if (aweme != null) {
            if (((aweme.getStatus() == null || !aweme.getStatus().isDelete()) && !aweme.isDelete() && !(aweme instanceof PlaceholderAweme)) || LJIILL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJJIIJZLJL(Aweme aweme) {
        List<AwemeLabelModel> videoLabels = aweme.getVideoLabels();
        if (CollectionUtils.isEmpty(videoLabels)) {
            return;
        }
        for (int i = 0; i < videoLabels.size(); i++) {
            AwemeLabelModel awemeLabelModel = videoLabels.get(i);
            if (awemeLabelModel != null && awemeLabelModel.getLabelType() == 1 && !C21629519e6.LJJJJLL(aweme) && aweme.getStatus() != null && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                videoLabels.remove(awemeLabelModel);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, String> LIZIZ(C1082860eAz c1082860eAz) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        EventMapBuilder eventMapBuilder;
        String str6;
        int iIsIncentiveChat;
        long jLJFF;
        Aweme aweme = c1082860eAz.LIZ;
        IMContact iMContact = c1082860eAz.LIZIZ;
        String str7 = c1082860eAz.LIZJ;
        String str8 = c1082860eAz.LIZLLL;
        String str9 = c1082860eAz.LJFF;
        String str10 = c1082860eAz.LJI;
        Integer num = c1082860eAz.LJIIIIZZ;
        String str11 = c1082860eAz.LJIIIZ;
        if (aweme != null && iMContact != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (aweme.isLive()) {
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", CommonAdDataBaseUtils.LJJIII(aweme, str7));
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                eventMapBuilderNewBuilder.appendParam("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
                eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                long id = 0;
                if (aweme.getLiveRoom() == null) {
                    jLJFF = 0;
                } else {
                    jLJFF = C918490Zts.LJFF(aweme.getLiveRoom().getOwnerUserIdString());
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", jLJFF);
                if (aweme.getLiveRoom() != null) {
                    id = aweme.getLiveRoom().getId();
                }
                eventMapBuilderNewBuilder.appendParam("room_id", id);
                eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
                eventMapBuilderNewBuilder.appendParam("share_platform", str8);
                eventMapBuilderNewBuilder.appendParam("action_type", "click");
                eventMapBuilderNewBuilder.appendParam("log_pb", LJ(aweme.getAid(), str7, str8, c1082860eAz.LJII));
                eventMapBuilderNewBuilder.appendParam("to_user_id", IMProxy.get().getContactService().LJJIJIIJI(iMContact));
                eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilderNewBuilder.appendParam("event_page", "live");
                eventMapBuilder = eventMapBuilderNewBuilder;
            } else {
                INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
                eventMapBuilderNewBuilder.appendParam("enter_from", str7);
                if (TextUtils.isEmpty(c1082860eAz.LJ)) {
                    str = "chat_head";
                } else {
                    str = c1082860eAz.LJ;
                }
                eventMapBuilderNewBuilder.appendParam("platform", str);
                EventMapBuilder eventMapBuilder2 = eventMapBuilderNewBuilder;
                eventMapBuilder2.appendParam("group_id", aweme.getAid());
                eventMapBuilder2.appendParam("author_id", aweme.getAuthorUid());
                eventMapBuilder2.appendParam("conversation_id", IMProxy.get().getContactService().LJJJJLL(iMContact));
                eventMapBuilder2.appendParam("to_user_id", IMProxy.get().getContactService().LJJIJIIJI(iMContact));
                eventMapBuilder2.appendParam("chat_type", LIZLLL(iMContact));
                boolean zIsForwardAweme = aweme.isForwardAweme();
                String str12 = ProfileManager.VERSION;
                if (zIsForwardAweme) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = ProfileManager.VERSION;
                    str12 = "0";
                }
                eventMapBuilder2.appendParam("is_reposted", str12);
                eventMapBuilder2.appendParam("repost_from_group_id", aweme.getRepostFromGroupId());
                eventMapBuilder2.appendParam("repost_from_user_id", aweme.getRepostFromUserId());
                eventMapBuilder2.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilder2.appendParam("chat_cnt", 1);
                eventMapBuilder2.appendParam("is_with_text", 0);
                eventMapBuilder2.appendParam("is_from_ad", CommonAdDataBaseUtils.LJIIIZ(aweme));
                if (TextUtils.isEmpty(str8)) {
                    str3 = "long_press";
                } else {
                    str3 = str8;
                }
                eventMapBuilder2.appendParam("enter_method", str3);
                eventMapBuilder2.appendParam("folder_id", aweme.getFolderId());
                if (aweme.isStory()) {
                    if (aweme.getAwemeType() == 0) {
                        str4 = "fast_video";
                    } else {
                        str4 = "fast_photo";
                    }
                } else {
                    str4 = null;
                }
                eventMapBuilder2.appendParam("fast_type", str4);
                eventMapBuilder2.appendParam("log_pb", LJ(aweme.getAid(), str7, str8, c1082860eAz.LJII));
                eventMapBuilder2.appendParam(Scene.SCENE_SERVICE, str9);
                eventMapBuilder2.appendParam("action_page", str10);
                if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
                    str2 = "0";
                }
                eventMapBuilder2.appendParam("is_local", str2);
                eventMapBuilder2.appendParam("distance_km", iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.with("bpea-nearby_aweme_feed_utils_build_share_video_get_mob_distance_from_cache")));
                eventMapBuilder2.appendParam("city_code", iNearbyServiceLIZIZ.getCurrentCityCode());
                if (aweme.getEcomFriendBoughtLabel() != null) {
                    str5 = aweme.getEcomFriendBoughtLabel().labelText;
                } else {
                    str5 = "";
                }
                eventMapBuilder2.appendParam("friends_ecom_tag", str5);
                eventMapBuilder2.appendParam("tag_video_type", C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme));
                eventMapBuilder2.appendParam("shop_id", C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme));
                if (C2255181D8n.LIZIZ.LIZ()) {
                    eventMapBuilder2.appendParam("task", "coin_task");
                }
                IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
                if (aweme.isLifeItem && iPoiMobServiceLJJIJIL != null) {
                    eventMapBuilder2.appendParam("life_extra_info", iPoiMobServiceLJJIJIL.LJIIJJI(aweme));
                }
                eventMapBuilder2.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilder = eventMapBuilder2;
            }
            boolean z = iMContact instanceof IMUser;
            if (z) {
                eventMapBuilder.appendParam("relation_tag", ((IMUser) iMContact).getFollowStatus());
            } else if (TextUtils.equals("group", LIZLLL(iMContact))) {
                String strLJJJJLL = IMProxy.get().getContactService().LJJJJLL(iMContact);
                if (strLJJJJLL != null) {
                    IMProxy.get().getMobService().getClass();
                    HashMap map = new HashMap();
                    C1711950uXe.LIZ(strLJJJJLL, map);
                    for (Map.Entry entry : map.entrySet()) {
                        if (!eventMapBuilder.containsKey((String) entry.getKey())) {
                            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }
                eventMapBuilder.appendParam("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
            }
            if (C1855070yGU.LIZIZ.LIZJ().LJIIL(C1846190y2A.LIZ)) {
                if (z) {
                    iIsIncentiveChat = ((IMUser) iMContact).isIncentiveChat();
                } else if (iMContact instanceof IMConversation) {
                    iIsIncentiveChat = ((IMConversation) iMContact).isIncentiveChat();
                } else {
                    iIsIncentiveChat = 0;
                }
                eventMapBuilder.appendParam("is_red_packet_show", iIsIncentiveChat);
            }
            if (num != null) {
                eventMapBuilder.appendParam("pinch_zoom", num);
            }
            if (TextUtils.equals(str7, "chat")) {
                ((C20640315iw) IMProxy.get().getMobService()).LJIJI(eventMapBuilder, aweme);
            }
            Map mapLJIJJ = ILongVideoPlusService.CC.get().LJIJJ(null, aweme, str7);
            if (!mapLJIJJ.isEmpty()) {
                eventMapBuilder.appendParam((Map<? extends String, ? extends String>) mapLJIJJ);
            }
            User author = aweme.getAuthor();
            if (author != null && author.isSecret()) {
                str6 = "sercret";
            } else {
                str6 = LiveAudienceAvatarConfig.DEFAULT;
            }
            eventMapBuilder.appendParam("author_status", str6);
            eventMapBuilder.appendParam("item_status", C1390260mAn.LIZIZ(aweme));
            eventMapBuilder.appendParam("click_btn", str11);
            boolean zLJJJJJ = IMProxy.get().getContactService().LJJJJJ(iMContact);
            eventMapBuilder.appendParam("is_top_chat", zLJJJJJ ? 1 : 0);
            eventMapBuilder.appendParam("top_chat_cnt", zLJJJJJ ? 1 : 0);
            return eventMapBuilder.builder();
        }
        return null;
    }

    public static RelationDynamicLabel LJFF(int i, Aweme aweme) {
        if ((i == 1000 || i == 1 || i == 2000) && C018X.LIZ) {
            return AwemeRelationLabelCache.LIZLLL(i, aweme);
        }
        return aweme.getRelationLabel();
    }

    public static void LJJIIZ(int i, Aweme aweme) {
        if ((i == 1000 || i == 1 || i == 2000) && C018X.LIZ) {
            AwemeRelationLabelCache.LJ(i, aweme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJII(Aweme aweme, FeedParam feedParam) {
        String passThroughJson;
        if (aweme == null) {
            return null;
        }
        if (!(feedParam instanceof InterfaceC1335030kji) || (passThroughJson = ((InterfaceC1335030kji) feedParam).getPassThroughJson()) == null) {
            List<TrendsInfo> list = aweme.trendsInfos;
            if (list == null || list.isEmpty()) {
                return null;
            }
            passThroughJson = list.get(0).trackPassThrough;
        }
        if (CommonUtilsKt.LJIILIIL(passThroughJson)) {
            return null;
        }
        return passThroughJson;
    }

    public static void LIZ(Aweme aweme, UrlModel urlModel, int i) {
        AwemeLabelModel awemeLabelModel;
        int labelType;
        if (aweme == null) {
            return;
        }
        if (urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() > 0) {
            awemeLabelModel = new AwemeLabelModel();
            if (i == 14) {
                awemeLabelModel.setLabelType(14);
            } else if (i == 11) {
                awemeLabelModel.setLabelType(11);
            } else {
                awemeLabelModel.setLabelType(1);
            }
            awemeLabelModel.setUrlModels(urlModel);
        } else {
            awemeLabelModel = null;
        }
        if (aweme.videoLabels == null) {
            aweme.videoLabels = new ArrayList();
        }
        if (awemeLabelModel != null) {
            for (int i2 = 0; i2 < aweme.videoLabels.size(); i2++) {
                int labelType2 = aweme.videoLabels.get(i2).getLabelType();
                if (labelType2 == 1 || labelType2 == 11 || labelType2 == 14) {
                    if (i2 >= 0 && i2 < aweme.videoLabels.size()) {
                        int labelType3 = aweme.videoLabels.get(i2).getLabelType();
                        awemeLabelModel.getLabelType();
                        if (labelType3 == 1 || labelType3 == 11 || labelType3 == 14) {
                            aweme.videoLabels.set(i2, awemeLabelModel);
                            return;
                        }
                        return;
                    }
                    labelType = awemeLabelModel.getLabelType();
                    if (labelType == 1 && labelType != 11 && labelType != 14) {
                        aweme.videoLabels.add(awemeLabelModel);
                        return;
                    } else {
                        aweme.videoLabels.add(0, awemeLabelModel);
                        return;
                    }
                }
            }
            labelType = awemeLabelModel.getLabelType();
            if (labelType == 1) {
            }
            aweme.videoLabels.add(0, awemeLabelModel);
            return;
        }
        Iterator<AwemeLabelModel> it = aweme.videoLabels.iterator();
        while (it.hasNext()) {
            AwemeLabelModel next = it.next();
            if (i == 0 || i == 4) {
                if (next.getLabelType() == 1 || next.getLabelType() == 11 || next.getLabelType() == 14) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto L11
            if (r7 == 0) goto L11
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r0 = r0.LIZIZ(r7)
            return r0
        L11:
            r5.getClass()
            int r0 = r5.hashCode()
            r2 = 7
            r1 = 2
            switch(r0) {
                case -1842036323: goto L9f;
                case -1731750228: goto L95;
                case -1271119582: goto L8b;
                case -562830579: goto L81;
                case 625896011: goto L77;
                case 809483594: goto L6d;
                case 836621491: goto L63;
                case 1402633315: goto L59;
                default: goto L1d;
            }
        L1d:
            r3 = -1
        L1e:
            java.lang.String r0 = "like_list_long_press"
            switch(r3) {
                case 0: goto L24;
                case 1: goto L56;
                case 2: goto L54;
                case 3: goto L4a;
                case 4: goto L47;
                case 5: goto L3d;
                case 6: goto L3a;
                case 7: goto L37;
                default: goto L23;
            }
        L23:
            r2 = 0
        L24:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            X.0Ycn r1 = X.C1972707hK.LIZ
            int r0 = r0.intValue()
            java.lang.String r0 = X.C16EO.LJJIIZI(r0, r4)
            java.lang.String r0 = r1.LIZIZ(r0)
            return r0
        L37:
            r2 = 3002(0xbba, float:4.207E-42)
            goto L24
        L3a:
            r2 = 72
            goto L24
        L3d:
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L44
            r1 = 0
        L44:
            int r2 = r1 + 2000
            goto L24
        L47:
            r2 = 39
            goto L24
        L4a:
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L51
            r1 = 0
        L51:
            int r2 = r1 + 1000
            goto L24
        L54:
            r2 = 1
            goto L24
        L56:
            r2 = 4000(0xfa0, float:5.605E-42)
            goto L24
        L59:
            java.lang.String r0 = "challenge"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 7
            goto L1e
        L63:
            java.lang.String r0 = "homepage_video_hotsoon"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 6
            goto L1e
        L6d:
            java.lang.String r0 = "others_homepage"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 5
            goto L1e
        L77:
            java.lang.String r0 = "homepage_hangout"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 4
            goto L1e
        L81:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 3
            goto L1e
        L8b:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 2
            goto L1e
        L95:
            java.lang.String r0 = "single_song"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 1
            goto L1e
        L9f:
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L1d
            r3 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21621719cq.LJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
