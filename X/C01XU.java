package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01XU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XU {
    public static final String LIZ(String str, Function0<String> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return defaultValue.invoke();
        }
        return str;
    }
}
