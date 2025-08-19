package com.bytedance.android.ec.common.impl.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.marketing.sdk.api.IMarketingBridgeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class RequestECMarketingBridgeMethod extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "requestECMarketingBridge";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IMarketingBridgeService iMarketingBridgeService = (IMarketingBridgeService) ServiceManager.get().getService(IMarketingBridgeService.class, false, false);
        if (iMarketingBridgeService == null) {
            try {
                Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.marketing.sdk.impl.MarketingBridgeServiceImpl").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.marketing.sdk.api.IMarketingBridgeService");
                iMarketingBridgeService = (IMarketingBridgeService) objNewInstance;
                if (iMarketingBridgeService == null) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.hy.bri.req11", "h", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        iMarketingBridgeService.performECMarketingBridge(params, getECBaseBridgeExtraParams().getHybridView(), new ALambdaS944S0100000_7(iReturn, 0));
    }
}
