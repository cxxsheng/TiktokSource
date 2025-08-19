package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0AyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284300AyP {
    public static final Float LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) obj);
        }
        return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(obj.toString());
    }
}
