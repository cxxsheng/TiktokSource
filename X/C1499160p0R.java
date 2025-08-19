package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499160p0R {
    public final /* synthetic */ AbstractC1499140p0P LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C1499160p0R(AbstractC1499140p0P abstractC1499140p0P, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1499140p0P;
        this.LIZIZ = callback;
    }

    public final void LIZ(XDefaultResultModel result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XDefaultResultModel.Companion.getClass();
        onSuccess(this.LIZIZ, C0KZH.LIZ(result), msg);
    }
}
