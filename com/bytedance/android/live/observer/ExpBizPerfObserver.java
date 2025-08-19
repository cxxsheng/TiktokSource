package com.bytedance.android.live.observer;

import X.C1620930sAq;
import X.C1620950sAs;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ExpBizPerfObserver {
    public final InterfaceC1611180rv7 LIZ;
    public final InterfaceC1620800sAd LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public C1620930sAq LJ;

    public final String LIZ() {
        return (String) this.LIZLLL.getValue();
    }

    public final void LIZJ() {
        this.LIZJ = false;
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL(LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getDesc());
        sb.append("回调了性能「正常」");
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        ExpOptLog expOptLog2 = ExpOptLog.LIZ;
        InterfaceC1611180rv7 scene = this.LIZ;
        expOptLog2.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        ExpOptLog.LIZJ.add(scene);
        Keva keva = C1620950sAs.LIZ;
        C1620950sAs.LIZLLL(this.LIZ);
        C1620950sAs.LJIIIZ.remove(this.LIZ.getKey());
        InterfaceC1620800sAd interfaceC1620800sAd = this.LIZIZ;
        if (interfaceC1620800sAd != null) {
            interfaceC1620800sAd.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1620930sAq r8) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.observer.ExpBizPerfObserver.LIZIZ(X.0sAq):void");
    }

    public ExpBizPerfObserver(InterfaceC1611180rv7 scene, InterfaceC1620800sAd interfaceC1620800sAd) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = interfaceC1620800sAd;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(11));
    }
}
