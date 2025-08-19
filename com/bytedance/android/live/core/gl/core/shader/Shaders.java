package com.bytedance.android.live.core.gl.core.shader;

import X.AbstractC1895480zJf;
import X.C1895390zJW;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import com.bytedance.android.live.core.gl.primitive.Transform;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public abstract class Shaders {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Shaders[] $VALUES;
    public static final Shaders DEFAULT_TEXTURE_SHADER;

    public Shaders() {
        throw null;
    }

    public static EnumEntries<Shaders> getEntries() {
        return $ENTRIES;
    }

    public abstract AbstractC1895480zJf createShader();

    public static Shaders[] values() {
        return (Shaders[]) $VALUES.clone();
    }

    static {
        Shaders shaders = new Shaders("DEFAULT_TEXTURE_SHADER", 0) { // from class: com.bytedance.android.live.core.gl.core.shader.Shaders.DEFAULT_TEXTURE_SHADER
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0zJW] */
            @Override // com.bytedance.android.live.core.gl.core.shader.Shaders
            public C1895390zJW createShader() {
                return new AbstractC1895480zJf() { // from class: X.0zJW
                    @Override // X.AbstractC1895480zJf
                    public final void LIZJ() {
                        this.LIZIZ = new String[]{"a_Position", "a_TexCoordinate"};
                        this.LIZJ = "uniform mat4 u_MVPMatrix; \nattribute vec4 a_Position; \nattribute vec2 a_TexCoordinate; \nvarying vec2 v_TexCoordinate; \nvoid main() { \n   v_TexCoordinate = a_TexCoordinate; \n   gl_Position = u_MVPMatrix * a_Position; \n}";
                        this.LIZLLL = "precision mediump float; \nuniform sampler2D u_Texture; \nvarying vec2 v_TexCoordinate; \nvoid main() { \n   gl_FragColor = texture2D(u_Texture, v_TexCoordinate);\n}";
                    }

                    @Override // X.AbstractC1895480zJf
                    public final void LJ() {
                        this.LJIIIZ = GLES20.glGetUniformLocation(this.LJ, "u_MVPMatrix");
                        GLES20.glGetUniformLocation(this.LJ, "u_Texture");
                        this.LJII = GLES20.glGetAttribLocation(this.LJ, "a_Position");
                        this.LJIIIIZZ = GLES20.glGetAttribLocation(this.LJ, "a_TexCoordinate");
                    }

                    @Override // X.AbstractC1895480zJf
                    public final void LIZLLL(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams) {
                        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
                        Intrinsics.checkNotNullParameter(modelParams, "modelParams");
                        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
                        float[] fArr = this.LJIIJ;
                        float[] fArr2 = sceneParams.LIZ.LIZJ;
                        Transform transform = modelParams.getTransform();
                        C1895370zJU c1895370zJU = transform.LIZ;
                        if (c1895370zJU.LIZLLL) {
                            c1895370zJU.LIZLLL = false;
                        } else {
                            C1895370zJU c1895370zJU2 = transform.LIZIZ;
                            if (c1895370zJU2.LIZLLL) {
                                c1895370zJU2.LIZLLL = false;
                            } else {
                                C1895370zJU c1895370zJU3 = transform.LIZJ;
                                if (c1895370zJU3.LIZLLL) {
                                    c1895370zJU3.LIZLLL = false;
                                }
                                Matrix.multiplyMM(fArr, 0, fArr2, 0, transform.LJ, 0);
                                float[] fArr3 = this.LJIIJ;
                                Matrix.multiplyMM(fArr3, 0, sceneParams.LIZ.LIZIZ, 0, fArr3, 0);
                                GLES20.glUniformMatrix4fv(this.LJIIIZ, 1, false, this.LJIIJ, 0);
                            }
                        }
                        c1895370zJU.LIZLLL = false;
                        transform.LIZIZ.LIZLLL = false;
                        transform.LIZJ.LIZLLL = false;
                        Matrix.setIdentityM(transform.LJ, 0);
                        float[] fArr4 = transform.LJ;
                        C1895370zJU c1895370zJU4 = transform.LIZ;
                        Matrix.translateM(fArr4, 0, c1895370zJU4.LIZ, c1895370zJU4.LIZIZ, c1895370zJU4.LIZJ);
                        switch (C1895360zJT.LIZIZ[transform.LIZLLL.ordinal()]) {
                            case 1:
                                transform.LIZ();
                                transform.LIZIZ();
                                transform.LIZJ();
                                break;
                            case 2:
                                transform.LIZ();
                                transform.LIZJ();
                                transform.LIZIZ();
                                break;
                            case 3:
                                transform.LIZIZ();
                                transform.LIZ();
                                transform.LIZJ();
                                break;
                            case 4:
                                transform.LIZIZ();
                                transform.LIZJ();
                                transform.LIZ();
                                break;
                            case 5:
                                transform.LIZJ();
                                transform.LIZ();
                                transform.LIZIZ();
                                break;
                            case 6:
                                transform.LIZJ();
                                transform.LIZIZ();
                                transform.LIZ();
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        float[] fArr5 = transform.LJ;
                        C1895370zJU c1895370zJU5 = transform.LIZJ;
                        Matrix.scaleM(fArr5, 0, c1895370zJU5.LIZ, c1895370zJU5.LIZIZ, c1895370zJU5.LIZJ);
                        Matrix.multiplyMM(fArr, 0, fArr2, 0, transform.LJ, 0);
                        float[] fArr32 = this.LJIIJ;
                        Matrix.multiplyMM(fArr32, 0, sceneParams.LIZ.LIZIZ, 0, fArr32, 0);
                        GLES20.glUniformMatrix4fv(this.LJIIIZ, 1, false, this.LJIIJ, 0);
                    }
                };
            }
        };
        DEFAULT_TEXTURE_SHADER = shaders;
        Shaders[] shadersArr = {shaders};
        $VALUES = shadersArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shadersArr);
    }

    public static Shaders valueOf(String str) {
        return (Shaders) Enum.valueOf(Shaders.class, str);
    }

    public Shaders(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
