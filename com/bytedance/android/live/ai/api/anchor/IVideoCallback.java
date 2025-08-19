package com.bytedance.android.live.ai.api.anchor;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IVideoCallback {
    void onVideoFrameReceived(ByteBuffer byteBuffer, int i, int i2, long j);
}
