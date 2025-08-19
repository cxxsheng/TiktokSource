package com.bytedance.android.livesdk.chatroom.enterroom;

import io.reactivex.disposables.Disposable;

/* loaded from: classes23.dex */
public interface IUpdateLastEnterRoomTimeTask {
    void countDown();

    Disposable getDisposable();

    void setDisposable(Disposable disposable);
}
