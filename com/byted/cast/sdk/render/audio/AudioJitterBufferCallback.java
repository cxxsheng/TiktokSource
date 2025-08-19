package com.byted.cast.sdk.render.audio;

/* loaded from: classes43.dex */
public interface AudioJitterBufferCallback {
    void onAudioReadyToPlay();

    void onAudioSmoothOutput(byte[] bArr);
}
