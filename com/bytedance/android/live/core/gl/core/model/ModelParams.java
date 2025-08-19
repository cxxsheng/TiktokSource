package com.bytedance.android.live.core.gl.core.model;

import com.bytedance.android.live.core.gl.core.shader.Shaders;
import com.bytedance.android.live.core.gl.primitive.Transform;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ModelParams {
    public final String LIZ = "";
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public final boolean LIZLLL = true;
    public final int LJ = 4;
    public final Transform LJFF = new Transform();

    public final Transform getTransform() {
        return this.LJFF;
    }

    public final void setShader(Shaders shader) {
        Intrinsics.checkNotNullParameter(shader, "shader");
        this.LIZJ = shader.ordinal();
    }
}
