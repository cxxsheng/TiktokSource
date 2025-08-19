package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ka1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523980Ka1 {
    public final /* synthetic */ AbstractC523970Ka0 LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C523980Ka1(AbstractC523970Ka0 abstractC523970Ka0, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC523970Ka0;
        this.LIZIZ = callback;
    }

    public final void LIZ(XDefaultResultModel result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XDefaultResultModel.Companion.getClass();
        onSuccess(this.LIZIZ, C0KZH.LIZ(result), msg);
    }
}
