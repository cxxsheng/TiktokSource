package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.params.XDefaultParamModel;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502700p69 extends AbsXHideLoadingMethod {
    @Override // com.bytedance.ies.xbridge.ui.base.AbsXHideLoadingMethod
    public final void handle(XDefaultParamModel params, AbsXHideLoadingMethod.XHideLoadingCallback callback, XBridgePlatformType type) {
        IHostStyleUIDepend iHostStyleUIDepend;
        Boolean boolHideLoading;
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
        if (iHostStyleUIDepend != null && (boolHideLoading = iHostStyleUIDepend.hideLoading(getContextProviderFactory())) != null) {
            boolHideLoading.booleanValue();
            AbsXHideLoadingMethod.XHideLoadingCallback.DefaultImpls.onSuccess$default(callback, new XDefaultResultModel(), null, 2, null);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        AbsXHideLoadingMethod.XHideLoadingCallback.DefaultImpls.onFailure$default(callback, 0, null, 2, null);
    }
}
