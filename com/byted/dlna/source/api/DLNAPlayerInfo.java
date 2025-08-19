package com.byted.dlna.source.api;

import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.MediaAssetBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class DLNAPlayerInfo {
    public String aesIV;
    public String aesKey;
    public int audioTrack;
    public DanmakuBean danmaku;
    public DLNAServiceInfo device;
    public MediaAssetBean dlnaMediaAssetBean;
    public List<DramaBean> dramaBeans;
    public String extra;
    public boolean fakePlay;
    public int featureConfig;
    public String header;
    public int inheritConfig;
    public boolean isRedirectUrl;
    public String localPath;
    public int loopMode;
    public boolean mute;
    public int shuffle;
    public int skip;
    public float speed;
    public String startDramaId;
    public long startPosition;
    public int stretch;
    public int type;
    public String url;
    public boolean useBdLedService;
    public boolean useCustomizedService;

    public String getAesIV() {
        return this.aesIV;
    }

    public String getAesKey() {
        return this.aesKey;
    }

    public int getAudioTrack() {
        return this.audioTrack;
    }

    public DanmakuBean getDanmaku() {
        return this.danmaku;
    }

    public DLNAServiceInfo getDevice() {
        return this.device;
    }

    public MediaAssetBean getDlnaMediaAssetBean() {
        return this.dlnaMediaAssetBean;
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

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean getUseCustomizedService() {
        return this.useCustomizedService;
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

    public Map<String, String> getPlayerInfoMap() {
        HashMap map = new HashMap();
        map.put("cast_url", this.url);
        map.put("dlna_localPath", this.localPath);
        map.put("dlna_type", String.valueOf(this.type));
        map.put("dlna_start_position", String.valueOf(this.startPosition));
        return map;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DLNAPlayerInfo{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", localPath='");
        sb.append(this.localPath);
        sb.append('\'');
        sb.append(", device=");
        sb.append(this.device);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", loopMode=");
        sb.append(this.loopMode);
        sb.append(", speed='");
        sb.append(this.speed);
        sb.append('\'');
        sb.append(", DLNAMediaAssetBean=");
        sb.append(this.dlnaMediaAssetBean);
        sb.append(", aesKey=");
        sb.append(this.aesKey);
        sb.append(", aesIV=");
        sb.append(this.aesIV);
        sb.append(", bullet=");
        sb.append(this.danmaku);
        sb.append(", header=");
        sb.append(this.header);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", useCustomizedService=");
        sb.append(this.useCustomizedService);
        sb.append(", isRedirectUrl=");
        sb.append(this.isRedirectUrl);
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

    public void setAudioTrack(int i) {
        this.audioTrack = i;
    }

    public void setDanmaku(DanmakuBean danmakuBean) {
        this.danmaku = danmakuBean;
    }

    public void setDevice(DLNAServiceInfo dLNAServiceInfo) {
        this.device = dLNAServiceInfo;
    }

    public void setDlnaMediaAssetBean(MediaAssetBean mediaAssetBean) {
        this.dlnaMediaAssetBean = mediaAssetBean;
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

    public void setMute(boolean z) {
        this.mute = z;
    }

    public void setRedirectUrl(boolean z) {
        this.isRedirectUrl = z;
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

    public void setStartPosition(long j) {
        this.startPosition = j;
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
}
