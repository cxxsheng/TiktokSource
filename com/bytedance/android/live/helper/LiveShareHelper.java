package com.bytedance.android.live.helper;

import X.C0LDV;
import X.C1617670s5a;
import X.C1621630sBy;
import X.C1873907Fm;
import X.C20675715oe;
import X.InterfaceC1485280oe3;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IShareResource;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShareResource;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomImInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes27.dex */
public final class LiveShareHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[PHI: r1
      0x0051: PHI (r1v7 java.lang.String) = (r1v2 java.lang.String), (r1v8 java.lang.String) binds: [B:20:0x004f, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(androidx.fragment.app.FragmentActivity r7, com.bytedance.android.livesdk.vs.model.MatchShareParam r8, com.bytedance.android.livesdkapi.depend.model.match.CollectionItem r9, java.util.HashMap<java.lang.String, java.lang.String> r10) {
        /*
            java.lang.String r0 = "activity"
            r5 = r7
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "param"
            r6 = r8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "extraParams"
            r8 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r1 = 0
            r7 = r9
            if (r7 == 0) goto L88
            java.lang.String r0 = r7.getCollectionId()
        L1a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            if (r7 == 0) goto L86
            java.lang.String r0 = r7.getTemplateVid()
        L26:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L38
            if (r7 == 0) goto L32
            java.lang.String r1 = r7.getShareInfo()
        L32:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L8a
        L38:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.api.MatchShareApi> r0 = com.bytedance.android.live.api.MatchShareApi.class
            java.lang.Object r3 = r1.getService(r0)
            com.bytedance.android.live.api.MatchShareApi r3 = (com.bytedance.android.live.api.MatchShareApi) r3
            java.lang.String r2 = ""
            if (r7 == 0) goto L4e
            java.lang.String r1 = r7.getCollectionId()
            if (r1 != 0) goto L51
        L4e:
            r1 = r2
            if (r7 == 0) goto L58
        L51:
            java.lang.String r0 = r7.getEpisodeId()
            if (r0 == 0) goto L58
            r2 = r0
        L58:
            io.reactivex.Observable r1 = r3.getCollectionDataByCollectionId(r1, r2)
            if (r1 == 0) goto L85
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            if (r3 == 0) goto L85
            kotlin.jvm.internal.ALambdaS255S0300000_32 r1 = new kotlin.jvm.internal.ALambdaS255S0300000_32
            r0 = 0
            r1.<init>(r5, r6, r8, r0)
            Y.AConsumerS119S0100000_32 r2 = new Y.AConsumerS119S0100000_32
            r0 = 17
            r2.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS110S0400000_32 r4 = new kotlin.jvm.internal.ALambdaS110S0400000_32
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 17
            r1.<init>(r4, r0)
            r3.subscribe(r2, r1)
        L85:
            return
        L86:
            r0 = r1
            goto L26
        L88:
            r0 = r1
            goto L1a
        L8a:
            LIZ(r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.helper.LiveShareHelper.LIZIZ(androidx.fragment.app.FragmentActivity, com.bytedance.android.livesdk.vs.model.MatchShareParam, com.bytedance.android.livesdkapi.depend.model.match.CollectionItem, java.util.HashMap):void");
    }

    public static void LIZ(FragmentActivity activity, MatchShareParam param, CollectionItem collectionItem, HashMap extraParams) {
        String originalVidUrl;
        List<CollectionItem> list;
        CollectionItem collectionItem2;
        CollectionItem collectionItem3;
        String localImagePath;
        String localVideoPath;
        CollectionItem collectionItem4;
        CollectionItem collectionItem5;
        C0LDV c0ldv;
        Room room;
        ShareScene shareScene;
        Episode episode;
        IRoomAuthStatus roomAuthStatus;
        IRoom room2;
        IRoomAuthStatus roomAuthStatus2;
        String localImagePath2;
        String localVideoPath2;
        int i;
        int i2;
        String shareInfo;
        String string;
        String matchHashTag;
        ImageModel imageModel;
        String title;
        boolean z;
        String ugShareInfo;
        String localImagePath3;
        Room room3;
        EpisodeExtraInfo episodeExtraInfo;
        MatchRoomInfo matchRoomInfo;
        MatchRoomImInfo imInfo;
        Room room4;
        EpisodeExtraInfo episodeExtraInfo2;
        MatchRoomInfo matchRoomInfo2;
        MatchRoomImInfo imInfo2;
        IImageModel icon;
        Room room5;
        EpisodeExtraInfo episodeExtraInfo3;
        MatchRoomInfo matchRoomInfo3;
        String str;
        List<String> urls;
        IImageModel toastBackground;
        IShareResource shareResource;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        String currentUserIdStr2;
        ImageModel imageModel2;
        ImageModel toastBackground2;
        MatchRoomInfo matchRoomInfo4;
        List<IImageModel> backgroundImageUrlList;
        Object objFirstOrNull;
        MatchRoomInfo matchRoomInfo5;
        MatchRoomImInfo imInfo3;
        MatchRoomInfo matchRoomInfo6;
        MatchRoomImInfo imInfo4;
        IImageModel icon2;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        ShareSubScene shareSubScene = ShareSubScene.Unknown;
        if (!TextUtils.isEmpty(param.b)) {
            shareSubScene = ShareSubScene.LiveMatchMoment;
        } else if (!CollectionUtils.isEmpty(param.d)) {
            List<CollectionItem> list2 = param.d;
            if (list2 != null && (collectionItem5 = (CollectionItem) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                localImagePath = collectionItem5.getLocalImagePath();
            } else {
                localImagePath = null;
            }
            if (!TextUtils.isEmpty(localImagePath)) {
                shareSubScene = ShareSubScene.LiveQuickShot;
            } else {
                List<CollectionItem> list3 = param.d;
                if (list3 != null && (collectionItem4 = (CollectionItem) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                    localVideoPath = collectionItem4.getLocalVideoPath();
                } else {
                    localVideoPath = null;
                }
                if (!TextUtils.isEmpty(localVideoPath)) {
                    shareSubScene = ShareSubScene.LiveQuickRecord;
                }
            }
        } else if (!CollectionUtils.isEmpty(param.d)) {
            List<CollectionItem> list4 = param.d;
            if (list4 != null && (collectionItem3 = (CollectionItem) CollectionsKt___CollectionsKt.first((List) list4)) != null) {
                originalVidUrl = collectionItem3.getOriginalVidUrl();
            } else {
                originalVidUrl = null;
            }
            if (!TextUtils.isEmpty(originalVidUrl) || ((list = param.d) != null && (collectionItem2 = (CollectionItem) CollectionsKt___CollectionsKt.first((List) list)) != null && collectionItem2.getCoverImage() != null)) {
                shareSubScene = ShareSubScene.LiveMatchMoment;
            }
        }
        if (c20675715oeBuilder != null) {
            if (c20675715oeBuilder.LJJJJJ == null) {
                c20675715oeBuilder.LJJJJJ = new C0LDV();
            }
            c0ldv = c20675715oeBuilder.LJJJJJ;
        } else {
            c0ldv = null;
        }
        if (c0ldv != null) {
            String str3 = param.l.a;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c0ldv.LJI = str3;
            String str4 = param.l.b;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c0ldv.LJII = str4;
            c0ldv.LJIIIIZZ = new ALambdaS863S0100000_32(param, 11);
        }
        HashMap<String, String> map = param.n;
        if (!TextUtils.isEmpty(param.f6917m)) {
            map.put("content_type", param.f6917m);
            extraParams.put("content_type", param.f6917m);
            map.put("sjb_content_type", param.f6917m);
            extraParams.put("sjb_content_type", param.f6917m);
        }
        IRoom room6 = param.getRoom();
        if (room6 instanceof Room) {
            room = (Room) room6;
        } else {
            room = null;
        }
        String str5 = "0";
        boolean z2 = true;
        String str6 = "";
        if (room != null) {
            map.put("room_type", "live");
            if (c0ldv != null) {
                List<String> list5 = room.publishMusicIds;
                if (list5 == null || !(!list5.isEmpty()) || (str2 = (String) CollectionsKt___CollectionsKt.random(list5, Random.Default)) == null) {
                    str2 = "";
                }
                c0ldv.LJFF = str2;
            }
            c20675715oeBuilder = ShareParams.buildUponRoom(room);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User2 = iUserService.user()) == null || (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) == null) {
                currentUserIdStr2 = "0";
            }
            c20675715oeBuilder.LIZJ(currentUserIdStr2);
            c20675715oeBuilder.LJIIZILJ = room.getUserShareText();
            c20675715oeBuilder.LJIJJ = true;
            c20675715oeBuilder.LJJJJJ = c0ldv;
            C1617670s5a c1617670s5a = new C1617670s5a();
            EpisodeExtraInfo episodeExtraInfo4 = room.episodeExtra;
            if (episodeExtraInfo4 != null && (matchRoomInfo6 = episodeExtraInfo4.matchRoomInfo) != null && (imInfo4 = matchRoomInfo6.getImInfo()) != null && (icon2 = imInfo4.getIcon()) != null) {
                ModelUtilsKt.LIZ(ImageModel.class, icon2);
            }
            EpisodeExtraInfo episodeExtraInfo5 = room.episodeExtra;
            if (episodeExtraInfo5 != null && (matchRoomInfo5 = episodeExtraInfo5.matchRoomInfo) != null && (imInfo3 = matchRoomInfo5.getImInfo()) != null) {
                imInfo3.getTitle();
            }
            EpisodeExtraInfo episodeExtraInfo6 = room.episodeExtra;
            if (episodeExtraInfo6 != null && (matchRoomInfo4 = episodeExtraInfo6.matchRoomInfo) != null && (backgroundImageUrlList = matchRoomInfo4.getBackgroundImageUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) backgroundImageUrlList)) != null) {
                imageModel2 = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, objFirstOrNull);
            } else {
                imageModel2 = null;
            }
            c1617670s5a.LIZIZ = imageModel2;
            ShareResource shareResource2 = room.getShareResource();
            if (shareResource2 != null) {
                toastBackground2 = shareResource2.getToastBackground();
            } else {
                toastBackground2 = null;
            }
            c1617670s5a.LIZJ = toastBackground2;
            c20675715oeBuilder.LJJJJIZL = c1617670s5a;
            String str7 = param.a;
            if (str7 == null) {
                str7 = "";
            }
            c20675715oeBuilder.LJLJJI = str7;
        }
        Episode episode2 = param.g;
        if (episode2 != null) {
            map.put("room_type", "replay");
            c20675715oeBuilder = ShareParams.buildUponReplay(episode2);
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                str5 = currentUserIdStr;
            }
            c20675715oeBuilder.LIZJ(str5);
            c20675715oeBuilder.LJIJJ = true;
            c20675715oeBuilder.LJIIZILJ = episode2.share.userShareText;
            c20675715oeBuilder.LJJJJJ = c0ldv;
            if (TextUtils.isEmpty(param.a)) {
                c20675715oeBuilder.LJLJJI = "match_episode_room";
            }
            C1617670s5a c1617670s5a2 = new C1617670s5a();
            EpisodeBasicInfo episodeBasicInfo = episode2.episodeBasicInfo;
            if (episodeBasicInfo != null && (shareResource = episodeBasicInfo.getShareResource()) != null) {
                toastBackground = shareResource.getToastBackground();
            } else {
                toastBackground = null;
            }
            c1617670s5a2.LIZJ = toastBackground;
            c20675715oeBuilder.LJJJJIZL = c1617670s5a2;
            extraParams.put("replay_id", String.valueOf(episode2.getIdExt()));
            String str8 = param.a;
            if (str8 == null) {
                str8 = "";
            }
            c20675715oeBuilder.LJLJJI = str8;
        } else if (c20675715oeBuilder == null) {
            return;
        }
        Bundle bundleLIZIZ = c20675715oeBuilder.LIZIZ();
        if (bundleLIZIZ != null) {
            if (collectionItem != null) {
                localImagePath2 = collectionItem.getLocalImagePath();
            } else {
                localImagePath2 = null;
            }
            bundleLIZIZ.putString("quickShotPath", localImagePath2);
            if (collectionItem != null) {
                localVideoPath2 = collectionItem.getLocalVideoPath();
            } else {
                localVideoPath2 = null;
            }
            bundleLIZIZ.putString("quickRecordPath", localVideoPath2);
            VideoViewParams videoViewParams = param.e;
            if (videoViewParams != null) {
                i = videoViewParams.b;
            } else {
                i = 0;
            }
            bundleLIZIZ.putInt("key_share_live_video_height", i);
            VideoViewParams videoViewParams2 = param.e;
            if (videoViewParams2 != null) {
                i2 = videoViewParams2.a;
            } else {
                i2 = 0;
            }
            bundleLIZIZ.putInt("key_share_live_video_width", i2);
            bundleLIZIZ.putInt("key_share_live_screen_height", C1621630sBy.LJIILLIIL());
            bundleLIZIZ.putInt("key_share_live_screen_width", C1621630sBy.LJIJ());
            if (collectionItem != null) {
                shareInfo = collectionItem.getShareInfo();
            } else {
                shareInfo = null;
            }
            bundleLIZIZ.putString("MatchPublishData", shareInfo);
            if (collectionItem != null) {
                string = Integer.valueOf(collectionItem.getCollectionType()).toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                IImageModel coverImage = collectionItem.getCoverImage();
                if (coverImage == null || (urls = coverImage.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
                    str = "";
                }
                bundleLIZIZ.putString("MatchMomentPublishDataUrl", str);
            } else if (Intrinsics.areEqual(string, "2")) {
                String originalVidUrl2 = collectionItem.getOriginalVidUrl();
                if (originalVidUrl2 == null) {
                    originalVidUrl2 = "";
                }
                bundleLIZIZ.putString("MatchMomentPublishDataUrl", originalVidUrl2);
            }
            bundleLIZIZ.putString("MatchMomentPublishDataType", string);
            IRoom room7 = param.getRoom();
            if (!(room7 instanceof Room) || (room5 = (Room) room7) == null || (episodeExtraInfo3 = room5.episodeExtra) == null || (matchRoomInfo3 = episodeExtraInfo3.matchRoomInfo) == null || (matchHashTag = matchRoomInfo3.getMatchHashTag()) == null) {
                matchHashTag = "";
            }
            bundleLIZIZ.putString("MatchPublishHashTag", matchHashTag);
            IRoom room8 = param.getRoom();
            if ((room8 instanceof Room) && (room4 = (Room) room8) != null && (episodeExtraInfo2 = room4.episodeExtra) != null && (matchRoomInfo2 = episodeExtraInfo2.matchRoomInfo) != null && (imInfo2 = matchRoomInfo2.getImInfo()) != null && (icon = imInfo2.getIcon()) != null) {
                imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, icon);
            } else {
                imageModel = null;
            }
            bundleLIZIZ.putParcelable("key_share_live_bottom_card_icon", imageModel);
            IRoom room9 = param.getRoom();
            if (!(room9 instanceof Room) || (room3 = (Room) room9) == null || (episodeExtraInfo = room3.episodeExtra) == null || (matchRoomInfo = episodeExtraInfo.matchRoomInfo) == null || (imInfo = matchRoomInfo.getImInfo()) == null || (title = imInfo.getTitle()) == null) {
                title = "";
            }
            bundleLIZIZ.putString("key_share_live_bottom_card_title", title);
            bundleLIZIZ.putLong("key_share_live_video_width", param.h);
            if (C1621630sBy.LJJIIZI() && shareSubScene == ShareSubScene.LiveMatchMoment) {
                z = true;
            } else {
                z = false;
            }
            bundleLIZIZ.putBoolean("is_use_dark_mode_force", z);
            if (collectionItem != null) {
                ugShareInfo = collectionItem.getUgShareInfo();
            } else {
                ugShareInfo = null;
            }
            bundleLIZIZ.putString("downgrade_share_info", ugShareInfo);
            if (shareSubScene == ShareSubScene.LiveQuickShot) {
                bundleLIZIZ.putBoolean("key_no_read_external_storage", true);
                if (collectionItem != null && (localImagePath3 = collectionItem.getLocalImagePath()) != null) {
                    str6 = localImagePath3;
                }
                bundleLIZIZ.putParcelable("quickShotUri", Uri.fromFile(new File(str6)));
            }
        }
        if (collectionItem != null && collectionItem.getCoverImage() != null) {
            c20675715oeBuilder.LJIIL = collectionItem.getCoverImage();
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.putAll(extraParams);
        map2.putAll(map);
        c20675715oeBuilder.LJJJJI = map2;
        c20675715oeBuilder.LJJIJLIJ = shareSubScene;
        c20675715oeBuilder.LJJJ = extraParams;
        c20675715oeBuilder.LJJJI = map;
        if (param.getRoom() != null) {
            shareScene = ShareScene.LIVE;
        } else {
            shareScene = ShareScene.REPLAY;
        }
        c20675715oeBuilder.LJJIJL = shareScene;
        if (param.getRoom() == null ? (episode = param.g) == null || (roomAuthStatus = episode.getRoomAuthStatus()) == null || roomAuthStatus.getPoster() != 1 : (room2 = param.getRoom()) == null || (roomAuthStatus2 = room2.getRoomAuthStatus()) == null || roomAuthStatus2.getPoster() != 1) {
            z2 = false;
        }
        c20675715oeBuilder.LJJJLL = z2;
        ShareParams shareParamsLIZ = c20675715oeBuilder.LIZ();
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        if (iLiveShareService != null) {
            c1873907Fm.LIZLLL = shareParamsLIZ;
            c1873907Fm.LIZIZ = activity;
            iLiveShareService.share(c1873907Fm.LIZ(), "LandscapeShareFragment", LiveShareType.SHARE_DIALOG, null);
        }
    }
}
