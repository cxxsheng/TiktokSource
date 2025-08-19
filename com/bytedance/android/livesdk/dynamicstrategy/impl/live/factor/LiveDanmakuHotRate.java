package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1674706aM;
import X.C961520b1H;
import X.InterfaceC1162204Zt;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1599400rc7;
import X.InterfaceC1702406ep;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveDanmakuHotRate extends AbstractC1620380s9x<Float> {
    public final InterfaceC1702406ep<InterfaceC1599400rc7> b;
    public Disposable c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_danmaku_hot_rate";
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406ep = this.b;
        if (interfaceC1702406ep != null) {
            interfaceC1702406ep.LIZ(new ALambdaS916S0100000_32(this, 253));
        }
    }

    @Override // X.AbstractC1620380s9x
    public final Float LIZ() {
        float f;
        InterfaceC1599400rc7 value;
        InterfaceC1162204Zt<C961520b1H> interfaceC1162204ZtS3;
        C961520b1H value2;
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406ep = this.b;
        if (interfaceC1702406ep != null && (value = interfaceC1702406ep.getValue()) != null && (interfaceC1162204ZtS3 = value.S3()) != null && (value2 = interfaceC1162204ZtS3.getValue()) != null && value2.LIZ > 0) {
            f = value2.LIZIZ;
        } else {
            f = 0.0f;
        }
        return Float.valueOf(f);
    }

    public LiveDanmakuHotRate(DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1702406epU00 = interfaceC1583400rCJLIZ.U00();
        } else {
            interfaceC1702406epU00 = null;
        }
        this.b = interfaceC1702406epU00;
    }
}
