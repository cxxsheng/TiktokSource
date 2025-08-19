package com.bytedance.android.live.pcdn.api;

/* loaded from: classes26.dex */
public interface IPCDNDownloaderListener {
    void notifyAllCompleteFiles(String[] strArr);

    void notifyAllUnfinishedFiles(String[] strArr);

    void notifyMsg(String str, String str2);

    void notifyOdlLog(int i, String str);

    void notifyPointLog(int i, String str);
}
