package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pN7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513220pN7 {
    public final /* synthetic */ AbstractC1513210pN6 LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, 0, msg, null, 8, null);
    }

    public C1513220pN7(AbstractC1513210pN6 abstractC1513210pN6, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC1513210pN6;
        this.LIZIZ = callback;
    }

    public final void LIZIZ(C1513240pN9 result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.onSuccess(this.LIZIZ, new LinkedHashMap(), msg);
    }
}
