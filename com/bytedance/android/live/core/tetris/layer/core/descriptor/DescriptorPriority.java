package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import com.bytedance.android.live.core.tetris.layer.LayerContext;

/* loaded from: classes34.dex */
public interface DescriptorPriority<T extends LayerContext> {
    double anchorPriority(T t2);

    double audienceLandscapePriority(T t2);

    double audiencePortraitPriority(T t2);
}
