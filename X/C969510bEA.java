package X;

import android.app.Activity;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969510bEA<T> {
    public Function1<? super Activity, ? extends T> LIZ;
    public final HashMap<C969500bE9, T> LIZIZ;

    public C969510bEA(Function1<? super Activity, ? extends T> createMethod) {
        Intrinsics.checkNotNullParameter(createMethod, "createMethod");
        this.LIZ = createMethod;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.LIZIZ.remove(new C969500bE9(name, activity.hashCode()));
    }
}
