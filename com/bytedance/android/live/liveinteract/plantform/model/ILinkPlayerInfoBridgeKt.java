package com.bytedance.android.live.liveinteract.plantform.model;

import X.C21248617yr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ILinkPlayerInfoBridgeKt {
    public static final boolean isTalking(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getTalkState() > 0) {
            return true;
        }
        return false;
    }

    public static final long getLinkMicPosTagType(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getMicPosTagInfo() == null) {
            return 0L;
        }
        IMicPosTagInfo micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo();
        Intrinsics.checkNotNull(micPosTagInfo);
        return micPosTagInfo.getTagType();
    }

    public static final String getRelationship(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getUser() != null) {
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user);
            String relationship = user.getRelationship();
            Intrinsics.checkNotNull(relationship);
            return relationship;
        }
        return "null";
    }

    public static final boolean hasSpecialRadioEffect(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getMicDress() != null) {
            IMicDress micDress = iLinkPlayerInfoBridge.getMicDress();
            Intrinsics.checkNotNull(micDress);
            if (micDress.getVoiceWave() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean isKtvHost(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getMcStatus() == ILinkPlayerInfoBridge.McStatus.KTV_HOST.ordinal()) {
            return true;
        }
        return false;
    }

    public static final String getTopR(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getRank() == 1) {
            return "top1";
        }
        if (iLinkPlayerInfoBridge.getRank() == 2) {
            return "top2";
        }
        if (iLinkPlayerInfoBridge.getRank() == 3) {
            return "top3";
        }
        return "null";
    }

    public static final String getUserNameWithCut(String str) {
        if (str != null) {
            if (str.length() > 6) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) str.subSequence(0, 5));
                sb.append("...");
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return "";
    }

    public static final boolean isUnSilence(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.isLinkRoomUser()) {
            if (iLinkPlayerInfoBridge.getRoomLinkSilenceStatus() == 0 && iLinkPlayerInfoBridge.getSilenceStatus() == 0) {
                return true;
            }
            return false;
        }
        if (iLinkPlayerInfoBridge.getSilenceStatus() == 0) {
            return true;
        }
        return false;
    }

    public static final ILinkPlayerInfoBridge copy(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
        iLinkPlayerInfoBridge2.setFanTicket(iLinkPlayerInfoBridge.getFanTicket());
        iLinkPlayerInfoBridge2.setFanTicketDisplayStr(iLinkPlayerInfoBridge.getFanTicketDisplayStr());
        String mInteractIdStr = iLinkPlayerInfoBridge.getMInteractIdStr();
        String str = "";
        if (mInteractIdStr == null) {
            mInteractIdStr = "";
        }
        iLinkPlayerInfoBridge2.setInteractId(mInteractIdStr);
        String mInteractIdStr2 = iLinkPlayerInfoBridge.getMInteractIdStr();
        if (mInteractIdStr2 != null) {
            str = mInteractIdStr2;
        }
        iLinkPlayerInfoBridge2.setLinkMicUniqueIdStr(str);
        iLinkPlayerInfoBridge2.setUser(iLinkPlayerInfoBridge.getUser());
        iLinkPlayerInfoBridge2.setModifyTime(iLinkPlayerInfoBridge.getModifyTime());
        iLinkPlayerInfoBridge2.setLinkStatus(iLinkPlayerInfoBridge.getLinkStatus());
        iLinkPlayerInfoBridge2.setKSongUid(iLinkPlayerInfoBridge.getKSongUid());
        iLinkPlayerInfoBridge2.setLinkType(iLinkPlayerInfoBridge.getLinkType());
        iLinkPlayerInfoBridge2.setRoleType(iLinkPlayerInfoBridge.getRoleType());
        iLinkPlayerInfoBridge2.setListUserRole(iLinkPlayerInfoBridge.getListUserRole());
        iLinkPlayerInfoBridge2.setPaidMoney(iLinkPlayerInfoBridge.getPaidMoney());
        iLinkPlayerInfoBridge2.setLinkDuration(iLinkPlayerInfoBridge.getLinkDuration());
        iLinkPlayerInfoBridge2.setUserPosition(iLinkPlayerInfoBridge.getUserPosition());
        iLinkPlayerInfoBridge2.setSilenceStatus(iLinkPlayerInfoBridge.getSilenceStatus());
        iLinkPlayerInfoBridge2.setLocation(iLinkPlayerInfoBridge.getLocation());
        iLinkPlayerInfoBridge2.setModifyTimeInNano(iLinkPlayerInfoBridge.getModifyTimeInNano());
        iLinkPlayerInfoBridge2.setTalkState(iLinkPlayerInfoBridge.getTalkState());
        iLinkPlayerInfoBridge2.setOpenSendGift(iLinkPlayerInfoBridge.isOpenSendGift());
        iLinkPlayerInfoBridge2.setHasInvited(iLinkPlayerInfoBridge.isHasInvited());
        iLinkPlayerInfoBridge2.setHasApplied(iLinkPlayerInfoBridge.isHasApplied());
        iLinkPlayerInfoBridge2.setHost(iLinkPlayerInfoBridge.isHost());
        iLinkPlayerInfoBridge2.setMediaType(iLinkPlayerInfoBridge.getMediaType());
        iLinkPlayerInfoBridge2.setCornerMarkUrl(iLinkPlayerInfoBridge.getCornerMarkUrl());
        iLinkPlayerInfoBridge2.setClientVersion(iLinkPlayerInfoBridge.getClientVersion());
        iLinkPlayerInfoBridge2.setAppId(iLinkPlayerInfoBridge.getAppId());
        iLinkPlayerInfoBridge2.setDevicePlatform(iLinkPlayerInfoBridge.getDevicePlatform());
        iLinkPlayerInfoBridge2.setApplyType(iLinkPlayerInfoBridge.getApplyType());
        iLinkPlayerInfoBridge2.setApplyTypeNew(iLinkPlayerInfoBridge.getApplyTypeNew());
        iLinkPlayerInfoBridge2.setLinkedListUserInfo(iLinkPlayerInfoBridge.getLinkedListUserInfo());
        iLinkPlayerInfoBridge2.setBackground(iLinkPlayerInfoBridge.isBackground());
        iLinkPlayerInfoBridge2.setSelfBackground(iLinkPlayerInfoBridge.isSelfBackground());
        iLinkPlayerInfoBridge2.setMatchEffect(iLinkPlayerInfoBridge.getMatchEffect());
        iLinkPlayerInfoBridge2.setCityEffect(iLinkPlayerInfoBridge.getCityEffect());
        iLinkPlayerInfoBridge2.setShowCityEffect(iLinkPlayerInfoBridge.getShowCityEffect());
        iLinkPlayerInfoBridge2.setMIsJoinUser(iLinkPlayerInfoBridge.getMIsJoinUser());
        iLinkPlayerInfoBridge2.setMicDress(iLinkPlayerInfoBridge.getMicDress());
        iLinkPlayerInfoBridge2.setEnlarged(iLinkPlayerInfoBridge.isEnlarged());
        iLinkPlayerInfoBridge2.setLinkmic2DAvatar(iLinkPlayerInfoBridge.getLinkmic2DAvatar());
        iLinkPlayerInfoBridge2.setChorusGuestStatus(iLinkPlayerInfoBridge.getChorusGuestStatus());
        iLinkPlayerInfoBridge2.setOriginLinkType(iLinkPlayerInfoBridge.getOriginLinkType());
        iLinkPlayerInfoBridge2.setAiGuestType(iLinkPlayerInfoBridge.getAiGuestType());
        iLinkPlayerInfoBridge2.setSelfDisciplineDuration(iLinkPlayerInfoBridge.getSelfDisciplineDuration());
        iLinkPlayerInfoBridge2.setSelfDisciplineTargetDuration(iLinkPlayerInfoBridge.getSelfDisciplineTargetDuration());
        iLinkPlayerInfoBridge2.setThemedCompetitionRole(iLinkPlayerInfoBridge.getThemedCompetitionRole());
        iLinkPlayerInfoBridge2.setWaitingListUserInfo(iLinkPlayerInfoBridge.getWaitingListUserInfo());
        iLinkPlayerInfoBridge2.setRank(iLinkPlayerInfoBridge.getRank());
        iLinkPlayerInfoBridge2.setPaidCount(iLinkPlayerInfoBridge.getPaidCount());
        iLinkPlayerInfoBridge2.setStats(iLinkPlayerInfoBridge.getStats());
        iLinkPlayerInfoBridge2.setLinkRoomUser(iLinkPlayerInfoBridge.isLinkRoomUser());
        iLinkPlayerInfoBridge2.setLinkRoomId(iLinkPlayerInfoBridge.getLinkRoomId());
        iLinkPlayerInfoBridge2.setRoomLinkSilenceStatus(iLinkPlayerInfoBridge.getRoomLinkSilenceStatus());
        iLinkPlayerInfoBridge2.setAnonymous(iLinkPlayerInfoBridge.isAnonymous());
        iLinkPlayerInfoBridge2.setMicPosTagInfo(iLinkPlayerInfoBridge.getMicPosTagInfo());
        iLinkPlayerInfoBridge2.setUserHighScoreSongTag(iLinkPlayerInfoBridge.getUserHighScoreSongTag());
        iLinkPlayerInfoBridge2.setPaidUserLeave(iLinkPlayerInfoBridge.isPaidUserLeave());
        iLinkPlayerInfoBridge2.setMcStatus(iLinkPlayerInfoBridge.getMcStatus());
        iLinkPlayerInfoBridge2.setClientUIPosition(iLinkPlayerInfoBridge.getClientUIPosition());
        return iLinkPlayerInfoBridge2;
    }
}
