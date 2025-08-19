package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.params.XDefaultParamModel;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.ui.base.AbsXShowLoadingMethod;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p6C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502730p6C extends AbsXShowLoadingMethod {
    @Override // com.bytedance.ies.xbridge.ui.base.AbsXShowLoadingMethod
    public final void handle(XDefaultParamModel params, AbsXShowLoadingMethod.XShowLoadingCallback callback, XBridgePlatformType type) {
        IHostStyleUIDepend iHostStyleUIDepend;
        Boolean boolShowLoading;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (iHostStyleUIDepend = xBaseRuntime.LJFF) == null) {
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                iHostStyleUIDepend = instance.LJFF;
            } else {
                iHostStyleUIDepend = null;
            }
        }
        if (iHostStyleUIDepend != null && (boolShowLoading = iHostStyleUIDepend.showLoading(getContextProviderFactory())) != null) {
            boolShowLoading.booleanValue();
            AbsXShowLoadingMethod.XShowLoadingCallback.DefaultImpls.onSuccess$default(callback, new XDefaultResultModel(), null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        AbsXShowLoadingMethod.XShowLoadingCallback.DefaultImpls.onFailure$default(callback, 0, null, 2, null);
    }
}
