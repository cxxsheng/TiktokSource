package com.bytedance.android.ec.common.api.usertracker;

/* loaded from: classes53.dex */
public interface IECUserTrackerService {
    void enterPage(UserTrackerContext userTrackerContext);

    IECUserTrackerMarketingService getMarketingService();

    void leavePage(UserTrackerContext userTrackerContext);
}
