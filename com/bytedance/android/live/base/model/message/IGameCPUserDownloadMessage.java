package com.bytedance.android.live.base.model.message;

/* loaded from: classes27.dex */
public interface IGameCPUserDownloadMessage extends IBaseLiveMessage {
    String getDownloadContent();

    long getDownloadCount();

    int getFromType();

    String getGameName();

    String getUserNickName();
}
