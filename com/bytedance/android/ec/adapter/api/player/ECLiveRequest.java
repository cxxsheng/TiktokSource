package com.bytedance.android.ec.adapter.api.player;

import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ECLiveRequest {
    public boolean blur;
    public float blurStrength;
    public final String enterLiveSource;
    public final String enterType;
    public final boolean inBackground;
    public boolean mute;
    public final boolean openSei;
    public boolean preview;
    public String resolution;
    public final String streamData;
    public final ECLiveMode streamType;

    public final boolean getBlur() {
        return this.blur;
    }

    public final float getBlurStrength() {
        return this.blurStrength;
    }

    public final String getEnterLiveSource() {
        return this.enterLiveSource;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final boolean getInBackground() {
        return this.inBackground;
    }

    public final boolean getMute() {
        return this.mute;
    }

    public final boolean getOpenSei() {
        return this.openSei;
    }

    public final boolean getPreview() {
        return this.preview;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final ECLiveMode getStreamType() {
        return this.streamType;
    }

    /* loaded from: classes7.dex */
    public static final class Builder {
        public boolean blur;
        public boolean inBackground;
        public boolean mute;
        public boolean preview;
        public String streamData = "";
        public String resolution = "";
        public ECLiveMode streamType = ECLiveMode.VIDEO;
        public String enterLiveSource = "";
        public String enterType = "";
        public boolean openSei = true;
        public float blurStrength = 16.0f;

        public final ECLiveRequest build() {
            return new ECLiveRequest(this.streamData, this.resolution, this.streamType, this.enterLiveSource, this.enterType, this.preview, this.openSei, this.inBackground, this.mute, this.blur, this.blurStrength);
        }

        public final Builder blur(boolean z) {
            this.blur = z;
            return this;
        }

        public final Builder blurStrength(float f) {
            this.blurStrength = f;
            return this;
        }

        public final Builder inBackground(boolean z) {
            this.inBackground = z;
            return this;
        }

        public final Builder mute(boolean z) {
            this.mute = z;
            return this;
        }

        public final Builder openSei(boolean z) {
            this.openSei = z;
            return this;
        }

        public final Builder preview(boolean z) {
            this.preview = z;
            return this;
        }

        public final Builder enterLiveSource(String enterLiveSource) {
            Intrinsics.checkNotNullParameter(enterLiveSource, "enterLiveSource");
            this.enterLiveSource = enterLiveSource;
            return this;
        }

        public final Builder enterType(String enterType) {
            Intrinsics.checkNotNullParameter(enterType, "enterType");
            this.enterType = enterType;
            return this;
        }

        public final Builder resolution(String resolution) {
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            this.resolution = resolution;
            return this;
        }

        public final Builder streamData(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.streamData = data;
            return this;
        }

        public final Builder streamType(ECLiveMode streamType) {
            Intrinsics.checkNotNullParameter(streamType, "streamType");
            this.streamType = streamType;
            return this;
        }
    }

    public final void setBlur(boolean z) {
        this.blur = z;
    }

    public final void setBlurStrength(float f) {
        this.blurStrength = f;
    }

    public final void setMute(boolean z) {
        this.mute = z;
    }

    public final void setPreview(boolean z) {
        this.preview = z;
    }

    public final void setResolution(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resolution = str;
    }

    public ECLiveRequest(String str, String str2, ECLiveMode eCLiveMode, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f) {
        this.streamData = str;
        this.resolution = str2;
        this.streamType = eCLiveMode;
        this.enterLiveSource = str3;
        this.enterType = str4;
        this.preview = z;
        this.openSei = z2;
        this.inBackground = z3;
        this.mute = z4;
        this.blur = z5;
        this.blurStrength = f;
    }
}
