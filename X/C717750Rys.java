package X;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717750Rys {
    public C764100TrR LIZ;
    public InterfaceC717760Ryt LIZIZ;
    public final Map<String, WeakReference<C764100TrR>> LIZJ;

    public C717750Rys(C764100TrR defaultFlow, InterfaceC717760Ryt flowBuilder) {
        Intrinsics.checkNotNullParameter(defaultFlow, "defaultFlow");
        Intrinsics.checkNotNullParameter(flowBuilder, "flowBuilder");
        this.LIZ = defaultFlow;
        this.LIZIZ = flowBuilder;
        this.LIZJ = new HashMap();
    }
}
