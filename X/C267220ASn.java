package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.IListUserLinkMicAudienceContent;
import com.bytedance.android.live.liveinteract.model.IListUserLinkMicAudienceContentKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfoKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.config.LIVE_CORE_SINGLE_VIEW_MODE_FOR_ANCHOR_STREAM_SWITCH_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_CORE_SINGLE_VIEW_MODE_SWITCH;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267220ASn {
    public static final int LIZ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static final boolean LIZLLL() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
    }

    public static final String LJ() {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public static final boolean LIZIZ() {
        if (!LIVE_CORE_SINGLE_VIEW_MODE_SWITCH.INSTANCE.getValue().booleanValue()) {
            return false;
        }
        if ((!LIVE_CORE_SINGLE_VIEW_MODE_FOR_ANCHOR_STREAM_SWITCH_ENABLE.INSTANCE.getValue().booleanValue() && C0C58.LJIIL().LJJII != null) || !C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32)) {
            return false;
        }
        return true;
    }

    public static final ArrayList<LinkPlayerInfo> LJI(List<WaitingListUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<LinkPlayerInfo> arrayList = new ArrayList<>();
        for (WaitingListUser waitingListUser : list) {
            Intrinsics.checkNotNullParameter(waitingListUser, "<this>");
            LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
            linkPlayerInfo.isHasApplied = waitingListUser.isHasApplied();
            linkPlayerInfo.mUser = waitingListUser.getUserFlex();
            linkPlayerInfo.setModifyTime(waitingListUser.getModifyTime());
            linkPlayerInfo.setLinkStatus(waitingListUser.getMLinkStatus());
            linkPlayerInfo.setLinkType(waitingListUser.getMLinkType());
            linkPlayerInfo.setRoleType(waitingListUser.getMRoleType());
            linkPlayerInfo.userPosition = waitingListUser.getUserPosition();
            linkPlayerInfo.silenceStatus = waitingListUser.getSilenceStatus();
            linkPlayerInfo.mInteractIdStr = waitingListUser.getLinkmicIdStr();
            linkPlayerInfo.songList = waitingListUser.getSongList();
            linkPlayerInfo.orderedSongCount = waitingListUser.getOrderedSongCount();
            linkPlayerInfo.clientVersion = waitingListUser.getClientVersion();
            linkPlayerInfo.appId = waitingListUser.getAppId();
            linkPlayerInfo.applyTypeNew = waitingListUser.getApplyType();
            linkPlayerInfo.devicePlatform = waitingListUser.getDevicePlatform();
            linkPlayerInfo.listUserType = waitingListUser.getListUserType();
            linkPlayerInfo.listUserFromType = waitingListUser.getListUserFromType();
            WaitingListUserInfo waitingListUserInfo = new WaitingListUserInfo();
            linkPlayerInfo.waitingListUserInfo = waitingListUserInfo;
            waitingListUserInfo.hasExpired = waitingListUser.getHasExpired();
            linkPlayerInfo.waitingListUserInfo.isMutualFollow = waitingListUser.isMutualFollow();
            linkPlayerInfo.waitingListUserInfo.applyReason = waitingListUser.getApplyReason();
            linkPlayerInfo.waitingListUserInfo.last7DaysGiftCountTxt = waitingListUser.getLast7DaysGiftCountTxt();
            linkPlayerInfo.fuzzyFanTicket = waitingListUser.getFanTicket();
            linkPlayerInfo.rank = waitingListUser.getRank();
            linkPlayerInfo.isAddPrice = waitingListUser.isAddPrice();
            linkPlayerInfo.addPriceTime = waitingListUser.getAddPriceTime();
            linkPlayerInfo.isAnonymous = waitingListUser.isAnonymous();
            linkPlayerInfo.micPosTagInfo = waitingListUser.getMicPosTag();
            arrayList.add(linkPlayerInfo);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0012, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long LIZJ(java.util.Map<java.lang.Long, ? extends com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r6, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "linkUser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L12:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent r0 = (com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent) r0
            java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r0 = r0.linkedUsers
            if (r0 == 0) goto L12
            java.util.Iterator r3 = r0.iterator()
        L36:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L12
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            java.lang.String r1 = r0.getInteractId()
            java.lang.String r0 = r7.getInteractId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            if (r2 == 0) goto L12
            return r4
        L54:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C267220ASn.LIZJ(java.util.Map, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge):long");
    }

    public static final LinkPlayerInfo LJFF(IAnchorLinkUserBridge iAnchorLinkUserBridge, long j) {
        boolean z;
        IMicDress micDress;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent;
        IListUserLinkMicAudienceContent iListUserLinkMicAudienceContent;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent2;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent3;
        Intrinsics.checkNotNullParameter(iAnchorLinkUserBridge, "<this>");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
        iLinkPlayerInfoBridge.setUser(iAnchorLinkUserBridge.getUser());
        iLinkPlayerInfoBridge.setInteractId(iAnchorLinkUserBridge.getLinkMicIdStr());
        iLinkPlayerInfoBridge.setLinkStatus(iAnchorLinkUserBridge.getStatus());
        iLinkPlayerInfoBridge.setLinkType(iAnchorLinkUserBridge.getLinkType());
        iLinkPlayerInfoBridge.setUserPositionFlex(iAnchorLinkUserBridge.getUserPosition());
        iLinkPlayerInfoBridge.setSilenceStatus(iAnchorLinkUserBridge.getSilenceStatus());
        iLinkPlayerInfoBridge.setMediaType(iAnchorLinkUserBridge.getLinkType());
        iLinkPlayerInfoBridge.setModifyTime(iAnchorLinkUserBridge.getModifyTime());
        iLinkPlayerInfoBridge.setRoleType(iAnchorLinkUserBridge.getRoleType());
        iLinkPlayerInfoBridge.setApplyType(iAnchorLinkUserBridge.getApplyType());
        iLinkPlayerInfoBridge.setMatchEffect(iAnchorLinkUserBridge.getMatchEffect());
        iLinkPlayerInfoBridge.setCityEffect(iAnchorLinkUserBridge.getCityEffect());
        iLinkPlayerInfoBridge.setShowCityEffect(iAnchorLinkUserBridge.getShowCityEffect());
        iLinkPlayerInfoBridge.setMIsJoinUser(iAnchorLinkUserBridge.isJoinUser());
        iLinkPlayerInfoBridge.setMcStatus(iAnchorLinkUserBridge.getMcStatus());
        boolean z2 = false;
        if (((int) iAnchorLinkUserBridge.isBackground()) == 1) {
            z = true;
        } else {
            z = false;
        }
        iLinkPlayerInfoBridge.setBackground(z);
        IListUserContentBridge content = iAnchorLinkUserBridge.getContent();
        String idString = null;
        if (content != null && (linkMicAudienceContent3 = content.getLinkMicAudienceContent()) != null) {
            micDress = linkMicAudienceContent3.getMicDress();
        } else {
            micDress = null;
        }
        iLinkPlayerInfoBridge.setMicDress(micDress);
        IListUserContentBridge content2 = iAnchorLinkUserBridge.getContent();
        if (content2 != null && (linkMicAudienceContent2 = content2.getLinkMicAudienceContent()) != null && linkMicAudienceContent2.isEnlarged()) {
            z2 = true;
        }
        iLinkPlayerInfoBridge.setEnlarged(z2);
        iLinkPlayerInfoBridge.setMicPosTagInfo(iAnchorLinkUserBridge.getMicPosTagInfo());
        iLinkPlayerInfoBridge.setLinkRoomId(j);
        IListUserContentBridge content3 = iAnchorLinkUserBridge.getContent();
        if (content3 != null && (linkMicAudienceContent = content3.getLinkMicAudienceContent()) != null && (iListUserLinkMicAudienceContent = (IListUserLinkMicAudienceContent) linkMicAudienceContent.castTo(IListUserLinkMicAudienceContent.class)) != null) {
            iLinkPlayerInfoBridge.setFanTicket(iListUserLinkMicAudienceContent.getFanTicket());
            IBaseUser user = iAnchorLinkUserBridge.getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            iLinkPlayerInfoBridge.setFanTicketDisplayStr(C303090Bnc.LIZ(idString, iListUserLinkMicAudienceContent.getFanTicketRealStr(), iListUserLinkMicAudienceContent.getFanTicketFuzzyStr(), IListUserLinkMicAudienceContentKt.getRankUidList(iListUserLinkMicAudienceContent)));
            iLinkPlayerInfoBridge.setHost(iListUserLinkMicAudienceContent.isHost());
            iLinkPlayerInfoBridge.setAppId(iListUserLinkMicAudienceContent.getAppId());
            iLinkPlayerInfoBridge.setClientVersion(iListUserLinkMicAudienceContent.getClientVersion());
            iLinkPlayerInfoBridge.setDevicePlatform(iListUserLinkMicAudienceContent.getDevicePlatform());
            iLinkPlayerInfoBridge.setLinkedListUserInfo(ILinkedListUserInfoKt.copyLinkedListUserInfo(iListUserLinkMicAudienceContent.getJoinChannelTime(), iListUserLinkMicAudienceContent.getExpectLeaveTime(), iListUserLinkMicAudienceContent.getCurrentTime()));
            iLinkPlayerInfoBridge.setListUserRole(iListUserLinkMicAudienceContent.getListUserRole());
            iLinkPlayerInfoBridge.setPaidCount(iListUserLinkMicAudienceContent.getPaidCount());
            iLinkPlayerInfoBridge.setAnonymous(iListUserLinkMicAudienceContent.isAnonymous());
            iLinkPlayerInfoBridge.setSelfDisciplineDuration(iListUserLinkMicAudienceContent.getSelfDisciplineDurationTime());
            iLinkPlayerInfoBridge.setSelfDisciplineTargetDuration(iListUserLinkMicAudienceContent.getSelfDisciplineTargetDuration());
            iLinkPlayerInfoBridge.setThemedCompetitionRole(iListUserLinkMicAudienceContent.getThemedCompetitionRole());
        }
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iLinkPlayerInfoBridge);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo");
        return (LinkPlayerInfo) flexOriginInstance;
    }

    public static final ArrayList LJII(List list, Long l, Map map) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) it.next();
            if (l == null && map != null) {
                LIZJ(map, iAnchorLinkUserBridge);
            }
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iAnchorLinkUserBridge);
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge");
            IAnchorLinkUserBridge iAnchorLinkUserBridge2 = (IAnchorLinkUserBridge) flexOriginInstance;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(LJFF(iAnchorLinkUserBridge2, jLongValue));
        }
        return arrayList;
    }
}
