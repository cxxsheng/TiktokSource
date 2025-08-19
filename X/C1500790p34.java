package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500790p34 {
    public final /* synthetic */ AbstractC1500780p33 LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public final void LIZ() {
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, 0, "context not provided in host", null, 8, null);
    }

    public C1500790p34(AbstractC1500780p33 abstractC1500780p33, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1500780p33;
        this.LIZIZ = callback;
    }

    public final void LIZIZ(XDefaultResultModel result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XDefaultResultModel.Companion.getClass();
        onSuccess(this.LIZIZ, C0KZH.LIZ(result), msg);
    }
}
