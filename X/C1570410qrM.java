package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570410qrM {
    public final /* synthetic */ AbstractC1570400qrL LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C1570410qrM(AbstractC1570400qrL abstractC1570400qrL, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1570400qrL;
        this.LIZIZ = callback;
    }

    public final void LIZ(C1570420qrN result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (result.LIZ == null) {
            XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, -5, null, null, 12, null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = result.LIZ;
        if (map != null) {
            linkedHashMap.put("settings", map);
        }
        onSuccess(this.LIZIZ, linkedHashMap, msg);
    }
}
