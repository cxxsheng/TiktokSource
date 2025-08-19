package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.CoCreateAvatarExchangeSettings;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import com.ss.android.ugc.aweme.feed.cocreate.panel.InviteState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LiveRoomStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21618419cJ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJIIIIZZ(VideoItemParams videoItemParams) {
        Aweme aweme;
        User userLJ;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (userLJ = LJ(aweme, videoItemParams.LJJ())) == null) {
            return false;
        }
        String uid = userLJ.getUid();
        String authorUid = aweme.getAuthorUid();
        if (uid != null && authorUid != null) {
            return !Intrinsics.areEqual(uid, authorUid);
        }
        return false;
    }

    @JvmStatic
    public static final User LIZIZ(CoCreatorStruct coCreator) {
        long j;
        String str;
        Intrinsics.checkNotNullParameter(coCreator, "coCreator");
        User user = new User();
        user.setUid(coCreator.uid);
        user.setSecUid(coCreator.secUid);
        user.setNickname(coCreator.nickname);
        user.setAvatarThumb(coCreator.avatarThumb);
        user.setFollowStatus(coCreator.followStatus);
        user.setFollowerStatus(coCreator.followerStatus);
        user.setFollowerCount((int) coCreator.followerCount);
        LiveRoomStruct liveRoomStruct = coCreator.liveRoom;
        long j2 = 0;
        if (liveRoomStruct != null) {
            j = liveRoomStruct.roomId;
        } else {
            j = 0;
        }
        user.roomId = j;
        if (liveRoomStruct != null) {
            str = liveRoomStruct.roomData;
        } else {
            str = null;
        }
        user.roomData = str;
        if (liveRoomStruct != null) {
            j2 = liveRoomStruct.liveStatus;
        }
        user.liveStatus = j2;
        return user;
    }

    public static int LJI(Aweme aweme) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || XrtcProxyServiceImpl.LJJIJ().LJIIJJI() || XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            return 8;
        }
        if (C1695730u7U.LJJIIZ(aweme)) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJJII(aweme)) {
                return 8;
            }
        }
        if (!CoCreatorUtils.LJFF(aweme) || CoCreatorUtils.LIZJ(aweme).isEmpty()) {
            return 8;
        }
        return 0;
    }

    public static void LJIIL(Aweme aweme) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        Object next;
        if (aweme != null) {
            String profileUid = aweme.getProfileUid();
            if ((profileUid != null && profileUid.length() > 0) || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    CoCreatorStruct coCreatorStruct = (CoCreatorStruct) next;
                    Intrinsics.checkNotNull(coCreatorStruct);
                    int i = coCreatorStruct.followStatus;
                    if (i == 1 || i == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CoCreatorStruct coCreatorStruct2 = (CoCreatorStruct) next;
            if (coCreatorStruct2 == null) {
                return;
            }
            aweme.setProfileUid(coCreatorStruct2.uid);
            aweme.setProfileSecUid(coCreatorStruct2.secUid);
        }
    }

    @JvmStatic
    public static final String LJFF(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!LJIIIZ(aweme, param.getEventType())) {
            String eventType = param.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (!LJIIJJI(aweme, eventType)) {
                return param.getUid();
            }
        }
        return aweme.getProfileUid();
    }

    @JvmStatic
    public static final boolean LJIIIZ(Aweme aweme, String str) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        if ((!Intrinsics.areEqual("chat", str) && !Intrinsics.areEqual("others_homepage", str) && !Intrinsics.areEqual("homepage_follow", str)) || aweme == null || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null || true != (!list.isEmpty()) || TextUtils.isEmpty(aweme.getProfileUid()) || !CoCreateAvatarExchangeSettings.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, FeedParam param) {
        String uid;
        String authorUid;
        Intrinsics.checkNotNullParameter(param, "param");
        String str = "";
        if (!LJIIIZ(aweme, param.getEventType()) ? (uid = param.getUid()) == null : !(aweme != null && (uid = aweme.getProfileUid()) != null)) {
            uid = "";
        }
        String eventType = param.getEventType();
        if (eventType != null) {
            str = eventType;
        }
        if (LJIIJJI(aweme, str)) {
            LJIIL(aweme);
            return true;
        }
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (!Intrinsics.areEqual(authorUid, uid) && CoCreatorUtils.LJFF(aweme)) {
            if (param.isFromPostList() || LJIIIZ(aweme, param.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066 A[PHI: r3
      0x0066: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:36:0x0062, B:16:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.profile.model.User LJ(com.ss.android.ugc.aweme.feed.model.Aweme r5, com.ss.android.ugc.aweme.feed.param.FeedParam r6) {
        /*
            boolean r0 = LJIILJJIL(r5, r6)
            r4 = 0
            if (r0 == 0) goto L6f
            if (r6 == 0) goto L6d
            java.lang.String r0 = r6.getEventType()
        Ld:
            boolean r0 = LJIIIZ(r5, r0)
            if (r0 != 0) goto L60
            if (r6 == 0) goto L1b
            java.lang.String r0 = r6.getEventType()
            if (r0 != 0) goto L1d
        L1b:
            java.lang.String r0 = ""
        L1d:
            boolean r0 = LJIIJJI(r5, r0)
            if (r0 != 0) goto L60
            if (r6 == 0) goto L6b
            java.lang.String r3 = r6.getUid()
        L29:
            if (r5 != 0) goto L66
            r0 = r4
        L2c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L6f
            if (r5 == 0) goto L75
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r5.cooperationInfo
            if (r0 == 0) goto L71
            java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r0 = r0.coCreators
            if (r0 == 0) goto L71
            java.util.Iterator r2 = r0.iterator()
        L40:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.CoCreatorStruct r0 = (com.ss.ugc.aweme.CoCreatorStruct) r0
            java.lang.String r0 = r0.uid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L40
        L55:
            com.ss.ugc.aweme.CoCreatorStruct r1 = (com.ss.ugc.aweme.CoCreatorStruct) r1
            if (r1 == 0) goto L71
            com.ss.android.ugc.aweme.profile.model.User r0 = LIZIZ(r1)
            return r0
        L5e:
            r1 = r4
            goto L55
        L60:
            if (r5 == 0) goto L6b
            java.lang.String r3 = r5.getProfileUid()
        L66:
            java.lang.String r0 = r5.getAuthorUid()
            goto L2c
        L6b:
            r3 = r4
            goto L29
        L6d:
            r0 = r4
            goto Ld
        L6f:
            if (r5 == 0) goto L75
        L71:
            com.ss.android.ugc.aweme.profile.model.User r4 = r5.getAuthor()
        L75:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21618419cJ.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):com.ss.android.ugc.aweme.profile.model.User");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.profile.model.User LJII(com.ss.android.ugc.aweme.feed.model.Aweme r4, com.ss.android.ugc.aweme.feed.param.FeedParam r5) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = r5.getEventType()
            boolean r0 = LJIIIZ(r4, r0)
            if (r0 != 0) goto L36
            java.lang.String r1 = r5.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = LJIIJJI(r4, r1)
            if (r0 != 0) goto L36
            java.lang.String r3 = r5.getUid()
        L27:
            java.lang.String r0 = r4.getAuthorUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            return r0
        L36:
            java.lang.String r3 = r4.getProfileUid()
            goto L27
        L3b:
            com.ss.ugc.aweme.CooperationInfoStruct r0 = r4.cooperationInfo
            if (r0 == 0) goto L63
            java.util.List<com.ss.ugc.aweme.CoCreatorStruct> r0 = r0.coCreators
            if (r0 == 0) goto L63
            java.util.Iterator r2 = r0.iterator()
        L47:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            com.ss.ugc.aweme.CoCreatorStruct r1 = (com.ss.ugc.aweme.CoCreatorStruct) r1
            java.lang.String r0 = r1.uid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L47
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.profile.model.User r0 = LIZIZ(r1)
            return r0
        L63:
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21618419cJ.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):com.ss.android.ugc.aweme.profile.model.User");
    }

    @JvmStatic
    public static final boolean LJIIJJI(Aweme aweme, String eventType) {
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!Intrinsics.areEqual("homepage_follow", eventType)) {
            return false;
        }
        User author = null;
        if (aweme != null) {
            author = aweme.getAuthor();
        }
        if (C19315810an.LIZIZ(author) || aweme == null || (cooperationInfoStruct = aweme.cooperationInfo) == null || (list = cooperationInfoStruct.coCreators) == null) {
            return false;
        }
        for (Object obj : list) {
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
            Intrinsics.checkNotNull(coCreatorStruct);
            int i = coCreatorStruct.followStatus;
            if (i == 1 || i == 2) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static void LJIILIIL(Aweme aweme, String uid) {
        List<CoCreatorStruct> list;
        Object next;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (aweme == null) {
            return;
        }
        if (Intrinsics.areEqual(uid, aweme.getAuthorUid())) {
            User author = aweme.getAuthor();
            if (author != null) {
                author.roomId = 0L;
                author.liveStatus = 0L;
                author.roomData = "";
                return;
            }
            return;
        }
        CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
        if (cooperationInfoStruct == null || (list = cooperationInfoStruct.coCreators) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((CoCreatorStruct) next).uid, uid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) next;
        if (coCreatorStruct == null) {
            return;
        }
        LIZJ(coCreatorStruct, 0L, 0, "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r1 != null) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a A[PHI: r1
      0x001a: PHI (r1v4 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:21:0x0032, B:11:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r4, com.ss.android.ugc.aweme.feed.param.FeedParam r5) {
        /*
            r3 = 0
            if (r5 == 0) goto L35
            java.lang.String r0 = r5.getEventType()
        L7:
            boolean r0 = LJIIIZ(r4, r0)
            java.lang.String r2 = ""
            if (r0 == 0) goto L2c
            if (r4 == 0) goto L17
            java.lang.String r1 = r4.getProfileUid()
            if (r1 != 0) goto L18
        L17:
            r1 = r2
        L18:
            if (r5 == 0) goto L21
        L1a:
            java.lang.String r0 = r5.getEventType()
            if (r0 == 0) goto L21
            r2 = r0
        L21:
            boolean r0 = LJIIJJI(r4, r2)
            r2 = 1
            if (r0 == 0) goto L37
            LJIIL(r4)
            return r2
        L2c:
            if (r5 == 0) goto L17
            java.lang.String r1 = r5.getUid()
            if (r1 != 0) goto L1a
            goto L17
        L35:
            r0 = r3
            goto L7
        L37:
            if (r4 == 0) goto L45
            java.lang.String r0 = r4.getAuthorUid()
        L3d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 0
            if (r0 == 0) goto L47
            return r1
        L45:
            r0 = r3
            goto L3d
        L47:
            boolean r0 = com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils.LJFF(r4)
            if (r0 == 0) goto L60
            if (r5 == 0) goto L59
            boolean r0 = r5.isFromPostList()
            if (r2 == r0) goto L5f
            java.lang.String r3 = r5.getEventType()
        L59:
            boolean r0 = LJIIIZ(r4, r3)
            if (r0 == 0) goto L60
        L5f:
            return r2
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21618419cJ.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
    }

    @JvmStatic
    public static final void LJIILLIIL(VideoItemParams videoItemParams, String str) {
        boolean z;
        int iHashCode;
        if (videoItemParams != null && !TextUtils.isEmpty(str) && videoItemParams.LJJ() != null) {
            boolean z2 = false;
            if (!Intrinsics.areEqual(videoItemParams.LJJ().getFrom(), "from_profile_self") && !Intrinsics.areEqual(videoItemParams.LJJ().getFrom(), "from_profile_other")) {
                z = false;
            } else {
                z = true;
            }
            Activity activityP = videoItemParams.mFeedContext.getActivityP();
            int iLJI = videoItemParams.LJI();
            if (activityP != null) {
                iHashCode = activityP.hashCode();
            } else {
                iHashCode = 0;
            }
            C1672040tVH c1672040tVH = new C1672040tVH(iHashCode, 0);
            c1672040tVH.LIZLLL = z;
            if (!TextUtils.isEmpty("click_avatar")) {
                c1672040tVH.LIZJ = "click_avatar";
            }
            String eventType = videoItemParams.getEventType();
            if (iLJI == 1) {
                z2 = true;
            }
            C923530a20.LIZ(new C1404830mYI(eventType, z2), c1672040tVH);
        }
    }

    @JvmStatic
    public static final CoCreatorStruct LIZLLL(Aweme aweme, User author) {
        boolean z;
        LVideoBriefStruct lVideoBriefStruct;
        String str;
        Intrinsics.checkNotNullParameter(author, "author");
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (z && (lVideoBriefStruct = aweme.lvideoBrief) != null && (str = lVideoBriefStruct.authorRoleTitle) != null && str.length() > 0) {
            str2 = str;
        }
        String uid = author.getUid();
        String secUid = author.getSecUid();
        String nickname = author.getNickname();
        UrlModel avatarThumb = author.getAvatarThumb();
        if (str2 == null) {
            str2 = "作者";
        }
        Integer numValueOf = Integer.valueOf(InviteState.Accepted.getValue());
        Integer numValueOf2 = Integer.valueOf(author.getFollowStatus());
        Integer numValueOf3 = Integer.valueOf(author.getFollowerStatus());
        LiveRoomStruct liveRoomStruct = new LiveRoomStruct();
        liveRoomStruct.liveStatus = (int) author.liveStatus;
        liveRoomStruct.roomId = author.roomId;
        liveRoomStruct.roomData = author.roomData;
        return new CoCreatorStruct(uid, secUid, nickname, avatarThumb, 0, str2, numValueOf, -1, numValueOf2, numValueOf3, "", 0L, "", "", liveRoomStruct);
    }

    public static void LJIIJ(Aweme aweme, User user) {
        List<CoCreatorStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(user, "user");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!CoCreatorUtils.LJ(aweme)) {
            linkedHashMap.put("is_co_publish", "0");
        } else {
            linkedHashMap.put("is_co_publish", ProfileManager.VERSION);
            CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
            if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((CoCreatorStruct) obj).inviteStatus == 1) {
                        arrayList.add(obj);
                    }
                }
                linkedHashMap.put("co_publish_author_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(286), 30, null));
            }
        }
        linkedHashMap.put("enter_from_merge", "co_publish_panel");
        linkedHashMap.put("enter_method", "video_head");
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("author_id", aweme.getAuthorUid());
        linkedHashMap.put("room_id", String.valueOf(user.roomId));
        String uid = user.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        linkedHashMap.put("anchor_id", uid);
        String requestId = aweme.getRequestId();
        if (requestId != null) {
            str = requestId;
        }
        linkedHashMap.put("request_id", str);
        linkedHashMap.put("co_publish_enter_method", "co_publish_panel");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            linkedHashMap.put("visibility_range", String.valueOf(liveRoom.getRoomVisibilityRange()));
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", linkedHashMap, "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "mobLiveAvatarShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIILL(Aweme aweme, VideoItemParams videoItemParams, String methodName) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        CoCreatorPanel.Companion.LIZIZ(videoItemParams, null, null);
        if (aweme != null) {
            C1977407i5.LIZ(aweme, methodName, videoItemParams.getEventType(), null);
        }
    }

    public static void LIZJ(CoCreatorStruct coCreatorStruct, long j, Integer num, String str) {
        LiveRoomStruct liveRoomStruct = coCreatorStruct.liveRoom;
        if (liveRoomStruct == null) {
            liveRoomStruct = new LiveRoomStruct();
        }
        coCreatorStruct.liveRoom = liveRoomStruct;
        liveRoomStruct.roomId = j;
        if (num != null) {
            liveRoomStruct.liveStatus = num.intValue();
        }
        liveRoomStruct.roomData = str;
    }

    public static void LJIIZILJ(Aweme aweme, String uid, long j, Integer num, int i) {
        String str;
        List<CoCreatorStruct> list;
        Object obj = null;
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str = "";
        } else {
            str = null;
        }
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (aweme != null) {
            if (Intrinsics.areEqual(uid, aweme.getAuthorUid())) {
                User author = aweme.getAuthor();
                if (author != null) {
                    author.roomId = j;
                    if (num != null) {
                        author.liveStatus = num.intValue();
                    }
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        author.roomData = str;
                        return;
                    }
                    return;
                }
                return;
            }
            CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
            if (cooperationInfoStruct == null || (list = cooperationInfoStruct.coCreators) == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((CoCreatorStruct) next).uid, uid)) {
                    obj = next;
                    break;
                }
            }
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) obj;
            if (coCreatorStruct == null) {
                return;
            }
            LIZJ(coCreatorStruct, j, num, "");
        }
    }
}
