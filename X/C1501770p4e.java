package X;

import android.content.Context;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ToastBuilder;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501770p4e extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "x.showToast";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Boolean boolShowToast;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("message");
        String strOptString2 = params.optString("type");
        int iOptInt = params.optInt("duration");
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            iReturn.onFailed(0, "context is null");
            return;
        }
        ToastBuilder toastBuilder = new ToastBuilder(contextLIZLLL, strOptString, strOptString2, Integer.valueOf(iOptInt), null, null);
        XBaseRuntime.INSTANCE.getClass();
        IHostStyleUIDepend iHostStyleUIDepend = XBaseRuntime.LJI;
        if (iHostStyleUIDepend != null) {
            boolShowToast = iHostStyleUIDepend.showToast(toastBuilder);
        } else {
            boolShowToast = null;
        }
        if (!Intrinsics.areEqual(boolShowToast, Boolean.TRUE)) {
            new C1501490p4C().showToast(toastBuilder);
        }
        iReturn.onSuccess("success");
    }
}
