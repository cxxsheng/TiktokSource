package com.byted.cast.mediacommon;

import com.byted.cast.mediacommon.MediaSetting;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes30.dex */
public class VideoProfile implements Cloneable {

    @SerializedName("resize")
    public boolean mNeedResize;

    @SerializedName("startCert")
    public Object mStartCert;

    @SerializedName("stopCert")
    public Object mStopCert;

    @SerializedName("MediaCodecFormat")
    public Map<String, Integer> mediaFormatConfig;

    @SerializedName("enableModifyFps")
    public boolean modifyFps;

    @SerializedName("VirtualDisplayWidth")
    public int mVirtualDisplayWidth = 1920;

    @SerializedName("VirtualDisplayHeight")
    public int mVirtualDisplayHeight = 1080;

    @SerializedName("width")
    public int mWidth = 1920;

    @SerializedName("height")
    public int mHeight = 1080;

    @SerializedName("dpi")
    public int mDpi = 480;

    @SerializedName("codecId")
    public MediaSetting.VCODEC_ID mCodecId = MediaSetting.VCODEC_ID.H264;

    @SerializedName("bitrateMode")
    public MediaSetting.BITRATE_MODE mBitrateMode = MediaSetting.BITRATE_MODE.BITRATE_MODE_ABR;

    @SerializedName("sourceType")
    public MediaSetting.VIDEO_SOURCE_TYPE mSourceType = MediaSetting.VIDEO_SOURCE_TYPE.SCREEN;

    @SerializedName("bitrate")
    public int mBitrate = 16000;

    @SerializedName("maxBitrate")
    public int mMaxBitrate = 19200;

    @SerializedName("mFps")
    public int mFps = 30;

    @SerializedName("mVirtualDisplayFlag")
    public int mVirtualDisplayFlag = 16;

    @SerializedName("mVirtualDisplayName")
    public String mVirtualDisplayName = "VirtualDisplay-Recorder";

    @SerializedName("interval")
    public int I_FRAME_INTERVAL = 3;

    @SerializedName("camera")
    public int cameraInfo = 1;

    @SerializedName("fixedResolution")
    public boolean mIsFixedResolution = true;

    @SerializedName("sccType")
    public SCC_TYPE mSccType = SCC_TYPE.NONE;

    @SerializedName("isEnabled")
    public boolean mIsEnabled = true;

    @SerializedName("enableSetMaxFps")
    public boolean setMaxFps = true;

    @SerializedName("enableOpenGL")
    public boolean enableOpenGL = true;

    @SerializedName("enableQTISetting")
    public boolean enableQTISetting = true;

    @SerializedName("encode")
    public ENCODE_TYPE encodeType = ENCODE_TYPE.HW;

    @SerializedName("projectMode")
    public PROJECTION_MODE mProjectionMode = PROJECTION_MODE.PHONE_MIRROR;
    public AVSYNC_TYPE mAVSyncType = AVSYNC_TYPE.SYNC_LOW_LATENCY;
    public MediaSetting.STREAM_TYPE mStreamType = MediaSetting.STREAM_TYPE.STREAM_ES;

    public enum AVSYNC_TYPE {
        SYNC_LOW_LATENCY,
        SYNC_NORMAL
    }

    public enum ENCODE_TYPE {
        SF,
        HW
    }

    public enum PROJECTION_MODE {
        TNT_DESKTOP,
        PHONE_MIRROR
    }

    public enum SCC_TYPE {
        NONE,
        COMPATIBLE,
        FULL_FEATURE
    }

    public AVSYNC_TYPE getAVSyncType() {
        return this.mAVSyncType;
    }

    public int getBitrate() {
        return this.mBitrate;
    }

    public MediaSetting.BITRATE_MODE getBitrateMode() {
        return this.mBitrateMode;
    }

    public int getCameraInfo() {
        return this.cameraInfo;
    }

    public MediaSetting.VCODEC_ID getCodecId() {
        return this.mCodecId;
    }

    public int getDpi() {
        return this.mDpi;
    }

    public ENCODE_TYPE getEncodeType() {
        return this.encodeType;
    }

    public int getFps() {
        return this.mFps;
    }

    public int getFrameInterval() {
        return this.I_FRAME_INTERVAL;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getMaxBitrate() {
        return this.mMaxBitrate;
    }

    public Map<String, Integer> getMediaFormat() {
        return this.mediaFormatConfig;
    }

    public PROJECTION_MODE getProjectionMode() {
        return this.mProjectionMode;
    }

    public SCC_TYPE getSccType() {
        return this.mSccType;
    }

    public MediaSetting.VIDEO_SOURCE_TYPE getSourceType() {
        return this.mSourceType;
    }

    public MediaSetting.STREAM_TYPE getStreamType() {
        return this.mStreamType;
    }

    public int getVirtualDisplayFlag() {
        return this.mVirtualDisplayFlag;
    }

    public int getVirtualDisplayHeight() {
        return this.mVirtualDisplayHeight;
    }

    public String getVirtualDisplayName() {
        return this.mVirtualDisplayName;
    }

    public int getVirtualDisplayWidth() {
        return this.mVirtualDisplayWidth;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isEnableModifyFps() {
        return this.modifyFps;
    }

    public boolean isEnableQTISetting() {
        return this.enableQTISetting;
    }

    public boolean isEnableSetMaxFps() {
        return this.setMaxFps;
    }

    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isFixedResolution() {
        return this.mIsFixedResolution;
    }

    public boolean isNeedResize() {
        return this.mNeedResize;
    }

    public boolean isOpenGlEnable() {
        return this.enableOpenGL;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VideoProfile m234clone() {
        try {
            return (VideoProfile) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return GsonProtectorUtils.toJson(new Gson(), this);
    }

    public void enableModifyFps(boolean z) {
        this.modifyFps = z;
    }

    public void enableOpenGL(boolean z) {
        this.enableOpenGL = z;
    }

    public void enableQTISetting(boolean z) {
        this.enableQTISetting = z;
    }

    public void enableSetMaxFps(boolean z) {
        this.setMaxFps = z;
    }

    public void setAVSyncType(AVSYNC_TYPE avsync_type) {
        this.mAVSyncType = avsync_type;
    }

    public void setCameraInfo(int i) {
        this.cameraInfo = i;
    }

    public VideoProfile setCodecId(MediaSetting.VCODEC_ID vcodec_id) {
        this.mCodecId = vcodec_id;
        return this;
    }

    public VideoProfile setDpi(int i) {
        this.mDpi = i;
        return this;
    }

    public VideoProfile setEnabled(boolean z) {
        this.mIsEnabled = z;
        return this;
    }

    public void setEncodeType(ENCODE_TYPE encode_type) {
        this.encodeType = encode_type;
    }

    public VideoProfile setFixedResolution(boolean z) {
        this.mIsFixedResolution = z;
        return this;
    }

    public void setFps(int i) {
        this.mFps = i;
    }

    public void setFrameInterval(int i) {
        this.I_FRAME_INTERVAL = i;
    }

    public void setNeedResize(boolean z) {
        this.mNeedResize = z;
    }

    public void setProjectionMode(PROJECTION_MODE projection_mode) {
        this.mProjectionMode = projection_mode;
    }

    public VideoProfile setSccType(SCC_TYPE scc_type) {
        this.mSccType = scc_type;
        return this;
    }

    public void setSourceType(MediaSetting.VIDEO_SOURCE_TYPE video_source_type) {
        this.mSourceType = video_source_type;
    }

    public void setVirtualDisplayFlag(int i) {
        this.mVirtualDisplayFlag = i;
    }

    public void setVirtualDisplayName(String str) {
        this.mVirtualDisplayName = str;
    }

    public boolean setMediaFormat(Map<String, Integer> map) {
        this.mediaFormatConfig = map;
        if (map != null && map.containsKey("bitrate-mode")) {
            int iIntValue = map.get("bitrate-mode").intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    this.mBitrateMode = MediaSetting.BITRATE_MODE.BITRATE_MODE_ABR;
                } else {
                    this.mBitrateMode = MediaSetting.BITRATE_MODE.BITRATE_MODE_CBR;
                    return true;
                }
            } else {
                this.mBitrateMode = MediaSetting.BITRATE_MODE.BITRATE_MODE_VBR;
                return true;
            }
        }
        return true;
    }

    public VideoProfile setBitrate(int i, int i2) {
        this.mBitrate = i;
        this.mMaxBitrate = i2;
        return this;
    }

    public VideoProfile setResolution(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        return this;
    }

    public void setVirtualDisplayWH(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mVirtualDisplayWidth = i;
            this.mVirtualDisplayHeight = i2;
        }
    }
}
