package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574180qxR extends AbstractC1519350pX0 {
    public final String LIZ = "changeSlot";

    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        View viewRealView;
        ViewGroup viewGroupLIZ;
        IComponentView iComponentViewLJIIJ;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("slot");
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        ViewParent viewParent = null;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            viewRealView = iComponentViewLJIIJ.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView == null) {
            iReturn.onFailed(-1, "component view is null");
            return;
        }
        C1574470qxu containerInfo = contextHolder.LJ.getContainerInfo();
        if (containerInfo != null && (viewGroupLIZ = containerInfo.LIZ(strOptString)) != null) {
            ViewParent parent = viewRealView.getParent();
            if (parent instanceof ViewGroup) {
                viewParent = parent;
            }
            ViewGroup viewGroup = (ViewGroup) viewParent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRealView);
            }
            viewGroupLIZ.addView(viewRealView);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            iReturn.onSuccess(jSONObject);
            return;
        }
        iReturn.onFailed(-1, "new slot view is not registered");
    }
}
