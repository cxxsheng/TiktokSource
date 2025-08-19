package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856860Xcf {
    public final void LIZ(String str, Object... objArr) {
        if (objArr.length != 0) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "java.lang.String.format(format, *args)");
        }
    }
}
