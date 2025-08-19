package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.sdk.Configs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O7L {
    public static void LIZ(IECHostService iECHostService) throws Exception {
        ILynxKitService iLynxKitServiceGeIlynxKitService;
        if (iECHostService != null) {
            if (!Intrinsics.areEqual(iECHostService.getClass().getName(), "com.bytedance.android.ec.host.impl.ECHostService") && !Intrinsics.areEqual(iECHostService.getClass().getName(), "com.bytedance.android.ec.host.impl.ECToBHostService")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ECSDK , please impl IECHostService as com.bytedance.android.ec.host.impl.ECHostService, now className is ");
                sb.append(iECHostService.getClass().getName());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        } else {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.host.impl.ECHostService").newInstance();
                if (objNewInstance instanceof IECHostService) {
                    iECHostService = (IECHostService) objNewInstance;
                    if (iECHostService == null) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sd.ini4.ech25", "trgapphosserbref1", "java/lang/Exception", ProfileManager.VERSION);
                if (Configs.INSTANCE.getDebug()) {
                    throw e;
                }
                return;
            }
        }
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        eCServiceManager.registerService(IECHostService.class, iECHostService);
        iECHostService.initBullet();
        iECHostService.registerServices();
        if (!ECLynxAnnieXService.LIZJ() && (iLynxKitServiceGeIlynxKitService = iECHostService.geIlynxKitService()) != null) {
            eCServiceManager.registerService(ILynxKitService.class, iLynxKitServiceGeIlynxKitService);
        }
    }
}
