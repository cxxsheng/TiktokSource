package com.bytedance.android.ec.adapter.api.messagev2;

import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;

/* loaded from: classes48.dex */
public interface IPlatformMessageManagerAdapter {
    void addListener(int i, IECExternalMessageListener iECExternalMessageListener);

    long getVirtualRoomId();

    void release();

    void startMessage();
}
