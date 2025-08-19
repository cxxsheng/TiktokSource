package com.bytedance.android.livehostapi.business.depend.xplay;

import java.nio.ByteBuffer;

/* loaded from: classes25.dex */
public interface IXplayAudioCallback extends IXplayInstanceCallback {
    void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3);
}
