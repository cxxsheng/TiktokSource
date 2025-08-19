package com.bytedance.android.live.core.gl.core.texture;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class TextureManager {
    public int LIZ = -1;
    public final HashMap<Integer, ITexture> LIZIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZJ = new HashMap<>();
    public int LIZLLL;

    public final void LIZ() {
        int i = this.LIZ;
        if (i != -1) {
            ITexture iTexture = this.LIZIZ.get(Integer.valueOf(i));
            if (iTexture != null) {
                iTexture.unbind();
            }
            this.LIZ = -1;
        }
    }

    public final int add(ITexture texture) {
        Intrinsics.checkNotNullParameter(texture, "texture");
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        this.LIZIZ.put(Integer.valueOf(i), texture);
        if (texture.getName().length() > 0) {
            this.LIZJ.put(texture.getName(), Integer.valueOf(i));
        }
        return i;
    }
}
