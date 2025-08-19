package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1727320uwR implements InterfaceC1727360uwV {
    public abstract C1727350uwU LIZIZ(C1727330uwS c1727330uwS, Map<String, String> map, Map<String, String> map2);

    @Override // X.InterfaceC1727360uwV
    public final Map<String, String> LIZ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1727350uwU c1727350uwULIZIZ = LIZIZ(engine, params, linkedHashMap);
        if (c1727350uwULIZIZ != null) {
            engine.LIZIZ(c1727350uwULIZIZ);
        }
        return linkedHashMap;
    }
}
