package com.bytedance.android.live.liveinteract.plantform.model;

import X.C21248617yr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class IChannelLinkUserKt {
    public static final IChannelLinkUser copy(IChannelLinkUser iChannelLinkUser) {
        Intrinsics.checkNotNullParameter(iChannelLinkUser, "<this>");
        IChannelLinkUser iChannelLinkUser2 = (IChannelLinkUser) C21248617yr.LIZLLL(IChannelLinkUser.class);
        iChannelLinkUser2.setUserFlex(iChannelLinkUser.getUserFlex());
        iChannelLinkUser2.setLinkStatus(iChannelLinkUser.getLinkStatus());
        iChannelLinkUser2.setLinkType(iChannelLinkUser.getLinkType());
        iChannelLinkUser2.setSilenceStatus(iChannelLinkUser.getSilenceStatus());
        iChannelLinkUser2.setModifyTime(iChannelLinkUser.getModifyTime());
        iChannelLinkUser2.setRoleType(iChannelLinkUser.getRoleType());
        iChannelLinkUser2.setApplyType(iChannelLinkUser.getApplyType());
        iChannelLinkUser2.setInviteType(iChannelLinkUser.getInviteType());
        iChannelLinkUser2.setLinkerReportor(iChannelLinkUser.getLinkerReportor());
        iChannelLinkUser2.setRtcUserId(iChannelLinkUser.getRtcUserId());
        iChannelLinkUser2.setExtra(iChannelLinkUser.getExtra());
        return iChannelLinkUser2;
    }
}
