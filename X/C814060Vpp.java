package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814060Vpp extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "setAdItem";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C814060Vpp(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            final String key = JSONObjectProtectorUtils.getString(params, "key");
            final Object obj = params.get("value");
            Intrinsics.checkNotNull(key);
            Intrinsics.checkNotNullParameter(key, "key");
            HashMap<String, Object> map = C814010Vpk.LIZ;
            final Object obj2 = map.get(key);
            map.put(key, obj);
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi != null) {
                kitContainerApi.onEvent(new IEvent() { // from class: X.0Vpq
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "notifyNativeItemChange";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        String str = key;
                        Intrinsics.checkNotNull(str);
                        return C814080Vpr.LIZ(obj2, obj, str);
                    }
                });
            }
            iReturn.onSuccess(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.set56", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(-1, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
