package com.byted.cast.sdk;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.sdk.RTCSetting;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes30.dex */
public class RTCScreenProfile implements Cloneable {

    @SerializedName("castContext")
    public ContextManager.CastContext mCastContext;

    @SerializedName("height")
    public int mHeight;

    @SerializedName("logger")
    public CastLogger mLogger;

    @SerializedName("width")
    public int mWidth;

    @SerializedName("MediaCodecFormat")
    public Map<String, Integer> mediaFormatConfig;

    @SerializedName("dpi")
    public int mDpi = 480;

    @SerializedName("codecId")
    public RTCSetting.VCODEC_ID mCodecId = RTCSetting.VCODEC_ID.H264;

    @SerializedName("bitrateMode")
    public RTCSetting.BITRATE_MODE mBitrateMode = RTCSetting.BITRATE_MODE.BITRATE_MODE_ABR;

    @SerializedName("bitrate")
    public int mBitrate = 16000;

    @SerializedName("maxBitrate")
    public int mMaxBitrate = 19200;

    @SerializedName("mFps")
    public int mFps = 60;

    @SerializedName("fixedResolution")
    public boolean mIsFixedResolution = true;

    @SerializedName("sccType")
    public SCC_TYPE mSccType = SCC_TYPE.NONE;

    @SerializedName("isEnabled")
    public boolean mIsEnabled = true;

    @SerializedName("projectMode")
    public PROJECTION_MODE mProjectionMode = PROJECTION_MODE.PHONE_MIRROR;

    @SerializedName("virtualDisplayFlag")
    public int virtualDisplayFlag = 1;

    @SerializedName("virtualDisplayName")
    public String virtualDisplayName = "";

    public enum PROJECTION_MODE {
        TNT_DESKTOP,
        PHONE_MIRROR
    }

    public enum SCC_TYPE {
        NONE,
        COMPATIBLE,
        FULL_FEATURE
    }

    public int getBitrate() {
        return this.mBitrate;
    }

    public RTCSetting.BITRATE_MODE getBitrateMode() {
        return this.mBitrateMode;
    }

    public RTCSetting.VCODEC_ID getCodecId() {
        return this.mCodecId;
    }

    public int getDpi() {
        return this.mDpi;
    }

    public int getFps() {
        return this.mFps;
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

    public int getVirtualDisplayFlag() {
        return this.virtualDisplayFlag;
    }

    public String getVirtualDisplayName() {
        return this.virtualDisplayName;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isFixedResolution() {
        return this.mIsFixedResolution;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RTCScreenProfile m244clone() {
        try {
            return (RTCScreenProfile) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return GsonProtectorUtils.toJson(new Gson(), this);
    }

    public RTCScreenProfile setCodecId(RTCSetting.VCODEC_ID vcodec_id) {
        this.mCodecId = vcodec_id;
        return this;
    }

    public RTCScreenProfile setDpi(int i) {
        this.mDpi = i;
        return this;
    }

    public RTCScreenProfile setEnabled(boolean z) {
        this.mIsEnabled = z;
        return this;
    }

    public RTCScreenProfile setFixedResolution(boolean z) {
        this.mIsFixedResolution = z;
        return this;
    }

    public void setProjectionMode(PROJECTION_MODE projection_mode) {
        this.mProjectionMode = projection_mode;
    }

    public RTCScreenProfile setSccType(SCC_TYPE scc_type) {
        this.mSccType = scc_type;
        return this;
    }

    public void setVirtualDisplayFlag(int i) {
        this.virtualDisplayFlag = i;
    }

    public void setVirtualDisplayName(String str) {
        this.virtualDisplayName = str;
    }

    public void setmFps(int i) {
        this.mFps = i;
    }

    public RTCScreenProfile(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    public boolean setMediaFormat(Map<String, Integer> map) {
        this.mediaFormatConfig = map;
        if (map != null && map.containsKey("bitrate-mode")) {
            int iIntValue = map.get("bitrate-mode").intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    this.mBitrateMode = RTCSetting.BITRATE_MODE.BITRATE_MODE_ABR;
                } else {
                    this.mBitrateMode = RTCSetting.BITRATE_MODE.BITRATE_MODE_CBR;
                    return true;
                }
            } else {
                this.mBitrateMode = RTCSetting.BITRATE_MODE.BITRATE_MODE_VBR;
                return true;
            }
        }
        return true;
    }

    public RTCScreenProfile setBitrate(int i, int i2) {
        this.mBitrate = i;
        this.mMaxBitrate = i2;
        return this;
    }

    public RTCScreenProfile setResolution(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        return this;
    }
}
