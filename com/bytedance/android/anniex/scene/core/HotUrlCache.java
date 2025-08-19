package com.bytedance.android.anniex.scene.core;

import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import kotlin.Lazy;

/* loaded from: classes12.dex */
public final class HotUrlCache {
    public final int LIZ;
    public final HotUrlCache$map$1 LIZIZ;

    public HotUrlCache() {
        Lazy lazy = SwitchCenter.LIZ;
        this.LIZ = ((Number) SwitchCenter.LJIIJJI.getValue()).intValue();
        this.LIZIZ = new HotUrlCache$map$1(this);
    }
}
