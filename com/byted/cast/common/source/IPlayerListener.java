package com.byted.cast.common.source;

import com.byted.cast.common.bean.DramaBean;

/* loaded from: classes43.dex */
public interface IPlayerListener {

    /* renamed from: com.byted.cast.common.source.IPlayerListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onError(IPlayerListener iPlayerListener, int i, int i2) {
        }

        public static void $default$onError(IPlayerListener iPlayerListener, int i, String str) {
        }

        public static void $default$onError(IPlayerListener iPlayerListener, ServiceInfo serviceInfo, int i, String str) {
        }

        public static void $default$onInfo(IPlayerListener iPlayerListener, int i, int i2) {
        }

        public static void $default$onInfo(IPlayerListener iPlayerListener, int i, int i2, String str) {
        }

        public static void $default$onPlayCommandSuccess(IPlayerListener iPlayerListener) {
        }
    }

    void onCompletion();

    void onDramaId(ServiceInfo serviceInfo, String str);

    void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr);

    void onError(int i, int i2);

    void onError(int i, String str);

    void onError(ServiceInfo serviceInfo, int i, String str);

    void onInfo(int i, int i2);

    void onInfo(int i, int i2, String str);

    void onLoading();

    void onPause();

    void onPlayCommandSuccess();

    void onPositionUpdate(long j, long j2);

    void onSeekComplete(long j);

    void onStart();

    void onStop();

    void onVolumeChanged(float f);
}
