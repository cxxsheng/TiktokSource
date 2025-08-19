package com.bytedance.android.live.core.gl.core.animation;

import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AnimationList implements IAnimation {
    public final ArrayList<IAnimation> LIZ = new ArrayList<>();
    public boolean LIZIZ;
    public Function0<Unit> LIZJ;

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean isFinished() {
        return this.LIZIZ;
    }

    public final void onStop(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZJ = cb;
    }

    public final void addAnimation(IAnimation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.LIZ.add(animation);
        this.LIZIZ = false;
    }

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean LIZ(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        Intrinsics.checkNotNullParameter(modelParams, "modelParams");
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        Iterator<IAnimation> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = true;
        while (it.hasNext()) {
            IAnimation next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IAnimation iAnimation = next;
            iAnimation.LIZ(rendererParams, modelParams, sceneParams);
            if (!iAnimation.isFinished()) {
                z = false;
            }
        }
        this.LIZIZ = z;
        if (z && (function0 = this.LIZJ) != null) {
            function0.invoke();
        }
        return this.LIZIZ;
    }
}
