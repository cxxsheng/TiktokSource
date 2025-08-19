package com.bytedance.android.bst.impl.pipeline;

import X.C1F2X;
import X.C2304681F2x;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.ext.ExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class CacheCleaner$startClean$1$onPipelineCreate$1 extends C1F2X {
    public final /* synthetic */ CacheCleaner$startClean$1 LIZ;
    public final /* synthetic */ Ref.LongRef LIZIZ;
    public final /* synthetic */ Pipeline LIZJ;

    @Override // X.C1F2X
    public final void LIZLLL() {
        if (SettingsManager.LIZJ.LJI() == 1) {
            if (Math.abs(System.currentTimeMillis() - this.LIZIZ.element) < 1000) {
                return;
            }
            this.LIZIZ.element = System.currentTimeMillis();
            C2304681F2x c2304681F2x = this.LIZ.LIZ;
            Pipeline pipeline = this.LIZJ;
            c2304681F2x.getClass();
            if (pipeline.LJIJ) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) pipeline.LJI, (Function1) AFLambdaS354S0000000_2.get$arr$(0));
                CollectionsKt__MutableCollectionsKt.removeAll((List) pipeline.LJFF, (Function1) AFLambdaS410S0000000_50.get$arr$(1));
                return;
            }
            return;
        }
        ExtKt.LJ(new ALambdaS881S0100000_50(this, 28));
    }

    public CacheCleaner$startClean$1$onPipelineCreate$1(CacheCleaner$startClean$1 cacheCleaner$startClean$1, Ref.LongRef longRef, Pipeline pipeline) {
        this.LIZ = cacheCleaner$startClean$1;
        this.LIZIZ = longRef;
        this.LIZJ = pipeline;
    }
}
