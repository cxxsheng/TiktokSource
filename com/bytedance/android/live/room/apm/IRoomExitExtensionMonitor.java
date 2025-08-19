package com.bytedance.android.live.room.apm;

import org.json.JSONObject;

/* loaded from: classes52.dex */
public interface IRoomExitExtensionMonitor {
    JSONObject createExtraForLiveSquare(String str);

    void markEnterUpload4ExitMonitor(String str, String str2);

    void markExitUpload4ExitMonitor();
}
