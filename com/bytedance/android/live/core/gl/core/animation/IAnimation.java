package com.bytedance.android.live.core.gl.core.animation;

import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;

/* loaded from: classes32.dex */
public interface IAnimation {
    boolean LIZ(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams);

    boolean isFinished();
}
