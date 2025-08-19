package com.bef.avatarsdk;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class CVAvatar {
    private native int nativeDestroy(long j);

    private native int nativeFaceBSInputUpdateOutput(long j, float[] fArr, int i, double d);

    private native int nativeFeedBsAamTensor(long j, long j2, float[] fArr, int i, int i2);

    private native long nativeGetInputSignalHandleOfVideoTalkingAvatar(long j, int i);

    private native int nativeSetBsAamIndex(long j, int i);

    private native Bitmap nativeSetOutputAlphaFrameBufferAsBitmap(long j);

    private native Bitmap nativeSetOutputFrameBufferAsBitmap(long j);

    private native Bitmap nativeSetOutputRGBFrameBufferAsBitmap(long j);

    private native int nativeSetVideoFrameIndex(long j, int i);

    private native int nativeUpdateCVAvatar(long j);
}
