package X;

import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T74, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T74 {
    public static final String LIZ(int i, Throwable getInfoMsg) {
        Intrinsics.checkNotNullParameter(getInfoMsg, "$this$getInfoMsg");
        String strInvoke$0 = AFLambdaS383S0000000_25.get$arr$(237).invoke$0(getInfoMsg);
        String strSubstring = strInvoke$0.substring(0, Math.min(strInvoke$0.length(), i));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
