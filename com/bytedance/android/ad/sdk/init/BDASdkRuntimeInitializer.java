package com.bytedance.android.ad.sdk.init;

import X.InterfaceC1541820q7F;
import X.InterfaceC1561020qcD;
import X.InterfaceC1561750qdO;
import X.InterfaceC19567611aJ;
import X.InterfaceC21360518bo;
import X.InterfaceC21387418g9;
import X.InterfaceC21387918gE;
import X.InterfaceC21431518nG;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.api.IAdSDKMonitorDepend;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.api.forest.IAdForestDepend;
import com.bytedance.android.ad.sdk.api.location.IAdLocationDepend;
import com.bytedance.android.ad.sdk.api.miniapp.IAdMiniAppDepend;
import com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.android.ad.sdk.api.router.IAdRouterDepend;
import com.bytedance.android.ad.sdk.api.test.IAdLocalTestDepend;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.api.user.IAdTeenModeDepend;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class BDASdkRuntimeInitializer {
    public static final BDASdkRuntimeInitializer INSTANCE = new BDASdkRuntimeInitializer();
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public final AtomicBoolean getInitialized() {
        return LIZ;
    }

    public final synchronized void init(BDASdkRuntimeInitConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            return;
        }
        LIZ(config);
        InterfaceC1561750qdO interfaceC1561750qdO = (InterfaceC1561750qdO) BDASdkServiceManager.Companion.getService(InterfaceC1561750qdO.class, null);
        if (interfaceC1561750qdO != null) {
            interfaceC1561750qdO.LIZ();
        }
        atomicBoolean.set(true);
    }

    public static void LIZ(BDASdkRuntimeInitConfig bDASdkRuntimeInitConfig) {
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        companion.registerService(InterfaceC1561750qdO.class, bDASdkRuntimeInitConfig.LIZIZ);
        companion.registerService(IAppContextDepend.class, bDASdkRuntimeInitConfig.LIZ);
        companion.registerService(IAdNetworkDepend.class, bDASdkRuntimeInitConfig.LIZJ);
        companion.registerService(IAdImageDepend.class, bDASdkRuntimeInitConfig.LIZLLL);
        companion.registerService(IAdEventDepend.class, bDASdkRuntimeInitConfig.LJ);
        companion.registerService(IAdTrackerDepend.class, bDASdkRuntimeInitConfig.LJFF);
        companion.registerService(IALogDepend.class, bDASdkRuntimeInitConfig.LJI);
        companion.registerService(InterfaceC21360518bo.class, bDASdkRuntimeInitConfig.LJIJI);
        companion.registerService(IAdSDKMonitorDepend.class, bDASdkRuntimeInitConfig.LJII);
        companion.registerService(InterfaceC21387918gE.class, bDASdkRuntimeInitConfig.LJIIIIZZ);
        companion.registerService(InterfaceC19567611aJ.class, bDASdkRuntimeInitConfig.LJIIIZ);
        companion.registerService(InterfaceC21431518nG.class, bDASdkRuntimeInitConfig.LJIIJ);
        companion.registerService(IAppLogDepend.class, bDASdkRuntimeInitConfig.LJIIJJI);
        companion.registerService(InterfaceC1561020qcD.class, bDASdkRuntimeInitConfig.LJIIL);
        companion.registerService(IAdForestDepend.class, bDASdkRuntimeInitConfig.LJIILIIL);
        companion.registerService(IAdLocationDepend.class, bDASdkRuntimeInitConfig.LJIILJJIL);
        companion.registerService(IAdPermissionDepend.class, bDASdkRuntimeInitConfig.LJIILL);
        companion.registerService(IAdThreadExecutorDepend.class, bDASdkRuntimeInitConfig.LJIILLIIL);
        companion.registerService(IAdWebViewDepend.class, bDASdkRuntimeInitConfig.LJIIZILJ);
        companion.registerService(InterfaceC1541820q7F.class, bDASdkRuntimeInitConfig.LJIJ);
        companion.registerService(InterfaceC21387418g9.class, bDASdkRuntimeInitConfig.LJIJJ);
        IAdRouterDepend iAdRouterDepend = bDASdkRuntimeInitConfig.LJIJJLI;
        if (iAdRouterDepend != null) {
            companion.registerService(IAdRouterDepend.class, iAdRouterDepend);
        }
        IAdUserDepend iAdUserDepend = bDASdkRuntimeInitConfig.LJIL;
        if (iAdUserDepend != null) {
            companion.registerService(IAdUserDepend.class, iAdUserDepend);
        }
        IAdHostMonitorDepend iAdHostMonitorDepend = bDASdkRuntimeInitConfig.LJJ;
        if (iAdHostMonitorDepend != null) {
            companion.registerService(IAdHostMonitorDepend.class, iAdHostMonitorDepend);
        }
        IAdHostUIDepend iAdHostUIDepend = bDASdkRuntimeInitConfig.LJJI;
        if (iAdHostUIDepend != null) {
            companion.registerService(IAdHostUIDepend.class, iAdHostUIDepend);
        }
        IAdMiniAppDepend iAdMiniAppDepend = bDASdkRuntimeInitConfig.LJJIFFI;
        if (iAdMiniAppDepend != null) {
            companion.registerService(IAdMiniAppDepend.class, iAdMiniAppDepend);
        }
        IAdLocalTestDepend iAdLocalTestDepend = bDASdkRuntimeInitConfig.LJJII;
        if (iAdLocalTestDepend != null) {
            companion.registerService(IAdLocalTestDepend.class, iAdLocalTestDepend);
        }
        IAdTeenModeDepend iAdTeenModeDepend = bDASdkRuntimeInitConfig.LJJIII;
        if (iAdTeenModeDepend != null) {
            companion.registerService(IAdTeenModeDepend.class, iAdTeenModeDepend);
        }
    }
}
