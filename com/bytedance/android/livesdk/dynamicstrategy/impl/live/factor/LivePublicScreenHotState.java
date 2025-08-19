package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1674706aM;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1702406ep;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LivePublicScreenHotState extends AbstractC1620380s9x<Integer> {
    public final InterfaceC1702406ep<InterfaceC1585630rFu> b;
    public Disposable c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_room_hot_status";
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
            interfaceC1702406ep.LIZ(new ALambdaS903S0100000_19(this, 41));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    @Override // X.AbstractC1620380s9x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LIZ() {
        /*
            r3 = this;
            X.06ep<X.0rFu> r0 = r3.b
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            X.0rFu r0 = (X.InterfaceC1585630rFu) r0
            if (r0 == 0) goto L2e
            X.04Zt r0 = r0.IL0()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState r0 = (com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState) r0
            if (r0 == 0) goto L2e
            int[] r1 = X.C0UJ0.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r2 = 2
            r0 = 1
            if (r1 == r0) goto L29
            if (r1 != r2) goto L2e
            r2 = 1
        L29:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L2e:
            r2 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor.LivePublicScreenHotState.LIZ():java.lang.Object");
    }

    public LivePublicScreenHotState(DataCenter dataCenter) {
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
