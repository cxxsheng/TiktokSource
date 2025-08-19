package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.ILokiContextHolder;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574130qxM extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "getViewPositionInfo";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        boolean z;
        String slotName;
        ViewGroup viewGroupLIZ;
        Context context;
        Context context2;
        Context context3;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("viewTagName");
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "No viewTagName passed in")));
            iReturn.onFailed(0, "No viewTagName passed in");
            return;
        }
        InterfaceC1574150qxO interfaceC1574150qxOLJII = contextHolder.LJ.LJII();
        if (interfaceC1574150qxOLJII != null) {
            View viewZ1 = interfaceC1574150qxOLJII.z1(strOptString);
            if (viewZ1 == null) {
                LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "No viewTagName find in the host application")));
                iReturn.onFailed(0, "No viewTagName find in the host application");
                return;
            }
            Rect rectLIZIZ = C2334051GHw.LIZIZ(viewZ1);
            LokiLayoutParams layout = contextHolder.LJFF.getLayout();
            Context context4 = null;
            if (layout != null) {
                slotName = layout.getSlotName();
            } else {
                slotName = null;
            }
            C1574470qxu containerInfo = contextHolder.LJ.getContainerInfo();
            if (containerInfo != null && (viewGroupLIZ = containerInfo.LIZ(slotName)) != null) {
                Rect rectLIZIZ2 = C2334051GHw.LIZIZ(viewGroupLIZ);
                int i = rectLIZIZ.left;
                int i2 = rectLIZIZ2.left;
                int i3 = i - i2;
                int i4 = rectLIZIZ.top;
                int i5 = rectLIZIZ2.top;
                int i6 = i4 - i5;
                int i7 = rectLIZIZ.right - i2;
                int i8 = rectLIZIZ.bottom - i5;
                JSONObject jSONObject = new JSONObject();
                ILokiContextHolder iLokiContextHolder = contextHolder.LJ;
                if (iLokiContextHolder != null) {
                    context = iLokiContextHolder.getContext();
                } else {
                    context = null;
                }
                jSONObject.put("left", UIUtils.px2dip(context, i3));
                ILokiContextHolder iLokiContextHolder2 = contextHolder.LJ;
                if (iLokiContextHolder2 != null) {
                    context2 = iLokiContextHolder2.getContext();
                } else {
                    context2 = null;
                }
                jSONObject.put("top", UIUtils.px2dip(context2, i6));
                ILokiContextHolder iLokiContextHolder3 = contextHolder.LJ;
                if (iLokiContextHolder3 != null) {
                    context3 = iLokiContextHolder3.getContext();
                } else {
                    context3 = null;
                }
                jSONObject.put("right", UIUtils.px2dip(context3, i7));
                ILokiContextHolder iLokiContextHolder4 = contextHolder.LJ;
                if (iLokiContextHolder4 != null) {
                    context4 = iLokiContextHolder4.getContext();
                }
                jSONObject.put("bottom", UIUtils.px2dip(context4, i8));
                LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
                iReturn.onSuccess(jSONObject);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot find the container named as slotName[");
            sb.append(slotName);
            sb.append(']');
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", StringBuilderCache.release(sb))));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot find the container named as slotName[");
            sb2.append(slotName);
            sb2.append(']');
            iReturn.onFailed(0, StringBuilderCache.release(sb2));
            return;
        }
        LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "Not initialize ILayoutAnchorViewProvider")));
        iReturn.onFailed(0, "Not initialize ILayoutAnchorViewProvider");
    }
}
