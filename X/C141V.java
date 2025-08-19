package X;

import com.bytedance.imc.resource.utils.ThreadUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141V, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141V {
    public static final void LIZ(List ids, Map extraMaps, C1113430eyI callBack) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(extraMaps, "extraMaps");
        ThreadUtilsKt.LIZ(new ALambdaS322S0300000_49(ids, extraMaps, callBack, 2));
    }
}
