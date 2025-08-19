package X;

import android.content.Context;
import com.bytedance.ies.android.loki_xbridge_adapter.LokiAdapterExternalXBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1520880pZT implements InterfaceC1519330pWy {
    public final Context LIZ;
    public final InterfaceC1520890pZU LIZIZ;

    @Override // X.InterfaceC1519330pWy
    public final InterfaceC1519340pWz LIZ(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return new LokiAdapterExternalXBridgeMethod(methodName, this.LIZ, this.LIZIZ);
    }

    public AbstractC1520880pZT(Context context, InterfaceC1520890pZU methodFinder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
        this.LIZ = context;
        this.LIZIZ = methodFinder;
    }
}
