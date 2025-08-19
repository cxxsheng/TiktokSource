package com.byted.dlna.source.impl;

import android.content.Context;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.byted.dlna.source.api.DLNAServiceInfo;
import com.byted.dlna.source.api.IDLNABrowseListener;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import java.util.List;

/* loaded from: classes43.dex */
public interface IDLNASource {

    /* renamed from: com.byted.dlna.source.impl.IDLNASource$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$send(IDLNASource iDLNASource, DLNAServiceInfo dLNAServiceInfo, String str, ISendResultListener iSendResultListener) {
        }
    }

    void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener);

    void addVolume();

    void changeDanmakuSetting(DanmakuBean danmakuBean);

    void changeResolution(Resolution resolution);

    void changeSpeed(Speed speed);

    void clearDramaList();

    void deleteDramaList(List<String> list);

    void destroy();

    int detect(ServiceInfo serviceInfo, int i, int i2);

    void getDeviceInfo(DLNAServiceInfo dLNAServiceInfo, IGetDeviceInfoListener iGetDeviceInfoListener);

    void getMediaInfo(ServiceInfo serviceInfo);

    ServiceInfo getServiceInfo();

    DeviceInfo getSinkDeviceInfo(String str, int i);

    void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener);

    void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener);

    void getVolume(IResultListener iResultListener);

    void init(Context context, Config config);

    void onNetworkChangeReady();

    void pause();

    void play(DLNAPlayerInfo dLNAPlayerInfo);

    void playDramaId(String str, IResultListener iResultListener);

    void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener);

    void playNextDrama();

    void playPreDrama();

    void resume();

    void seekTo(long j, int i);

    void send(DLNAServiceInfo dLNAServiceInfo, String str, ISendResultListener iSendResultListener);

    void setBrowseResultListener(IDLNABrowseListener iDLNABrowseListener);

    void setInheritConfig(int i, IResultListener iResultListener);

    void setLoopMode(int i, int i2, IResultListener iResultListener);

    void setMediaInfoListener(IMediaInfoListener iMediaInfoListener);

    void setMessageListener(IMessageListener iMessageListener);

    void setPlayerListener(IPlayerListener iPlayerListener);

    void setPlayerListener(IDLNAPlayerListener iDLNAPlayerListener);

    void setRepeatMode(int i, IResultListener iResultListener);

    void setShouldRestartBrowse(boolean z);

    void setSkip(int i, IResultListener iResultListener);

    void setStretchMode(int i, IResultListener iResultListener);

    void setSubtitle(Subtitle subtitle, IResultListener iResultListener);

    void setVolume(int i);

    void startBrowse();

    void stop();

    void stopBrowse();

    void subVolume();
}
