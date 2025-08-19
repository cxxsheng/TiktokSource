package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;

/* loaded from: classes35.dex */
public interface IGameCPFmpMonitorService extends C0PEI {
    void addEventExtra(String str, String str2, String str3, String str4);

    void addEventField(String str, String str2, String str3, String str4);

    void addTrackExtra(String str, String str2, String str3);

    void addTrackField(String str, String str2, String str3);

    void endComponentFmp(String str, String str2, long j);

    void markActionEnd(String str, String str2);

    void markActionStart(String str, String str2, String str3, boolean z);

    void markEventActionEnd(String str, String str2, String str3);

    void markEventActionStart(String str, String str2, String str3, String str4);

    void startComponentFmp(String str, String str2);

    void startFmpTrack(String str, String str2);

    void stopFmpTrack(String str, String str2);
}
