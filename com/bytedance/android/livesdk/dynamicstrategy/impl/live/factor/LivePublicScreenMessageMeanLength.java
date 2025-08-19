package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1594360rTz;
import X.C1674706aM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1702406ep;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LivePublicScreenMessageMeanLength extends AbstractC1620380s9x<Float> {
    public final InterfaceC1702406ep<InterfaceC1585630rFu> b;
    public Disposable c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_message_show_length_avg";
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
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406ep = this.b;
        if (interfaceC1702406ep != null) {
            interfaceC1702406ep.LIZ(new ALambdaS916S0100000_32(this, 261));
        }
    }

    @Override // X.AbstractC1620380s9x
    public final Float LIZ() {
        float f;
        InterfaceC1585630rFu value;
        InterfaceC1162204Zt<? extends C1594360rTz> interfaceC1162204ZtS3;
        C1594360rTz value2;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406ep = this.b;
        if (interfaceC1702406ep != null && (value = interfaceC1702406ep.getValue()) != null && (interfaceC1162204ZtS3 = value.S3()) != null && (value2 = interfaceC1162204ZtS3.getValue()) != null && value2.LIZIZ > 0) {
            f = value2.LJFF;
        } else {
            f = 0.0f;
        }
        return Float.valueOf(f);
    }

    public LivePublicScreenMessageMeanLength(DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1702406epQf = interfaceC1583400rCJLIZ.Qf();
        } else {
            interfaceC1702406epQf = null;
        }
        this.b = interfaceC1702406epQf;
    }
}
