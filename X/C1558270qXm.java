package X;

import android.content.Context;
import com.ss.android.mannor_data.route.AdRouterParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558270qXm {
    @JvmStatic
    public static final boolean LIZ(AdRouterParams adRouterParams, Context context) {
        C1558210qXg c1558210qXg;
        Function2<? super AdRouterParams, ? super Context, Boolean> function2;
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ == null || (c1558210qXg = c190bLIZ.LIZLLL) == null || (function2 = c1558210qXg.LIZLLL) == null || (boolInvoke = function2.invoke(adRouterParams, context)) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }
}
