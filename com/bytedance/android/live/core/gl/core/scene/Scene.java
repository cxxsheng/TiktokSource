package com.bytedance.android.live.core.gl.core.scene;

import X.C1895370zJU;
import android.opengl.Matrix;
import com.bytedance.android.live.core.gl.camera.BaseCamera;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.model.IModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class Scene {
    public final SceneParams LIZ;
    public final ArrayList<IModel> LIZIZ;
    public RendererParams LIZJ;
    public final Map<String, List<Integer>> LIZLLL;

    public final RendererParams getRendererParams() {
        return this.LIZJ;
    }

    public final Map<String, List<Integer>> getTextureMap() {
        return this.LIZLLL;
    }

    public Scene() {
        this(new SceneParams(0));
    }

    public final void clear() {
        synchronized (this.LIZIZ) {
            this.LIZIZ.clear();
        }
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    public void LIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        this.LIZJ = rendererParams;
    }

    public Scene(SceneParams sceneParams) {
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        this.LIZ = sceneParams;
        this.LIZIZ = new ArrayList<>();
        this.LIZLLL = new LinkedHashMap();
    }

    public final void addChild(IModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (this.LIZIZ) {
            this.LIZIZ.add(model);
        }
    }

    public final void removeChild(IModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (this.LIZIZ) {
            this.LIZIZ.remove(model);
        }
    }

    public void LIZIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        BaseCamera baseCamera = this.LIZ.LIZ;
        Matrix.setIdentityM(baseCamera.LIZJ, 0);
        float[] fArr = baseCamera.LIZJ;
        C1895370zJU c1895370zJU = baseCamera.LIZLLL;
        float f = c1895370zJU.LIZ;
        float f2 = c1895370zJU.LIZIZ;
        float f3 = c1895370zJU.LIZJ;
        C1895370zJU c1895370zJU2 = baseCamera.LJ;
        float f4 = c1895370zJU2.LIZ;
        float f5 = c1895370zJU2.LIZIZ;
        float f6 = c1895370zJU2.LIZJ;
        C1895370zJU c1895370zJU3 = baseCamera.LJFF;
        Matrix.setLookAtM(fArr, 0, f, f2, f3, f4, f5, f6, c1895370zJU3.LIZ, c1895370zJU3.LIZIZ, c1895370zJU3.LIZJ);
        synchronized (this.LIZIZ) {
            int size = this.LIZIZ.size();
            for (int i = 0; i < size; i++) {
                this.LIZIZ.get(i).LIZ(rendererParams, this.LIZ);
            }
        }
    }

    public void LIZJ(RendererParams rendererParams, int i, int i2) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        BaseCamera baseCamera = this.LIZ.LIZ;
        int[] iArr = baseCamera.LIZ;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = i;
        iArr[3] = i2;
        baseCamera.LIZ();
    }
}
