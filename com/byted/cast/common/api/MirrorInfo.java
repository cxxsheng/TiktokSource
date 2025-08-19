package com.byted.cast.common.api;

import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class MirrorInfo {
    public int cameraId;
    public int captureAudioWay;
    public int codecId;
    public boolean customAudioEnable;
    public boolean enableAudioMix;
    public boolean enableEncodeSizeToScreen;
    public boolean isAutoBitrate;
    public String screenCode;
    public int serverMode;
    public int serverType;
    public ServiceInfo serviceInfo;
    public int videoSrc;
    public int resolutionLevel = -1;
    public int bitRateLevel = -1;
    public boolean audioEnable = true;
    public int audioSrc = 1;
    public int fps = 30;
    public String virtualDisplayName = "";
    public int virtualDisplayFlag = -1;
    public int virtualDisplayWidth = -1;
    public int virtualDisplayHeight = -1;
    public boolean enableSetMaxFps = true;
    public int videoTransportType = -1;
    public int encodeWidth = -1;
    public int encodeHeight = -1;
    public String httpServerRoot = "";
    public int bitrate = -1;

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

    public int getCaptureAudioWay() {
        return this.captureAudioWay;
    }

    public int getCodecId() {
        return this.codecId;
    }

    public int getEncodeHeight() {
        return this.encodeHeight;
    }

    public int getEncodeWidth() {
        return this.encodeWidth;
    }

    public int getFps() {
        return this.fps;
    }

    public String getHttpServerRoot() {
        return this.httpServerRoot;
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

    public int getVideoSrc() {
        return this.videoSrc;
    }

    public int getVideoTransportType() {
        return this.videoTransportType;
    }

    public int getVirtualDisplayFlag() {
        return this.virtualDisplayFlag;
    }

    public int getVirtualDisplayHeight() {
        return this.virtualDisplayHeight;
    }

    public String getVirtualDisplayName() {
        return this.virtualDisplayName;
    }

    public int getVirtualDisplayWidth() {
        return this.virtualDisplayWidth;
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

    public boolean isEnableAudioMix() {
        return this.enableAudioMix;
    }

    public boolean isEnableSetMaxFps() {
        return this.enableSetMaxFps;
    }

    public boolean isEncodeSizeToScreen() {
        return this.enableEncodeSizeToScreen;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerInfo{, serviceInfo=");
        sb.append(this.serviceInfo);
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
        sb.append(", virtualDisplayName=");
        sb.append(this.virtualDisplayName);
        sb.append(", virtualDisplayFlag=");
        sb.append(this.virtualDisplayFlag);
        sb.append(", virtualDisplayWidth=");
        sb.append(this.virtualDisplayWidth);
        sb.append(", virtualDisplayHeight=");
        sb.append(this.virtualDisplayHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void enableAudioMix(boolean z) {
        this.enableAudioMix = z;
    }

    public void enableEncodeSizeToScreen(boolean z) {
        this.enableEncodeSizeToScreen = z;
    }

    public void enableSetMaxFps(boolean z) {
        this.enableSetMaxFps = z;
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

    public void setCaptureAudioWay(int i) {
        this.captureAudioWay = i;
    }

    public void setCodecId(int i) {
        this.codecId = i;
    }

    public void setCustomAudioEnable(boolean z) {
        this.customAudioEnable = z;
    }

    public void setEncodeHeight(int i) {
        this.encodeHeight = i;
    }

    public void setEncodeWidth(int i) {
        this.encodeWidth = i;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHttpServerRoot(String str) {
        this.httpServerRoot = str;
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

    public void setVideoSrc(int i) {
        this.videoSrc = i;
    }

    public void setVideoTransportType(int i) {
        this.videoTransportType = i;
    }

    public void setVirtualDisplayFlag(int i) {
        this.virtualDisplayFlag = i;
    }

    public void setVirtualDisplayHeight(int i) {
        this.virtualDisplayHeight = i;
    }

    public void setVirtualDisplayName(String str) {
        this.virtualDisplayName = str;
    }

    public void setVirtualDisplayWidth(int i) {
        this.virtualDisplayWidth = i;
    }
}
