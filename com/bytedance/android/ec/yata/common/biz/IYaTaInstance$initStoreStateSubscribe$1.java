package com.bytedance.android.ec.yata.common.biz;

import X.InterfaceC363570E7c;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IYaTaInstance$initStoreStateSubscribe$1 implements InterfaceC363570E7c {
    public final /* synthetic */ IYaTaInstance LIZ;

    public IYaTaInstance$initStoreStateSubscribe$1(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // X.InterfaceC363570E7c
    public final void LIZ(YataStoreData yataStoreData) {
        String scene$yata_store_release;
        IYaTaInstance iYaTaInstance = this.LIZ;
        if (iYaTaInstance.LJI) {
            return;
        }
        iYaTaInstance.LJIIL = true;
        final ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, yataStoreData, 12);
        if (this.LIZ.LJIILJJIL.LJIILIIL) {
            if (!Intrinsics.areEqual(yataStoreData.LIZJ, Strategy.Adjust.INSTANCE)) {
                aLambdaS532S0200000_7.invoke();
                return;
            } else {
                this.LIZ.LJIILIIL().post(new Runnable() { // from class: X.0E79
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS532S0200000_7.invoke();
                    }
                });
                return;
            }
        }
        AbsPerfMonitor absPerfMonitor = yataStoreData.LJI;
        if (absPerfMonitor != null) {
            scene$yata_store_release = absPerfMonitor.getScene$yata_store_release();
        } else {
            scene$yata_store_release = null;
        }
        if (Intrinsics.areEqual(scene$yata_store_release, "biz_first_enter")) {
            aLambdaS532S0200000_7.invoke();
        } else {
            this.LIZ.LJIILIIL().post(new Runnable() { // from class: X.0E7A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS532S0200000_7.invoke();
                }
            });
        }
    }
}
