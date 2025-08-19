package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558400qXz extends AbstractC1569050qpA {
    public final String LIZIZ = "setCard";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        ViewGroup.LayoutParams layoutParams;
        View viewRealView;
        View viewRealView2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("width");
        int iOptInt2 = params.optInt("height");
        IComponentView iComponentViewLJIIJ = component.LJIIJ();
        if (iComponentViewLJIIJ != null && (viewRealView2 = iComponentViewLJIIJ.realView()) != null) {
            layoutParams = viewRealView2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (iOptInt != 0 && layoutParams != null) {
            layoutParams.width = UnitUtils.csspx2px(LIZLLL(), iOptInt);
        }
        if (iOptInt2 != 0 && layoutParams != null) {
            layoutParams.height = UnitUtils.csspx2px(LIZLLL(), iOptInt2);
        }
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null) {
            C1564920qiV.LIZ(contextLIZLLL, "Deprecated, setLayout is recommended");
        }
        if (layoutParams != null) {
            IComponentView iComponentViewLJIIJ2 = component.LJIIJ();
            if (iComponentViewLJIIJ2 != null && (viewRealView = iComponentViewLJIIJ2.realView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRealView, layoutParams);
            }
            iReturn.onSuccess("success");
            return;
        }
        iReturn.onFailed(-1, "realView layoutParams is null");
    }
}
