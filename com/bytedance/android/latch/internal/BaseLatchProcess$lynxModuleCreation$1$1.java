package com.bytedance.android.latch.internal;

import X.C1516680pSh;
import X.InterfaceC1527470pk6;
import com.bytedance.android.latch.internal.jsb.module.LynxLatchModule;
import com.lynx.jsbridge.LynxModule;

/* loaded from: classes26.dex */
public final class BaseLatchProcess$lynxModuleCreation$1$1 implements InterfaceC1527470pk6 {
    public final /* synthetic */ BaseLatchProcess LIZ;

    @Override // X.InterfaceC1527470pk6
    public final String getName() {
        return "latch";
    }

    @Override // X.InterfaceC1527470pk6
    public final Class<? extends LynxModule> LIZ() {
        return LynxLatchModule.class;
    }

    @Override // X.InterfaceC1527470pk6
    public final Object getParams() {
        BaseLatchProcess baseLatchProcess = this.LIZ;
        return new C1516680pSh(baseLatchProcess.l, baseLatchProcess.g, new BaseLatchProcess$lynxModuleCreation$1$1$params$1(this.LIZ));
    }

    public BaseLatchProcess$lynxModuleCreation$1$1(BaseLatchProcess baseLatchProcess) {
        this.LIZ = baseLatchProcess;
    }
}
