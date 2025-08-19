package com.bytedance.android.gamecp.host_api.service.depend;

import com.bytedance.android.gamecp.host_api.im.IMMessageListener;

/* loaded from: classes35.dex */
public interface ILiveImService {
    void addMessageListener(long j, String str, IMMessageListener iMMessageListener);

    void removeMessageListener(long j, IMMessageListener iMMessageListener);
}
