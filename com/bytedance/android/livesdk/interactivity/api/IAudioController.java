package com.bytedance.android.livesdk.interactivity.api;

/* loaded from: classes27.dex */
public interface IAudioController {
    void clear();

    boolean startAsrAudio();

    boolean startRecordAudio();

    boolean stopAsrAudio();

    boolean stopRecordAudio(boolean z, boolean z2);
}
