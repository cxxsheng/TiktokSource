package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500840p39 {
    public final /* synthetic */ AbstractC1500810p36 LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public final void LIZ() {
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, 0, "Context not provided in host", null, 8, null);
    }

    public C1500840p39(AbstractC1500810p36 abstractC1500810p36, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1500810p36;
        this.LIZIZ = callback;
    }

    public final void LIZIZ(C1500860p3B result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.onSuccess(this.LIZIZ, new LinkedHashMap(), msg);
    }
}
