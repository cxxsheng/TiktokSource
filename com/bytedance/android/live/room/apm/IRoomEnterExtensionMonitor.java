package com.bytedance.android.live.room.apm;

/* loaded from: classes52.dex */
public interface IRoomEnterExtensionMonitor {
    void addInfo(int i, String str, String str2);

    void clearExtraEnterRecord();

    String getSid();

    void markEnterUpload4EnterMonitor();

    void recoveryMonitorUploadIfNeed();
}
