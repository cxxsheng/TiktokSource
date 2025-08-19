package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812370Vn6 extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C812370Vn6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "jumpTaobaoForBind";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int i = 1;
        if (params.has("taobaoUrl")) {
            try {
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                String strOptString = params.optString("taobaoUrl");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                iCommerceServiceLIZIZ.goBindTaobao(strOptString, AppMonitor.INSTANCE.getCurrentActivity());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.jum7", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            i = -1;
        }
        iReturn.onSuccess(null, i, "");
    }
}
