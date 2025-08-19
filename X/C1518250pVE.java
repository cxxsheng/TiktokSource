package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pVE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518250pVE {
    public final /* synthetic */ AbstractC1518240pVD LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C1518250pVE(AbstractC1518240pVD abstractC1518240pVD, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1518240pVD;
        this.LIZIZ = callback;
    }

    public final void LIZ(C1518270pVG result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (result.LIZ == null) {
            XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, -5, null, null, 12, null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = result.LIZ;
        if (str != null) {
            linkedHashMap.put("status", str);
        }
        onSuccess(this.LIZIZ, linkedHashMap, msg);
    }
}
