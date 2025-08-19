package com.byted.cast.mediacommon;

import com.byted.cast.common.config.Config;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class MediaSetting {
    public boolean mEnableOrientationEventListener;
    public boolean mIsExternalAudioSource;
    public boolean mIsExternalScreenSource;
    public STREAM_TYPE mStreamType = STREAM_TYPE.STREAM_ES;
    public boolean mEnableAudioFocus = true;
    public VideoProfile mVideoProfile = new VideoProfile();
    public AudioProfile mAudioProfile = new AudioProfile();
    public Config mConfig = new Config();

    /* loaded from: classes43.dex */
    public enum ACODEC_ID {
        AUTO,
        ISACFIX,
        ILBC,
        OPUS,
        G729FEC2,
        G729FEC1,
        OPUSFEC1,
        OPUSFEC2,
        OPUS_8K,
        AAC
    }

    public enum BITRATE_MODE {
        BITRATE_MODE_ABR,
        BITRATE_MODE_VBR,
        BITRATE_MODE_CBR
    }

    public enum CAPTURE_TYPE {
        NATIVE,
        JAVA
    }

    public enum FILL_TYPE {
        SCALE,
        PADDING
    }

    public enum PROJECTION_MODE {
        TNT_DESKTOP,
        PHONE_MIRROR
    }

    public enum STREAM_TYPE {
        STREAM_ES,
        STREAM_RAW
    }

    /* loaded from: classes43.dex */
    public enum VCODEC_ID {
        AUTO,
        H264,
        H265,
        LOSSLESS
    }

    public enum VIDEO_SOURCE_TYPE {
        SCREEN,
        CAMERA,
        EXTERNAL_SURFACE
    }

    /* loaded from: classes50.dex */
    public enum VideoFormat {
        VIDEO_FORMAT_NV12,
        VIDEO_FORMAT_NV21,
        VIDEO_FORMAT_I420,
        VIDEO_FORMAT_YUYV422,
        VIDEO_FORMAT_YVYU422,
        VIDEO_FORMAT_YUV422P,
        VIDEO_FORMAT_RGB565,
        VIDEO_FORMAT_RGB24,
        VIDEO_FORMAT_BGR24,
        VIDEO_FORMAT_ARGB,
        VIDEO_FORMAT_RGBA,
        VIDEO_FORMAT_ABGR,
        VIDEO_FORMAT_BGRA,
        VIDEO_FORMAT_ES_H264,
        VIDEO_FORMAT_ES_H265
    }

    public boolean enableOrientationEventListener() {
        return this.mEnableOrientationEventListener;
    }

    public AudioProfile getAudioProfile() {
        return this.mAudioProfile;
    }

    public Config getConfig() {
        return this.mConfig;
    }

    public VideoProfile getVideoProfile() {
        return this.mVideoProfile;
    }

    public boolean isEnableAudioFocus() {
        return this.mEnableAudioFocus;
    }

    public boolean isExternalAudioSource() {
        return this.mIsExternalAudioSource;
    }

    public boolean isExternalScreenSource() {
        return this.mIsExternalScreenSource;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mVideoProfile.toString());
        sb.append("\n");
        sb.append(this.mAudioProfile.toString());
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public void enableAudioFocus(boolean z) {
        this.mEnableAudioFocus = z;
    }

    public void setConfig(Config config) {
        this.mConfig = config;
    }

    public void setEnableOrientationEventListener(boolean z) {
        this.mEnableOrientationEventListener = z;
    }

    public MediaSetting(boolean z, boolean z2) {
        this.mIsExternalScreenSource = z;
        this.mIsExternalAudioSource = z2;
    }
}
