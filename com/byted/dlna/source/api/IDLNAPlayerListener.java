package com.byted.dlna.source.api;

/* loaded from: classes43.dex */
public interface IDLNAPlayerListener {
    void onCompletion();

    void onError(int i, int i2);

    void onError(int i, String str);

    void onInfo(int i, int i2);

    void onLoading();

    void onPause();

    void onPlayCommandSuccess();

    void onPositionUpdate(long j, long j2);

    void onSeekComplete(long j);

    void onStart();

    void onStop();

    void onVolumeChanged(float f);
}
