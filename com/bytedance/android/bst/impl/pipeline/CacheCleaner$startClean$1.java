package com.bytedance.android.bst.impl.pipeline;

import X.C2304671F2w;
import X.C2304681F2x;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class CacheCleaner$startClean$1 extends C2304671F2w {
    public final /* synthetic */ C2304681F2x LIZ;

    public CacheCleaner$startClean$1(C2304681F2x c2304681F2x) {
        this.LIZ = c2304681F2x;
    }

    @Override // X.C2304671F2w
    public final void LIZ(Pipeline pipeline) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fixBstMemLeakSwitch: ");
        sb.append(SettingsManager.LIZJ.LJI());
        ExtKt.bstLog("CacheCleaner", StringBuilderCache.release(sb));
        pipeline.LIZ(new CacheCleaner$startClean$1$onPipelineCreate$1(this, longRef, pipeline));
    }
}
