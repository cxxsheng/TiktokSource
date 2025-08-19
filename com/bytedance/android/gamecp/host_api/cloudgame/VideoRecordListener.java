package com.bytedance.android.gamecp.host_api.cloudgame;

/* loaded from: classes35.dex */
public interface VideoRecordListener {
    void onComplete(int i, String str, VideoRecord videoRecord);

    void onReachMaxRecordTime(VideoRecord videoRecord);

    void onStart(int i, String str, VideoRecord videoRecord);

    void onStop(int i, String str, VideoRecord videoRecord);
}
