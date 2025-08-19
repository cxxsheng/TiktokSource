package com.bytedance.android.live.core.gl.core;

import X.C1895420zJZ;
import com.bytedance.android.live.core.gl.core.texture.TextureManager;

/* loaded from: classes32.dex */
public final class Managers {
    public final TextureManager LIZ;
    public final C1895420zJZ LIZIZ;

    public Managers() {
        this(0);
    }

    public final TextureManager getTextureManager() {
        return this.LIZ;
    }

    public Managers(int i) {
        TextureManager textureManager = new TextureManager();
        C1895420zJZ c1895420zJZ = new C1895420zJZ();
        this.LIZ = textureManager;
        this.LIZIZ = c1895420zJZ;
    }
}
