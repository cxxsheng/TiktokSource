package com.byted.cast.common.api;

import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.MediaAssetBean;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes43.dex */
public class PlayerInfo {
    public String aesIV;
    public String aesKey;
    public int cameraId;
    public int codecId;
    public boolean customAudioEnable;
    public DanmakuBean danmaku;
    public List<DramaBean> dramaBeans;
    public String extra;
    public boolean fakePlay;
    public int featureConfig;
    public String header;
    public int inheritConfig;
    public boolean isAutoBitrate;
    public boolean isRedirectUrl;
    public String localPath;
    public int loopMode;
    public MediaAssetBean mediaAssetBean;
    public boolean mute;
    public String screenCode;
    public int serverMode;
    public int serverType;
    public ServiceInfo serviceInfo;
    public int shuffle;
    public int skip;
    public String startDramaId;
    public long startPosition;
    public int stretch;
    public int tag;
    public int type;
    public String url;
    public boolean useBdLedService;
    public boolean useCustomizedService;
    public int videoSrc;
    public float speed = 1.0f;
    public int resolutionLevel = -1;
    public int bitRateLevel = -1;
    public boolean audioEnable = true;
    public int audioSrc = 1;
    public int fps = 30;
    public int bitrate = -1;

    public String getAesIV() {
        return this.aesIV;
    }

    public String getAesKey() {
        return this.aesKey;
    }

    public int getAudioSource() {
        return this.audioSrc;
    }

    public int getBitRateLevel() {
        return this.bitRateLevel;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public int getCameraId() {
        return this.cameraId;
    }

    public int getCodecId() {
        return this.codecId;
    }

    public DanmakuBean getDanmaku() {
        return this.danmaku;
    }

    public List<DramaBean> getDramaBeans() {
        return this.dramaBeans;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getFeatureConfig() {
        return this.featureConfig;
    }

    public int getFps() {
        return this.fps;
    }

    public String getHeader() {
        return this.header;
    }

    public int getInheritConfig() {
        return this.inheritConfig;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public MediaAssetBean getMetaDataBean() {
        return this.mediaAssetBean;
    }

    public int getResolutionLevel() {
        return this.resolutionLevel;
    }

    public String getScreenCode() {
        return this.screenCode;
    }

    public int getServerMode() {
        return this.serverMode;
    }

    public int getServerType() {
        return this.serverType;
    }

    public ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public int getShuffle() {
        return this.shuffle;
    }

    public int getSkip() {
        return this.skip;
    }

    public float getSpeed() {
        return this.speed;
    }

    public String getStartDramaId() {
        return this.startDramaId;
    }

    public long getStartPosition() {
        return this.startPosition;
    }

    public int getStretch() {
        return this.stretch;
    }

    public int getTag() {
        return this.tag;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVideoSrc() {
        return this.videoSrc;
    }

    public boolean isAudioEnable() {
        return this.audioEnable;
    }

    public boolean isAutoBitrate() {
        return this.isAutoBitrate;
    }

    public boolean isCustomAudioEnable() {
        return this.customAudioEnable;
    }

    public boolean isFakePlay() {
        return this.fakePlay;
    }

    public boolean isMute() {
        return this.mute;
    }

    public boolean isRedirectUrl() {
        return this.isRedirectUrl;
    }

    public boolean isUseBdLedService() {
        return this.useBdLedService;
    }

    public boolean isUseCustomizedService() {
        return this.useCustomizedService;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerInfo{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", dramaBeans='");
        sb.append(this.dramaBeans);
        sb.append('\'');
        sb.append(", localPath='");
        sb.append(this.localPath);
        sb.append('\'');
        sb.append(", mediaAssetBean=");
        sb.append(this.mediaAssetBean);
        sb.append(", serviceInfo=");
        sb.append(this.serviceInfo);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", header='");
        sb.append(this.header);
        sb.append('\'');
        sb.append(", aesKey='");
        sb.append(this.aesKey);
        sb.append('\'');
        sb.append(", aesIV='");
        sb.append(this.aesIV);
        sb.append('\'');
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", startDramaId='");
        sb.append(this.startDramaId);
        sb.append('\'');
        sb.append(", resolutionLevel=");
        sb.append(this.resolutionLevel);
        sb.append(", bitRateLevel=");
        sb.append(this.bitRateLevel);
        sb.append(", audioEnable=");
        sb.append(this.audioEnable);
        sb.append(", audioSrc=");
        sb.append(this.audioSrc);
        sb.append(", videoSrc=");
        sb.append(this.videoSrc);
        sb.append(", cameraId=");
        sb.append(this.cameraId);
        sb.append(", isAutoBitrate=");
        sb.append(this.isAutoBitrate);
        sb.append(", screenCode='");
        sb.append(this.screenCode);
        sb.append('\'');
        sb.append(", customAudioEnable=");
        sb.append(this.customAudioEnable);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", serverType=");
        sb.append(this.serverType);
        sb.append(", serverMode=");
        sb.append(this.serverMode);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", danmaku=");
        sb.append(this.danmaku);
        sb.append(", useCustomizedService=");
        sb.append(this.useCustomizedService);
        sb.append(", useBdLedService=");
        sb.append(this.useBdLedService);
        sb.append(", isRedirectUrl=");
        sb.append(this.isRedirectUrl);
        sb.append(", loopMode=");
        sb.append(this.loopMode);
        sb.append(", shuffle=");
        sb.append(this.shuffle);
        sb.append(", stretch=");
        sb.append(this.stretch);
        sb.append(", mute=");
        sb.append(this.mute);
        sb.append(", skip=");
        sb.append(this.skip);
        sb.append(", inheritConfig=");
        sb.append(this.inheritConfig);
        sb.append(", fakePlay=");
        sb.append(this.fakePlay);
        sb.append(", featureConfig=");
        sb.append(this.featureConfig);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAesIV(String str) {
        this.aesIV = str;
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public void setAudioEnable(boolean z) {
        this.audioEnable = z;
    }

    public void setAudioSource(int i) {
        this.audioSrc = i;
    }

    public void setAutoBitrate(boolean z) {
        this.isAutoBitrate = z;
    }

    public void setBitRateLevel(int i) {
        this.bitRateLevel = i;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setCameraId(int i) {
        this.cameraId = i;
    }

    public void setCodecId(int i) {
        this.codecId = i;
    }

    public void setCustomAudioEnable(boolean z) {
        this.customAudioEnable = z;
    }

    public void setDanmaku(DanmakuBean danmakuBean) {
        this.danmaku = danmakuBean;
    }

    public void setDramaBeans(List<DramaBean> list) {
        this.dramaBeans = list;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFakePlay(boolean z) {
        this.fakePlay = z;
    }

    public void setFeatureConfig(int i) {
        this.featureConfig = i;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHeader(String str) {
        this.header = str;
    }

    public void setInheritConfig(int i) {
        this.inheritConfig = i;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setLoopMode(int i) {
        this.loopMode = i;
    }

    public void setMetaDataBean(MediaAssetBean mediaAssetBean) {
        this.mediaAssetBean = mediaAssetBean;
    }

    public void setMute(boolean z) {
        this.mute = z;
    }

    public void setRedirectUrl(boolean z) {
        this.isRedirectUrl = z;
    }

    public void setResolutionLevel(int i) {
        this.resolutionLevel = i;
    }

    public void setScreenCode(String str) {
        this.screenCode = str;
    }

    public void setServerMode(int i) {
        this.serverMode = i;
    }

    public void setServerType(int i) {
        this.serverType = i;
    }

    public void setServiceInfo(ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }

    public void setShuffle(int i) {
        this.shuffle = i;
    }

    public void setSkip(int i) {
        this.skip = i;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setStartDramaId(String str) {
        this.startDramaId = str;
    }

    public void setStretch(int i) {
        this.stretch = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUseBdLedService(boolean z) {
        this.useBdLedService = z;
    }

    public void setUseCustomizedService(boolean z) {
        this.useCustomizedService = z;
    }

    public void setVideoSrc(int i) {
        this.videoSrc = i;
    }

    public void setStartPosition(long j, int i) {
        this.startPosition = j;
        this.tag = i;
    }
}
