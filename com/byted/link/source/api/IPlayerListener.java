package com.byted.link.source.api;

import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.source.ServiceInfo;

/* loaded from: classes43.dex */
public interface IPlayerListener {

    /* renamed from: com.byted.link.source.api.IPlayerListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onDramaId(IPlayerListener iPlayerListener, ServiceInfo serviceInfo, String str) {
        }

        public static void $default$onDramaList(IPlayerListener iPlayerListener, ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
        }
    }

    void onCompletion();

    void onDramaId(ServiceInfo serviceInfo, String str);

    void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr);

    void onError(int i, int i2);

    void onInfo(int i, int i2);

    void onLoading();

    void onPause();

    void onPositionUpdate(long j, long j2);

    void onSeekComplete(long j);

    void onStart();

    void onStop();

    void onVolumeChanged(float f);
}
