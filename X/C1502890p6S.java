package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502890p6S implements InterfaceC1502940p6X {
    public final /* synthetic */ AbstractC1502900p6T LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C1502890p6S(AbstractC1502900p6T abstractC1502900p6T, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1502900p6T;
        this.LIZIZ = callback;
    }

    @Override // X.InterfaceC1502940p6X
    public final void onFailure(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, i, msg, null, 8, null);
    }

    @Override // X.InterfaceC1502940p6X
    public final void onSuccess(XDefaultResultModel resultSet, String msg) {
        Intrinsics.checkNotNullParameter(resultSet, "resultSet");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XDefaultResultModel.Companion.getClass();
        this.LIZ.onSuccess(this.LIZIZ, C0KZH.LIZ(resultSet), msg);
    }
}
