package com.bytedance.android.livehostapi.business.depend.gamecp;

/* loaded from: classes25.dex */
public interface IGameCPFmpMonitorService {
    void addTrackExtra(String str, String str2, String str3);

    void markActionEnd(String str, String str2);

    void markActionStart(String str, String str2, String str3, boolean z);

    void stopFmpTrack(String str, String str2);
}
