package com.byted.link.source.api;

import android.content.Context;
import android.net.Uri;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.link.source.impl.BDLinkSourceImpl;
import com.byted.link.source.impl.IBDLinkSource;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSource implements IBDLinkSource {
    public BDLinkSourceImpl impl;

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void addVolume() {
        this.impl.addVolume();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void clearDramaList() {
        this.impl.clearDramaList();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void destroy() {
        this.impl.destroy();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void disableQueryPlayState() {
        this.impl.disableQueryPlayState();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void enableQueryPlayState() throws JSONException {
        this.impl.enableQueryPlayState();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public BDLinkServiceInfo getCurrentPlayServiceInfo() {
        return this.impl.getCurrentPlayServiceInfo();
    }

    public BDLinkServiceInfo getServiceInfo() {
        return this.impl.getServiceInfo();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public List<ServiceInfo> getSsdpServiceInfoList() {
        return this.impl.getSsdpServiceInfoList();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void pause() {
        this.impl.pause();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playNextDrama() {
        this.impl.playNextDrama();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playPreDrama() {
        this.impl.playPreDrama();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void resume() {
        this.impl.resume();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startBrowse() {
        this.impl.startBrowse();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startSsdpBrowse() throws JSONException {
        this.impl.startSsdpBrowse();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stop() throws InterruptedException {
        this.impl.stop();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopBrowse() {
        this.impl.stopBrowse();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopServer() {
        this.impl.stopServer();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void stopSsdpBrowse() throws JSONException {
        this.impl.stopSsdpBrowse();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void subVolume() {
        this.impl.subVolume();
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeDanmakuSetting(DanmakuBean danmakuBean) {
        this.impl.changeDanmakuSetting(danmakuBean);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeResolution(Resolution resolution) {
        this.impl.changeResolution(resolution);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void changeSpeed(Speed speed) {
        this.impl.changeSpeed(speed);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void connect(BDLinkServiceInfo bDLinkServiceInfo) {
        this.impl.connect(bDLinkServiceInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public boolean disConnect(BDLinkServiceInfo bDLinkServiceInfo) {
        return this.impl.disConnect(bDLinkServiceInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void getMediaInfo(ServiceInfo serviceInfo) {
        this.impl.getMediaInfo(serviceInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void onDiskCacheFoundService(ServiceInfo serviceInfo) throws JSONException {
        this.impl.onDiskCacheFoundService(serviceInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void onSsdpDeviceOffline(ServiceInfo serviceInfo) throws JSONException {
        this.impl.onSsdpDeviceOffline(serviceInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void play(PlayerInfo playerInfo) throws JSONException {
        this.impl.play(playerInfo);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setBrowseResultListener(IBrowseListener iBrowseListener) {
        this.impl.setBrowseResultListener(iBrowseListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setConnectListener(IConnectListener iConnectListener) {
        this.impl.setConnectListener(iConnectListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.impl.setMediaInfoListener(iMediaInfoListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setMessageListener(IMessageListener iMessageListener) {
        this.impl.setMessageListener(iMessageListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setPlayerListener(com.byted.cast.common.source.IPlayerListener iPlayerListener) {
        this.impl.setPlayerListener(iPlayerListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setPrivateChannel(String str) {
        this.impl.setPrivateChannel(str);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpBrowseResultListener(IBrowseListener iBrowseListener) {
        this.impl.setSsdpBrowseResultListener(iBrowseListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpPrivateChannel(String str) {
        this.impl.setSsdpPrivateChannel(str);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        this.impl.setSsdpWriteCacheListener(iWriteCacheListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void setVolume(int i) {
        this.impl.setVolume(i);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void startServer(String str) {
        this.impl.startServer(str);
    }

    public BDLinkSource(ContextManager.CastContext castContext) {
        this.impl = new BDLinkSourceImpl(castContext);
    }

    public void getSinkDeviceInfo(ServiceInfo serviceInfo, ISinkDeviceInfoListener iSinkDeviceInfoListener) {
        this.impl.getSinkDeviceInfo(serviceInfo, iSinkDeviceInfoListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void init(Context context, Config config) {
        this.impl.init(context, config);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public boolean ping(String str, int i) {
        return this.impl.ping(str, i);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void playDramaId(String str, IResultListener iResultListener) {
        this.impl.playDramaId(str, iResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void register(BDLinkServiceInfo bDLinkServiceInfo, IRegisterResultListener iRegisterResultListener) throws JSONException {
        this.impl.register(bDLinkServiceInfo, iRegisterResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void seekTo(long j, int i) {
        this.impl.seekTo(j, i);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public String sendSync(BDLinkServiceInfo bDLinkServiceInfo, String str) {
        return this.impl.sendSync(bDLinkServiceInfo, str);
    }

    public void setRepeatMode(int i, IResultListener iResultListener) {
        this.impl.setRepeatMode(i, iResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void unregister(BDLinkServiceInfo bDLinkServiceInfo, IRegisterResultListener iRegisterResultListener) throws JSONException {
        this.impl.unregister(bDLinkServiceInfo, iRegisterResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public DeviceInfo getSinkDeviceInfo(String str, int i) {
        return this.impl.getSinkDeviceInfo(str, i);
    }

    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        this.impl.addDramaList(dramaBeanArr, str, iResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        return this.impl.detect(serviceInfo, i, i2);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void getMsg(BDLinkServiceInfo bDLinkServiceInfo, String str, ISendResultListener iSendResultListener) throws JSONException {
        this.impl.getMsg(bDLinkServiceInfo, str, iSendResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void send(BDLinkServiceInfo bDLinkServiceInfo, String str, ISendResultListener iSendResultListener) throws JSONException {
        this.impl.send(bDLinkServiceInfo, str, iSendResultListener);
    }

    @Override // com.byted.link.source.impl.IBDLinkSource
    public void play(BDLinkServiceInfo bDLinkServiceInfo, Uri uri, int i) {
        this.impl.play(bDLinkServiceInfo, uri, i);
    }

    public void playDramaList(BDLinkServiceInfo bDLinkServiceInfo, List<DramaBean> list, String str, IResultListener iResultListener) throws JSONException {
        this.impl.playDramaList(bDLinkServiceInfo, list, str, iResultListener);
    }
}
