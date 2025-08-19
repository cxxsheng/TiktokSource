package com.bytedance.android.live.liveinteract.plantform.model;

import X.C21248617yr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ILinkedListUserInfoKt {
    public static final boolean same(ILinkedListUserInfo iLinkedListUserInfo, ILinkedListUserInfo iLinkedListUserInfo2) {
        Intrinsics.checkNotNullParameter(iLinkedListUserInfo, "<this>");
        if (iLinkedListUserInfo2 == null || iLinkedListUserInfo.getJoinChannelTime() != iLinkedListUserInfo2.getJoinChannelTime() || iLinkedListUserInfo.getExpectLeaveTime() != iLinkedListUserInfo2.getExpectLeaveTime() || iLinkedListUserInfo.getCurrentTime() != iLinkedListUserInfo2.getCurrentTime()) {
            return false;
        }
        return true;
    }

    public static final ILinkedListUserInfo copyLinkedListUserInfo(long j, long j2, long j3) {
        ILinkedListUserInfo iLinkedListUserInfo = (ILinkedListUserInfo) C21248617yr.LIZLLL(ILinkedListUserInfo.class);
        iLinkedListUserInfo.setJoinChannelTime(j);
        iLinkedListUserInfo.setExpectLeaveTime(j2);
        iLinkedListUserInfo.setCurrentTime(j3);
        return iLinkedListUserInfo;
    }
}
