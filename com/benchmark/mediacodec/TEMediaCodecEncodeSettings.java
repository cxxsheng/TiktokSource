package com.benchmark.mediacodec;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class TEMediaCodecEncodeSettings {
    public int mBitRate;
    public int mBitRateMode;
    public int mChangeFPSIndex;
    public int mColorRange;
    public int mColorStandard;
    public int mColorTransfer;
    public int mEncodeProfile;
    public int mFrameRate;
    public int mHeight;
    public int mIFrameInternal;
    public int mInputColorFormat;
    public String mMimeType;
    public boolean mOffBFrame;
    public int mWidth;

    public int getBitRate() {
        return this.mBitRate;
    }

    public int getBitRateMode() {
        return this.mBitRateMode;
    }

    public int getChangeFPSIndex() {
        return this.mChangeFPSIndex;
    }

    public int getColorRange() {
        return this.mColorRange;
    }

    public int getColorStandard() {
        return this.mColorStandard;
    }

    public int getColorTransfer() {
        return this.mColorTransfer;
    }

    public int getEncodeProfile() {
        return this.mEncodeProfile;
    }

    public int getFrameRate() {
        return this.mFrameRate;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getIFrameInternal() {
        return this.mIFrameInternal;
    }

    public int getInputColorFormat() {
        return this.mInputColorFormat;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isOffBFrame() {
        return this.mOffBFrame;
    }

    public boolean useSurfaceInput() {
        if (this.mInputColorFormat == 2130708361) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mimeType: ");
        sb.append(this.mMimeType);
        sb.append(", mInputColorFormat: ");
        sb.append(this.mInputColorFormat);
        sb.append(", mFrameRate");
        sb.append(this.mFrameRate);
        sb.append(", mIFrameInternal: ");
        sb.append(this.mIFrameInternal);
        sb.append(", mBitRate: ");
        sb.append(this.mBitRate);
        sb.append(", mBitRateMode: ");
        sb.append(this.mBitRateMode);
        sb.append(", mEncodeProfile: ");
        sb.append(this.mEncodeProfile);
        sb.append(", width: ");
        sb.append(this.mWidth);
        sb.append(", height: ");
        sb.append(this.mHeight);
        sb.append(",colorRange: ");
        sb.append(this.mColorRange);
        sb.append(", colorStandard: ");
        sb.append(this.mColorStandard);
        sb.append(", colorTransfer: ");
        sb.append(this.mColorTransfer);
        return StringBuilderCache.release(sb);
    }
}
