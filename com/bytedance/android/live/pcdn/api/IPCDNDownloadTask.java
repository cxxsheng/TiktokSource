package com.bytedance.android.live.pcdn.api;

/* loaded from: classes26.dex */
public interface IPCDNDownloadTask {
    void deleteFile();

    long getProgress();

    int getSpeed();

    void setStringValue(String str, String str2);

    int start(IPCDNDownloadTaskListener iPCDNDownloadTaskListener);

    void stop();
}
