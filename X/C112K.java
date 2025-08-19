package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112K {
    public static C112J LIZ(C112K c112k, Context context, LifecycleOwner owner) {
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(20);
        c112k.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C112I c112i = new C112I(context, owner);
        if (aFLambdaS396S0000000_38 != null) {
            aFLambdaS396S0000000_38.invoke(c112i);
        }
        return new C112J(c112i);
    }
}
