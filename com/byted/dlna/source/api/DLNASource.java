package com.byted.dlna.source.api;

import android.content.Context;
import com.byted.cast.common.ContextManager;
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
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.impl.DLNASourceImpl;
import com.byted.dlna.source.impl.IDLNASource;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class DLNASource implements IDLNASource {
    public DLNASourceImpl impl;

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void addVolume() {
        this.impl.addVolume();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void clearDramaList() {
        this.impl.clearDramaList();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void destroy() {
        this.impl.destroy();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public ServiceInfo getServiceInfo() {
        return this.impl.getServiceInfo();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void onNetworkChangeReady() throws JSONException {
        this.impl.onNetworkChangeReady();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void pause() {
        this.impl.pause();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playNextDrama() {
        this.impl.playNextDrama();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playPreDrama() {
        this.impl.playPreDrama();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void resume() {
        this.impl.resume();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void startBrowse() throws JSONException {
        this.impl.startBrowse();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void stop() {
        this.impl.stop();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void stopBrowse() throws JSONException {
        this.impl.stopBrowse();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void subVolume() {
        this.impl.subVolume();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeDanmakuSetting(DanmakuBean danmakuBean) {
        this.impl.changeDanmakuSetting(danmakuBean);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeResolution(Resolution resolution) {
        this.impl.changeResolution(resolution);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeSpeed(Speed speed) {
        this.impl.changeSpeed(speed);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void deleteDramaList(List<String> list) {
        this.impl.deleteDramaList(list);
    }

    public Device getDevice(DLNAServiceInfo dLNAServiceInfo) {
        return this.impl.getDevice(dLNAServiceInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getMediaInfo(ServiceInfo serviceInfo) {
        this.impl.getMediaInfo(serviceInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getVolume(IResultListener iResultListener) {
        this.impl.getVolume(iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void play(DLNAPlayerInfo dLNAPlayerInfo) throws JSONException {
        this.impl.play(dLNAPlayerInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setBrowseResultListener(IDLNABrowseListener iDLNABrowseListener) {
        this.impl.setBrowseResultListener(iDLNABrowseListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.impl.setMediaInfoListener(iMediaInfoListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setMessageListener(IMessageListener iMessageListener) {
        this.impl.setMessageListener(iMessageListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setPlayerListener(IPlayerListener iPlayerListener) {
        this.impl.setPlayerListener(iPlayerListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setShouldRestartBrowse(boolean z) {
        this.impl.setShouldRestartBrowse(z);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setVolume(int i) {
        this.impl.setVolume(i);
    }

    public DLNASource(ContextManager.CastContext castContext) {
        this.impl = new DLNASourceImpl(castContext);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setPlayerListener(IDLNAPlayerListener iDLNAPlayerListener) {
        this.impl.setPlayerListener(iDLNAPlayerListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getDeviceInfo(DLNAServiceInfo dLNAServiceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        this.impl.getDeviceInfo(dLNAServiceInfo, iGetDeviceInfoListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public DeviceInfo getSinkDeviceInfo(String str, int i) {
        return this.impl.getSinkDeviceInfo(str, i);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getStatusAndMediaInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        this.impl.getStatusAndMediaInfo(serviceInfo, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getStatusInfo(ServiceInfo serviceInfo, IResultListener iResultListener) {
        this.impl.getStatusInfo(serviceInfo, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void init(Context context, Config config) {
        this.impl.init(context, config);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playDramaId(String str, IResultListener iResultListener) {
        this.impl.playDramaId(str, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void seekTo(long j, int i) {
        this.impl.seekTo(j, i);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setInheritConfig(int i, IResultListener iResultListener) {
        this.impl.setInheritConfig(i, iResultListener);
    }

    public void setOption(int i, Object... objArr) {
        this.impl.setOption(i, objArr);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setRepeatMode(int i, IResultListener iResultListener) {
        this.impl.setRepeatMode(i, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setSkip(int i, IResultListener iResultListener) {
        this.impl.setSkip(i, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setStretchMode(int i, IResultListener iResultListener) {
        this.impl.setStretchMode(i, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        this.impl.setSubtitle(subtitle, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        this.impl.addDramaList(dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        return this.impl.detect(serviceInfo, i, i2);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void send(DLNAServiceInfo dLNAServiceInfo, String str, ISendResultListener iSendResultListener) {
        this.impl.send(dLNAServiceInfo, str, iSendResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setLoopMode(int i, int i2, IResultListener iResultListener) {
        this.impl.setLoopMode(i, i2, iResultListener);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener) {
        this.impl.playDramaList(serviceInfo, list, str, iResultListener);
    }
}
