package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pNL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513360pNL {
    public final /* synthetic */ AbstractC1513340pNJ LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, 0, msg, null, 8, null);
    }

    public C1513360pNL(AbstractC1513340pNJ abstractC1513340pNJ, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1513340pNJ;
        this.LIZIZ = callback;
    }

    public final void LIZIZ(C1513370pNM result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.onSuccess(this.LIZIZ, new LinkedHashMap(), msg);
    }
}
