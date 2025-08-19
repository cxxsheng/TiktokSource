package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950170aiy {
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;

    public C950170aiy(Map<String, Object> item) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = "";
        this.LIZIZ = "";
        Object objLIZ2 = C950140aiv.LIZ(item, "fa_name");
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
        this.LIZ = (String) objLIZ2;
        Object objLIZ3 = C950140aiv.LIZ(item, "fa_type");
        Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
        this.LIZIZ = (String) objLIZ3;
        if (C950140aiv.LIZIZ("fa_value", item)) {
            objLIZ = C950140aiv.LIZ(item, "fa_value");
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Any");
        } else {
            objLIZ = null;
        }
        this.LIZJ = objLIZ;
    }
}
