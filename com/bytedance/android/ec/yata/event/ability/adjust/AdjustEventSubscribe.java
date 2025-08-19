package com.bytedance.android.ec.yata.event.ability.adjust;

import X.C0E62;
import X.C0E66;
import X.C363730E7s;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataAdjustPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.event.ability.adjust.adjust.AdjustProtocolHandler;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;

/* loaded from: classes53.dex */
public final class AdjustEventSubscribe extends AbsASyncHandleFunction {
    public final IYaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public AdjustEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        YataAdjustPerfMonitor yataAdjustPerfMonitor = new YataAdjustPerfMonitor(c0e62.LJJ());
        yataAdjustPerfMonitor.updateEventInfo(c0e62);
        AbsPerfMonitor.recodeStart$default(yataAdjustPerfMonitor, YataPerfNode.LIZLLL, 0L, 2, null);
        AbsPerfMonitor.recodeStart$default(yataAdjustPerfMonitor, YataPerfNode.LJ, 0L, 2, null);
        new AdjustProtocolHandler(this.LIZ).LIZ(c0e62, new ALambdaS87S0400000_7(this, yataAdjustPerfMonitor, c0e62, function1, 0), new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 39));
    }
}
