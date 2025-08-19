package com.byted.cast.vcast.api;

import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.vcast.server.LogLevel;

/* loaded from: classes43.dex */
public interface ILocalServerListener {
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

    void onStart(int i);

    boolean onStartMirrorAuthorization();

    void onStartRecorder();

    void onStatistics(int i);

    void onStop();

    void onStopRecorder();

    void onStuck(int i, int i2);

    void onVideoSizeChanged(String str, int i, int i2, int i3, int i4);
}
