package com.bytedance.android.ad.rewarded.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LynxTemplateLoadData {
    public final AdLynxContainerType LIZ;
    public final AdLynxRenderMode LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public LynxTemplateLoadData(AdLynxContainerType containerType, String containerIdSuffix, AdLynxRenderMode renderMode, int i) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(containerIdSuffix, "containerIdSuffix");
        Intrinsics.checkNotNullParameter(renderMode, "renderMode");
        this.LIZ = containerType;
        this.LIZIZ = renderMode;
        this.LIZJ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(containerType.getDesc());
        sb.append('_');
        sb.append(containerIdSuffix);
        this.LIZLLL = StringBuilderCache.release(sb);
    }
}
