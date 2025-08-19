package X;

import android.view.View;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574340qxh extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "sendEvent";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        InterfaceC21510018zv interfaceC21510018zv;
        Integer numValueOf;
        Integer numValueOf2;
        String componentId;
        Integer numValueOf3;
        String templateUrl;
        C1574750qyM c1574750qyMLJFF;
        IComponentView iComponentViewLJIIJ;
        LokiComponentData lokiComponentDataLJIIIZ;
        LokiComponentData lokiComponentDataLJIIIZ2;
        LokiComponentData lokiComponentDataLJIIIZ3;
        IComponentView iComponentViewLJIIJ2;
        View viewRealView;
        IComponentView iComponentViewLJIIJ3;
        View viewRealView2;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("componentId");
        final String strOptString2 = params.optString("event");
        final JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
        if (strOptString2 != null && strOptString2.length() != 0) {
            C1519400pX5 c1519400pX5 = contextHolder.LIZ;
            Integer numValueOf4 = null;
            if (c1519400pX5 != null) {
                interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class);
            } else {
                interfaceC21510018zv = null;
            }
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InvokeSendEventBridge, EVENT = ");
            sb.append(strOptString2);
            sb.append(", DATA = ");
            sb.append(jSONObjectOptJSONObject);
            sb.append(", ");
            sb.append("发送的component信息: height = ");
            if (interfaceC21510018zv != null && (iComponentViewLJIIJ3 = interfaceC21510018zv.LJIIJ()) != null && (viewRealView2 = iComponentViewLJIIJ3.realView()) != null) {
                numValueOf = Integer.valueOf(viewRealView2.getHeight());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", ");
            sb.append("width = ");
            if (interfaceC21510018zv != null && (iComponentViewLJIIJ2 = interfaceC21510018zv.LJIIJ()) != null && (viewRealView = iComponentViewLJIIJ2.realView()) != null) {
                numValueOf2 = Integer.valueOf(viewRealView.getHeight());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(", ");
            sb.append("id = ");
            if (interfaceC21510018zv != null && (lokiComponentDataLJIIIZ3 = interfaceC21510018zv.LJIIIZ()) != null) {
                componentId = lokiComponentDataLJIIIZ3.getComponentId();
            } else {
                componentId = null;
            }
            sb.append(componentId);
            sb.append(", ");
            sb.append("index = ");
            if (interfaceC21510018zv != null && (lokiComponentDataLJIIIZ2 = interfaceC21510018zv.LJIIIZ()) != null) {
                numValueOf3 = Integer.valueOf(lokiComponentDataLJIIIZ2.getComponentIndex());
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
            sb.append(", ");
            sb.append("url = ");
            if (interfaceC21510018zv != null && (lokiComponentDataLJIIIZ = interfaceC21510018zv.LJIIIZ()) != null) {
                templateUrl = lokiComponentDataLJIIIZ.getTemplateUrl();
            } else {
                templateUrl = null;
            }
            sb.append(templateUrl);
            sb.append(", ");
            sb.append("componentView hashcode = ");
            if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
                numValueOf4 = Integer.valueOf(iComponentViewLJIIJ.hashCode());
            }
            sb.append(numValueOf4);
            LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb));
            C1574750qyM c1574750qyMLJFF2 = contextHolder.LJ.LJFF();
            if (c1574750qyMLJFF2 != null) {
                c1574750qyMLJFF2.LIZIZ(new C1574400qxn(strOptString2, Integer.valueOf(contextHolder.LJFF.getComponentIndex()), strOptString, jSONObjectOptJSONObject));
            }
            if ((strOptString == null || strOptString.length() == 0) && (c1574750qyMLJFF = contextHolder.LJ.LJFF()) != null) {
                c1574750qyMLJFF.LIZIZ(new AbstractC1574710qyI<JSONObject>(strOptString2, jSONObjectOptJSONObject) { // from class: X.0qxm
                    public final JSONObject LIZ;

                    @Override // X.AbstractC1574710qyI
                    public final JSONObject LIZ() {
                        return this.LIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(strOptString2, "event");
                        this.LIZ = jSONObjectOptJSONObject;
                    }
                });
            }
            iReturn.onSuccess("success");
            return;
        }
        LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "event name is null")));
        iReturn.onFailed(0, "event name is null");
    }
}
