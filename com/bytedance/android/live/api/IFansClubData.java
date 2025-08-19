package com.bytedance.android.live.api;

import android.text.TextUtils;

/* loaded from: classes39.dex */
public interface IFansClubData {
    String getAnchorId();

    IUserBadge getBadge();

    String getClubName();

    long getGuardExpiredTime();

    int getLevel();

    int getUserFansClubStatus();

    int getUserGuardStatus();

    /* renamed from: com.bytedance.android.live.api.IFansClubData$-CC, reason: invalid class name */
    /* loaded from: classes27.dex */
    public final /* synthetic */ class CC {
        public static boolean isValid(IFansClubData iFansClubData) {
            if (iFansClubData != null && !TextUtils.isEmpty(iFansClubData.getClubName())) {
                return true;
            }
            return false;
        }
    }
}
