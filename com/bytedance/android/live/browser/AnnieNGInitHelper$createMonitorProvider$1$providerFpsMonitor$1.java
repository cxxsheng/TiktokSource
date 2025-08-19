package com.bytedance.android.live.browser;

import X.C634650Oo8;
import X.InterfaceC1481650oYC;
import X.InterfaceC935650aLY;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.lynx.tasm.LynxView;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1 {
    public final Lazy LIZ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(250));
    public final /* synthetic */ InterfaceC1481650oYC LIZIZ;

    public AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1(InterfaceC1481650oYC interfaceC1481650oYC) {
        this.LIZIZ = interfaceC1481650oYC;
    }

    public final void LIZ(String str) {
        IPerformanceManager iPerformanceManager;
        if (C634650Oo8.LIZ.getValue().booleanValue() && (iPerformanceManager = (IPerformanceManager) this.LIZ.getValue()) != null) {
            iPerformanceManager.startMonitorFps(str);
        }
    }

    public final void LIZIZ(final LynxView lynxView, final String str, final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (C634650Oo8.LIZ.getValue().booleanValue()) {
            IPerformanceManager iPerformanceManager = (IPerformanceManager) this.LIZ.getValue();
            if (iPerformanceManager != null) {
                final InterfaceC1481650oYC interfaceC1481650oYC = this.LIZIZ;
                iPerformanceManager.stopMonitorFps(str, new InterfaceC935650aLY() { // from class: X.0nuK
                    @Override // X.InterfaceC935650aLY
                    public final void LIZ(int i, long j, long j2) {
                    }

                    @Override // X.InterfaceC935650aLY
                    public final void LIZIZ(double d, JSONObject jSONObject) {
                        LynxView lynxView2 = lynxView;
                        if (lynxView2 != null) {
                            InterfaceC1481650oYC interfaceC1481650oYC2 = interfaceC1481650oYC;
                            String str2 = path;
                            String str3 = str;
                            if (interfaceC1481650oYC2 != null) {
                                if (str3 == null) {
                                    str3 = "";
                                }
                                Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oo1
                                    {
                                        Boolean bool = Boolean.FALSE;
                                    }
                                }.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                interfaceC1481650oYC2.LJIJI(lynxView2, str2, str3, d, value.booleanValue());
                            }
                        }
                    }
                });
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) this.LIZ.getValue();
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.releaseFpsMonitor(str);
            }
        }
    }
}
