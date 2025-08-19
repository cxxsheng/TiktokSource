package com.byted.cast.sdk;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.sdk.RTCSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes30.dex */
public class RTCVideoProfile implements Cloneable {

    @SerializedName("setCaptureType")
    public int mCaptureType;

    @SerializedName("castContext")
    public ContextManager.CastContext mCastContext;

    @SerializedName("fixedResolution")
    public boolean mIsFixedResolution;

    @SerializedName("ltr")
    public boolean mIsLtrEnabled;

    @SerializedName("logger")
    public CastLogger mLogger;

    @SerializedName("cameraFacingId")
    public CAMERA_FACING_ID mCameraFacingId = CAMERA_FACING_ID.CAMERA_FACING_FRONT;

    @SerializedName("cameraPreviewMode")
    public CAMERA_PREVIEW_MODE mCameraPreviewMode = CAMERA_PREVIEW_MODE.FULL;

    @SerializedName("codecId")
    public RTCSetting.VCODEC_ID mCodecId = RTCSetting.VCODEC_ID.H265;

    @SerializedName("bitrateMode")
    public RTCSetting.BITRATE_MODE mBitrateMode = RTCSetting.BITRATE_MODE.BITRATE_MODE_VBR;

    @SerializedName("bitrate")
    public int mBitrate = 350;

    @SerializedName("maxBitrate")
    public int mMaxBitrate = 600;

    @SerializedName("cameraPreviewWidth")
    public int mCameraPreviewWidth = 848;

    @SerializedName("cameraPreviewHeight")
    public int mCameraPreviewHeight = 480;

    @SerializedName("cameraPreviewFps")
    public int mCameraPreviewFps = 20;

    @SerializedName("autoPublish")
    public boolean mIsAutoPublish = true;

    @SerializedName("isEnabled")
    public boolean mIsEnabled = true;

    @SerializedName("layers")
    public int mLayers = 1;

    @SerializedName("codecWidth")
    public int mCodecWidth = OpenOptimizeTakePhotoMaxH.OPTION_H;

    @SerializedName("codecHeight")
    public int mCodecHeight = OpenOptimizeTakePhotoMaxW.OPTION_W;

    public enum CAMERA_FACING_ID {
        CAMERA_FACING_BACK,
        CAMERA_FACING_FRONT
    }

    public enum CAMERA_PREVIEW_MODE {
        FIT,
        FULL
    }

    public int getBitrate() {
        return this.mBitrate;
    }

    public RTCSetting.BITRATE_MODE getBitrateMode() {
        return this.mBitrateMode;
    }

    public CAMERA_FACING_ID getCameraId() {
        return this.mCameraFacingId;
    }

    public int getCameraPreviewFps() {
        return this.mCameraPreviewFps;
    }

    public int getCameraPreviewHeight() {
        return this.mCameraPreviewHeight;
    }

    public CAMERA_PREVIEW_MODE getCameraPreviewMode() {
        return this.mCameraPreviewMode;
    }

    public int getCameraPreviewWidth() {
        return this.mCameraPreviewWidth;
    }

    public int getCaptureType() {
        return this.mCaptureType;
    }

    public int getCodecHeight() {
        return this.mCodecHeight;
    }

    public RTCSetting.VCODEC_ID getCodecId() {
        return this.mCodecId;
    }

    public int getCodecWidth() {
        return this.mCodecWidth;
    }

    public int getLayers() {
        return this.mLayers;
    }

    public int getMaxBitrate() {
        return this.mMaxBitrate;
    }

    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isFixedResolution() {
        return this.mIsFixedResolution;
    }

    public boolean isLtrEnabled() {
        return this.mIsLtrEnabled;
    }

    public boolean isSimulcastEnabled() {
        if (this.mLayers > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public RTCVideoProfile m245clone() {
        try {
            return (RTCVideoProfile) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isAutoPublish() {
        if (this.mIsEnabled && this.mIsAutoPublish) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCVideoProfile{mCameraFacingId=");
        sb.append(this.mCameraFacingId);
        sb.append(", mCameraPreviewMode=");
        sb.append(this.mCameraPreviewMode);
        sb.append(", mCodecId=");
        sb.append(this.mCodecId);
        sb.append(", mBitrateMode=");
        sb.append(this.mBitrateMode);
        sb.append(", mBitrate=");
        sb.append(this.mBitrate);
        sb.append(", mMaxBitrate=");
        sb.append(this.mMaxBitrate);
        sb.append(", mCameraPreviewWidth=");
        sb.append(this.mCameraPreviewWidth);
        sb.append(", mCameraPreviewHeight=");
        sb.append(this.mCameraPreviewHeight);
        sb.append(", mCameraPreviewFps=");
        sb.append(this.mCameraPreviewFps);
        sb.append(", mIsFixedResolution=");
        sb.append(this.mIsFixedResolution);
        sb.append(", mIsLtrEnabled=");
        sb.append(this.mIsLtrEnabled);
        sb.append(", mIsAutoPublish=");
        sb.append(this.mIsAutoPublish);
        sb.append(", mIsEnabled=");
        sb.append(this.mIsEnabled);
        sb.append(", mLayers=");
        sb.append(this.mLayers);
        sb.append(", mCodecWidth=");
        sb.append(this.mCodecWidth);
        sb.append(", mCodecHeight=");
        sb.append(this.mCodecHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RTCVideoProfile setBitrateMode(RTCSetting.BITRATE_MODE bitrate_mode) {
        this.mBitrateMode = bitrate_mode;
        return this;
    }

    public RTCVideoProfile setCameraId(CAMERA_FACING_ID camera_facing_id) {
        this.mCameraFacingId = camera_facing_id;
        return this;
    }

    public RTCVideoProfile setCameraPreviewFps(int i) {
        this.mCameraPreviewFps = i;
        return this;
    }

    public RTCVideoProfile setCameraPreviewMode(CAMERA_PREVIEW_MODE camera_preview_mode) {
        this.mCameraPreviewMode = camera_preview_mode;
        return this;
    }

    public void setCaptureType(int i) {
        this.mCaptureType = i;
    }

    public RTCVideoProfile setCodecId(RTCSetting.VCODEC_ID vcodec_id) {
        this.mCodecId = vcodec_id;
        return this;
    }

    public RTCVideoProfile setFixedResolution(boolean z) {
        this.mIsFixedResolution = z;
        return this;
    }

    public RTCVideoProfile setIsAutoPublish(boolean z) {
        this.mIsAutoPublish = z;
        return this;
    }

    public RTCVideoProfile setIsLtrEnabled(boolean z) {
        this.mIsLtrEnabled = z;
        return this;
    }

    public RTCVideoProfile setEnabled(boolean z) {
        this.mIsEnabled = z;
        if (!z) {
            this.mIsAutoPublish = false;
        }
        return this;
    }

    public RTCVideoProfile setIsSimulcastEnabled(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        this.mLayers = i;
        return this;
    }

    public RTCVideoProfile(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    public RTCVideoProfile setBitrate(int i, int i2) {
        this.mBitrate = i;
        this.mMaxBitrate = i2;
        return this;
    }

    public RTCVideoProfile setCameraPreviewSize(int i, int i2) {
        this.mCameraPreviewWidth = i;
        this.mCameraPreviewHeight = i2;
        return this;
    }

    public void setCodecSize(int i, int i2) {
        this.mCodecWidth = i;
        this.mCodecHeight = i2;
    }
}
