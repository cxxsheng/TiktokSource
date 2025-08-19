package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950190aj0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Object LJFF;
    public final int LJI;

    public C950190aj0(Map<String, Object> item) {
        int iDoubleValue;
        Object objLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJ = "";
        Object objLIZ2 = C950140aiv.LIZ(item, MiPushMessage.KEY_ALIAS);
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
        this.LIZ = (String) objLIZ2;
        Object objLIZ3 = C950140aiv.LIZ(item, "ch_name");
        Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
        this.LIZIZ = (String) objLIZ3;
        Object objLIZ4 = C950140aiv.LIZ(item, "ch_type");
        Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type kotlin.String");
        this.LIZJ = (String) objLIZ4;
        int iDoubleValue2 = 0;
        if (C950140aiv.LIZIZ("check_interval", item)) {
            Object objLIZ5 = C950140aiv.LIZ(item, "check_interval");
            Intrinsics.checkNotNull(objLIZ5, "null cannot be cast to non-null type kotlin.Double");
            iDoubleValue = (int) ((Double) objLIZ5).doubleValue();
        } else {
            iDoubleValue = 0;
        }
        this.LIZLLL = iDoubleValue;
        Object objLIZ6 = C950140aiv.LIZ(item, "op");
        Intrinsics.checkNotNull(objLIZ6, "null cannot be cast to non-null type kotlin.String");
        this.LJ = (String) objLIZ6;
        if (C950140aiv.LIZIZ("ch_value", item)) {
            objLIZ = C950140aiv.LIZ(item, "ch_value");
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Any");
        } else {
            objLIZ = null;
        }
        this.LJFF = objLIZ;
        if (C950140aiv.LIZIZ("data_type", item)) {
            Object objLIZ7 = C950140aiv.LIZ(item, "data_type");
            Intrinsics.checkNotNull(objLIZ7, "null cannot be cast to non-null type kotlin.Double");
            iDoubleValue2 = (int) ((Double) objLIZ7).doubleValue();
        }
        this.LJI = iDoubleValue2;
    }
}
