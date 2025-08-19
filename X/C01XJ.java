package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01XJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XJ {
    public static final boolean LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4 || !StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "a", false, 2, null) || !StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(1), "b", false, 2, null) || !StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(2), "c", false, 2, null) || !StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(3), "d", false, 2, null)) {
            return false;
        }
        return true;
    }
}
