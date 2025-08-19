package com.bytedance.android.live.core.gl.model;

import X.AbstractC1895480zJf;
import X.C1895420zJZ;
import X.C1895450zJc;
import X.C1895470zJe;
import X.C1895490zJg;
import android.opengl.GLES20;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.animation.IAnimation;
import com.bytedance.android.live.core.gl.core.model.IModel;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import com.bytedance.android.live.core.gl.core.texture.ITexture;
import com.bytedance.android.live.core.gl.core.texture.TextureManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class Model implements IModel {
    public final C1895450zJc LIZ;
    public final ModelParams LIZIZ;
    public IAnimation LIZJ;

    public ModelParams getModelParams() {
        return this.LIZIZ;
    }

    public Model() {
        C1895450zJc c1895450zJc = new C1895450zJc();
        ModelParams modelParams = new ModelParams();
        this.LIZ = c1895450zJc;
        this.LIZIZ = modelParams;
    }

    public final void setAnimation(IAnimation iAnimation) {
        this.LIZJ = iAnimation;
    }

    @Override // com.bytedance.android.live.core.gl.core.model.IModel
    public final void LIZIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        this.LIZ.LIZJ(rendererParams);
    }

    @Override // com.bytedance.android.live.core.gl.core.model.IModel
    public final void LIZ(RendererParams rendererParams, SceneParams sceneParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        C1895450zJc c1895450zJc = this.LIZ;
        ModelParams modelParams = getModelParams();
        c1895450zJc.getClass();
        Intrinsics.checkNotNullParameter(modelParams, "modelParams");
        if (!modelParams.LIZLLL) {
            C1895450zJc.LJ();
        } else {
            GLES20.glEnable(2884);
            GLES20.glDisable(2929);
            GLES20.glEnable(3042);
            Pair<Integer, Integer> pair = rendererParams.LIZLLL;
            GLES20.glBlendFunc(pair.getFirst().intValue(), pair.getSecond().intValue());
            C1895420zJZ c1895420zJZ = rendererParams.getManagers().LIZIZ;
            int i = modelParams.LIZJ;
            c1895420zJZ.getClass();
            if (!c1895420zJZ.LIZ.containsKey(Integer.valueOf(i))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Shader ");
                sb.append(i);
                sb.append(" not found");
                String message = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message, "message");
            }
            AbstractC1895480zJf abstractC1895480zJf = c1895420zJZ.LIZ.get(Integer.valueOf(i));
            if (abstractC1895480zJf != null) {
                abstractC1895480zJf.LIZ(rendererParams);
                GLES20.glUseProgram(abstractC1895480zJf.LJ);
                abstractC1895480zJf.LJ();
            }
        }
        IAnimation iAnimation = this.LIZJ;
        if (iAnimation != null) {
            iAnimation.LIZ(rendererParams, getModelParams(), sceneParams);
        }
        C1895450zJc c1895450zJc2 = this.LIZ;
        ModelParams modelParams2 = getModelParams();
        c1895450zJc2.getClass();
        Intrinsics.checkNotNullParameter(modelParams2, "modelParams");
        if (!modelParams2.LIZLLL) {
            C1895450zJc.LJ();
            return;
        }
        if (rendererParams.LJI) {
            if (c1895450zJc2.LJFF != rendererParams.LIZJ) {
                c1895450zJc2.LIZJ(rendererParams);
            }
            AbstractC1895480zJf abstractC1895480zJf2 = rendererParams.getManagers().LIZIZ.LIZ.get(Integer.valueOf(modelParams2.LIZJ));
            if (abstractC1895480zJf2 != null) {
                abstractC1895480zJf2.LIZLLL(rendererParams, modelParams2, sceneParams);
                C1895470zJe c1895470zJe = c1895450zJc2.LIZ;
                if (c1895470zJe != null) {
                    GLES20.glBindBuffer(c1895470zJe.LIZ, c1895470zJe.LJFF);
                    GLES20.glVertexAttribPointer(abstractC1895480zJf2.LJII, 3, 5126, false, 0, 0);
                    GLES20.glEnableVertexAttribArray(abstractC1895480zJf2.LJII);
                    if (abstractC1895480zJf2.LJIIIIZZ > 0) {
                        C1895470zJe c1895470zJe2 = c1895450zJc2.LIZJ;
                        if (c1895470zJe2 != null) {
                            GLES20.glBindBuffer(c1895470zJe2.LIZ, c1895470zJe2.LJFF);
                            GLES20.glVertexAttribPointer(abstractC1895480zJf2.LJIIIIZZ, 2, 5126, false, 0, 0);
                            GLES20.glEnableVertexAttribArray(abstractC1895480zJf2.LJIIIIZZ);
                            TextureManager textureManager = rendererParams.getManagers().getTextureManager();
                            int i2 = modelParams2.LIZIZ;
                            textureManager.getClass();
                            ITexture iTexture = textureManager.LIZIZ.get(Integer.valueOf(i2));
                            if (iTexture != null) {
                                textureManager.LIZ = i2;
                                iTexture.LIZ(rendererParams);
                            }
                        } else {
                            throw new RuntimeException("Texture coord  buffer is null");
                        }
                    } else {
                        rendererParams.getManagers().getTextureManager().LIZ();
                    }
                    C1895490zJg c1895490zJg = c1895450zJc2.LJ;
                    if (c1895490zJg != null) {
                        GLES20.glBindBuffer(c1895490zJg.LIZ, c1895490zJg.LJFF);
                        GLES20.glDrawElements(modelParams2.LJ, c1895490zJg.LJI, 5123, 0);
                        C1895450zJc.LJ();
                        return;
                    }
                    throw new RuntimeException("Index buffer is null");
                }
                throw new RuntimeException("Vertex buffer is null");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Shader ");
            sb2.append(modelParams2.LIZJ);
            sb2.append(" for ");
            sb2.append(modelParams2.LIZ);
            sb2.append(" not found");
            throw new RuntimeException(StringBuilderCache.release(sb2));
        }
        AbstractC1895480zJf abstractC1895480zJf3 = rendererParams.getManagers().LIZIZ.LIZ.get(Integer.valueOf(modelParams2.LIZJ));
        if (abstractC1895480zJf3 != null) {
            abstractC1895480zJf3.LIZLLL(rendererParams, modelParams2, sceneParams);
            C1895470zJe c1895470zJe3 = c1895450zJc2.LIZ;
            if (c1895470zJe3 != null) {
                FloatBuffer floatBuffer = c1895470zJe3.LIZLLL;
                if (floatBuffer != null) {
                    floatBuffer.position(0);
                }
                GLES20.glEnableVertexAttribArray(abstractC1895480zJf3.LJII);
                GLES20.glVertexAttribPointer(abstractC1895480zJf3.LJII, 3, 5126, false, c1895470zJe3.LIZJ * 3, (Buffer) c1895470zJe3.LIZLLL);
                if (abstractC1895480zJf3.LJIIIIZZ > 0) {
                    C1895470zJe c1895470zJe4 = c1895450zJc2.LIZJ;
                    if (c1895470zJe4 != null) {
                        FloatBuffer floatBuffer2 = c1895470zJe4.LIZLLL;
                        if (floatBuffer2 != null) {
                            floatBuffer2.position(0);
                        }
                        GLES20.glEnableVertexAttribArray(abstractC1895480zJf3.LJIIIIZZ);
                        GLES20.glVertexAttribPointer(abstractC1895480zJf3.LJIIIIZZ, 2, 5126, false, c1895470zJe4.LIZJ * 2, (Buffer) c1895470zJe4.LIZLLL);
                        TextureManager textureManager2 = rendererParams.getManagers().getTextureManager();
                        int i3 = modelParams2.LIZIZ;
                        textureManager2.getClass();
                        ITexture iTexture2 = textureManager2.LIZIZ.get(Integer.valueOf(i3));
                        if (iTexture2 != null) {
                            textureManager2.LIZ = i3;
                            iTexture2.LIZ(rendererParams);
                        }
                    } else {
                        throw new RuntimeException("Texture coord buffer is null");
                    }
                } else {
                    rendererParams.getManagers().getTextureManager().LIZ();
                }
                C1895490zJg c1895490zJg2 = c1895450zJc2.LJ;
                if (c1895490zJg2 != null) {
                    ShortBuffer shortBuffer = c1895490zJg2.LIZLLL;
                    if (shortBuffer != null) {
                        shortBuffer.position(0);
                    }
                    GLES20.glDrawElements(modelParams2.LJ, c1895490zJg2.LJI, 5123, c1895490zJg2.LIZLLL);
                    C1895450zJc.LJ();
                    return;
                }
                throw new RuntimeException("Index buffer is null");
            }
            throw new RuntimeException("Vertex buffer is null");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Shader ");
        sb3.append(modelParams2.LIZJ);
        sb3.append(" for ");
        sb3.append(modelParams2.LIZ);
        sb3.append(" not found");
        throw new RuntimeException(StringBuilderCache.release(sb3));
    }
}
