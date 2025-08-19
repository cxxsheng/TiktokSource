package X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CU7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CU7 {
    public static final C0CU7 LIZ = new C0CU7();

    public static Map LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context, SetsKt__SetsJVMKt.setOf(C318530CTw.LIZIZ));
    }

    public static Map LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context, SetsKt__SetsJVMKt.setOf(C318560CTz.LIZIZ));
    }

    public static Map LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context, SetsKt__SetsKt.setOf((Object[]) new C0CPF[]{C318480CTr.LIZIZ, C318540CTx.LIZIZ, C318520CTv.LIZIZ, C0CT2.LIZIZ, C0CSX.LIZIZ}));
    }

    public static Map LIZLLL(Context context, Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0CPF c0cpf = (C0CPF) it.next();
            String strLIZIZ = C318500CTt.LIZIZ(context, c0cpf);
            if (strLIZIZ != null) {
                linkedHashMap.put(c0cpf.LIZ, strLIZIZ);
            }
        }
        return linkedHashMap;
    }
}
