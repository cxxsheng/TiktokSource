package com.byted.cast.vcast.server;

import com.byted.cast.mediacommon.render.parameters.CodecId;

/* loaded from: classes43.dex */
public interface INativeServerListener {
    void onAudioOutput(String str, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j);

    void onCancelRequest(String str, long j, long j2);

    void onCastRequest(String str, String str2);

    void onConnected(int i, String str, int i2, String str2);

    void onDisconnected(int i, String str, int i2, int i3, String str2);

    void onError(int i, String str);

    void onLogger(LogLevel logLevel, String str);

    void onMessage(String str, String str2);

    void onMonitor(String str, String str2);

    void onReceiveAudio(String str, CodecId codecId, byte[] bArr, long j);

    boolean onRequestScreenshot(String str);

    int onStartMirrorAuthorization();

    void onStartServer(int i);

    void onStatistics(int i, int i2);

    void onStopServer();

    void onStuck(int i, int i2);

    void onVideoSizeChanged(String str, int i, int i2, int i3, int i4);
}
