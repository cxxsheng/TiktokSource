package com.bytedance.android.livehostapi.business.multitask;

import android.content.Context;

/* loaded from: classes52.dex */
public interface IIndependentTaskManager {
    boolean getCurrentLocalSwitchStatus();

    boolean isMultiTaskOpen();

    boolean isMultiTaskServerConfigOpen();

    boolean isNewLiveActivity(Context context);

    void setLocalSwitchStatus(boolean z);
}
