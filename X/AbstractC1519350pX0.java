package X;

import com.bytedance.ies.android.loki_base.ILokiContextHolder;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1519350pX0 implements InterfaceC1519290pWu {
    public abstract void LIZIZ(LokiComponentContextHolder lokiComponentContextHolder, JSONObject jSONObject, C1565520qjT c1565520qjT);

    public final void LIZJ(LokiComponentContextHolder lokiComponentContextHolder, Map<String, Object> extra) {
        String strLJI;
        ILokiContextHolder iLokiContextHolder;
        Intrinsics.checkNotNullParameter(extra, "extra");
        String name = getName();
        if (lokiComponentContextHolder != null && (iLokiContextHolder = lokiComponentContextHolder.LJ) != null) {
            strLJI = iLokiContextHolder.LJI();
        } else {
            strLJI = null;
        }
        C1519230pWo.LIZ(16, "bridge_process", name, strLJI, null, extra);
    }

    public static Object LIZLLL(LokiComponentContextHolder lokiComponentContextHolder, Class clz) {
        C1519400pX5 c1519400pX5LJIIJ;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(clz, "clz");
        if (lokiComponentContextHolder != null) {
            ILokiContextHolder iLokiContextHolder = lokiComponentContextHolder.LJ;
            if (iLokiContextHolder != null && (c1519400pX5LJIIJ = iLokiContextHolder.LJIIJ()) != null && (objLIZ = c1519400pX5LJIIJ.LIZ(clz)) != null) {
                return objLIZ;
            }
            C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
            if (c1519400pX5 != null) {
                return c1519400pX5.LIZ(clz);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1519290pWu
    public final void LIZ(LokiComponentContextHolder context, JSONObject params, InterfaceC1565530qjU callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(context, params, new C1565520qjT(callback));
    }
}
