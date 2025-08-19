package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564170qhI extends AbstractC1519350pX0 {
    public final C1564110qhC LIZ = new C1564110qhC();

    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "x.request";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.LIZ.LIZ(params, iReturn);
    }
}
