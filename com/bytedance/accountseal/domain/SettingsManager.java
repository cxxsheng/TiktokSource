package com.bytedance.accountseal.domain;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.AccountSealConfig;
import com.bytedance.accountseal.domain.RegionType;
import com.bytedance.accountseal.domain.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SettingsManager {
    public final AccountSealConfig LIZ;

    public SettingsManager(AccountSealConfig accountSealConfig) {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SettingsManager_<init>_mainHandler");
        this.LIZ = accountSealConfig;
        Object value = accountSealConfig.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-innerLooper>(...)");
        TransmitHandler transmitHandler = new TransmitHandler((Looper) value);
        QmiHandler.setName2(transmitHandler, "SettingsManager_<init>_workHandler");
        transmitHandler.post(new Runnable() { // from class: X.0WC3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final SettingsManager settingsManager = this.a;
                settingsManager.getClass();
                C825650WKi.LIZ.LJIIIZ(settingsManager.LIZ.LJIIJJI, new C0WNF() { // from class: X.0WCT
                    @Override // X.C0WNF
                    public final void LIZJ() {
                        settingsManager.LIZ.getClass();
                    }

                    @Override // X.C0WNF
                    public final String getAppId() {
                        return settingsManager.LIZ.LIZ;
                    }

                    @Override // X.C0WNF
                    public final String getAppName() {
                        return settingsManager.LIZ.LJII;
                    }

                    @Override // X.C0WNF
                    public final String getAppVersion() {
                        return settingsManager.LIZ.LJFF;
                    }

                    @Override // X.C0WNF
                    public final String getAppVersionCode() {
                        return settingsManager.LIZ.LJI;
                    }

                    @Override // X.C0WNF
                    public final String getDeviceId() {
                        return settingsManager.LIZ.LIZJ;
                    }

                    @Override // X.C0WNF
                    public final String getInstallId() {
                        return settingsManager.LIZ.LIZLLL;
                    }

                    @Override // X.C0WNF
                    public final String getSDKVersion() {
                        return settingsManager.LIZ.LJIIL;
                    }

                    @Override // X.C0WNF
                    public final C0HQO LIZ() {
                        settingsManager.LIZ.getClass();
                        return new C0HO0();
                    }

                    @Override // X.C0WNF
                    public final String LIZLLL() {
                        settingsManager.LIZ.getClass();
                        return null;
                    }

                    @Override // X.C0WNF
                    public final String getChannel() {
                        settingsManager.LIZ.getClass();
                        return null;
                    }

                    @Override // X.C0WNF
                    public final Looper LIZIZ() {
                        Object value2 = settingsManager.LIZ.LJIIJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "<get-innerLooper>(...)");
                        return (Looper) value2;
                    }

                    @Override // X.C0WNF
                    public final String getRegion() {
                        RegionType regionType = settingsManager.LIZ.LJ;
                        if (regionType != null) {
                            return regionType.getRegion();
                        }
                        return RegionType.REGION_CN.getRegion();
                    }
                });
            }
        });
    }
}
