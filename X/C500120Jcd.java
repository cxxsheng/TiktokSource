package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500120Jcd implements C0JXZ {
    public final Map<String, Function1<Map<String, ? extends Object>, Unit>> LIZ = new LinkedHashMap();

    @Override // X.C0JXZ
    public final boolean LIZ(String unitKey, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(unitKey, "unitKey");
        Function1 function1 = (Function1) ((LinkedHashMap) this.LIZ).get(unitKey);
        if (function1 != null) {
            function1.invoke(map);
            return true;
        }
        return false;
    }
}
