package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805860Vcb {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(C805850Vca c805850Vca) {
        HashMap map = new HashMap();
        if (c805850Vca.LIZIZ != null && (!r0.isEmpty())) {
            for (C0VVH header : c805850Vca.LIZIZ) {
                Intrinsics.checkExpressionValueIsNotNull(header, "header");
                String str = header.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(str, "header.name");
                String str2 = header.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(str2, "header.value");
                map.put(str, str2);
            }
        }
        return map;
    }
}
