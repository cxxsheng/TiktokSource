package X;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.model.BtmSDKBuilder;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.android.btm.bridge.bullet.support.BulletBtmSchemaRegister;
import com.bytedance.android.btm.bridge.bullet.support.HybridViewClassManager;
import com.bytedance.android.btm.bridge.live.support.AnnieBtmSchemaRegister;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BtmSdkLazyInitOpt;
import com.ss.android.ugc.aweme.init.runnable.BtmBridgeDefaultConfigImpl;
import com.ss.android.ugc.aweme.init.runnable.BtmDefaultConfigImpl;
import com.ss.android.ugc.aweme.init.runnable.BtmDefaultConfigImpl.AnonymousClass1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2304021F0j implements Runnable {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (!a.compareAndSet(false, true)) {
            return;
        }
        if (!C332201An.LIZ) {
            BtmSetting.LIZLLL.LIZIZ().LJFF();
        }
        if (!((Boolean) BtmSdkLazyInitOpt.LIZIZ.getValue()).booleanValue()) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmSDKBuilder btmSDKBuilder = new BtmSDKBuilder();
            BtmDefaultConfigImpl btmDefaultConfigImpl = BtmDefaultConfigImpl.LIZ;
            btmSDKBuilder.setApp(btmDefaultConfigImpl.getApplication());
            btmSDKBuilder.setAppIds(btmDefaultConfigImpl.getAppIds());
            btmSDKBuilder.setDebug(false);
            btmSDKBuilder.setVersionName(btmDefaultConfigImpl.getVersionName());
            btmSDKBuilder.setUpdateVersionCode(btmDefaultConfigImpl.getUpdateVersionCode());
            btmSDKBuilder.setHasLancet(true);
            btmSDKBuilder.setAppLogDepend(new C2272071Dpi());
            btmSDKBuilder.setALogDepend(new C21717819sL());
            btmSDKBuilder.setUploadALog(btmDefaultConfigImpl.new AnonymousClass1());
            btmSDKBuilder.setLogDepend(new C2304031F0k());
            btmSDKBuilder.setSchemaSettingDepend(new C1DST());
            btmSDKBuilder.setSettingDepend(new C418901dI());
            btmSDKBuilder.setLocalTestSettingDepend(null);
            btmSDKBuilder.setClientDataTrackerConfig(new C418701dG());
            btmSDKBuilder.setDefaultA("a1128");
            btmSDKBuilder.setDeviceId(btmDefaultConfigImpl.getDeviceId());
            btmSDKBuilder.setEnableDebugCrash(false);
            btmSDKBuilder.setEnableBtmPageAnnotation(false);
            btmSDKBuilder.setAppId(btmDefaultConfigImpl.getAppId());
            btmSDKBuilder.setExecutorDepend(new C2306021F8b());
            btmSDKBuilder.setMonitorDepend(new C21420518lU());
            btmSDKBuilder.setAppLaunchDepend(new C2304041F0l());
            btmSDKBuilder.setShareNodeCD(btmDefaultConfigImpl.getShareNodeCD());
            btmSDKBuilder.setColdStartBPage("b30506");
            btmSDK.init(btmSDKBuilder);
            Iterator<String> it = btmDefaultConfigImpl.getUnknownWhiteSet().iterator();
            while (it.hasNext()) {
                BtmSDK.INSTANCE.getDepend().addUnknownWhiteClass(it.next());
            }
            Iterator<HybridContainerClass> it2 = BtmDefaultConfigImpl.LIZ.getHybridContainers().iterator();
            while (it2.hasNext()) {
                HybridContainerClass next = it2.next();
                BtmHostDependManager depend = BtmSDK.INSTANCE.getDepend();
                Intrinsics.checkNotNull(next);
                depend.registerHybridContainer(next);
            }
            Iterator it3 = ((ArrayList) BtmBridgeDefaultConfigImpl.LIZ.getHybridViewClasses()).iterator();
            while (it3.hasNext()) {
                HybridViewClassManager.INSTANCE.addView((Class) it3.next());
            }
            BtmBridgeProvider btmBridgeProvider = BtmBridgeProvider.INSTANCE;
            BtmBridgeDefaultConfigImpl.LIZ.getClass();
            btmBridgeProvider.setHybridContainerContext(new C1507260pDV());
        } else {
            BtmSDK.INSTANCE.initByLazy();
        }
        if (!((Boolean) BtmSdkLazyInitOpt.LIZJ.getValue()).booleanValue()) {
            try {
                for (Class<? extends XBridgeMethod> cls : BtmBridgeProvider.INSTANCE.getBridges()) {
                    XBridge xBridge = XBridge.INSTANCE;
                    xBridge.registerMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
                    xBridge.registerMethod(cls, XBridgePlatformType.ALL, "rifle_x_bridge");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.ini12", "in", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        BulletBtmSchemaRegister.INSTANCE.register();
        AnnieBtmSchemaRegister.INSTANCE.register();
    }
}
