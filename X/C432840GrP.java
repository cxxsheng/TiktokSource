package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432840GrP {
    public static final void LIZIZ(String str, Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (str != null && str.length() > 0 && !Intrinsics.areEqual(str, "null")) {
            action.invoke(str);
        }
    }

    public static final void LIZ(int i, Integer num, Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (num != null && num.intValue() > i) {
            num.intValue();
            action.invoke(num);
        }
    }
}
