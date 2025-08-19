package com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener;

import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;

/* loaded from: classes47.dex */
public interface IReplayPreLoadExecutor {
    <T extends IReplayPreLoadRequest> int preLoad(T t2);

    void release();
}
