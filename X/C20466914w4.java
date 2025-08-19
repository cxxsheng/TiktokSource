package X;

import com.bytedance.ies.beat.data.storage.SpStorage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20466914w4 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1D6O LIZ(String name) {
        C1D6O c1d6oInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        C1D6Q c1d6qLIZ = C1D6N.LIZJ.LIZ();
        Intrinsics.checkNotNull(c1d6qLIZ);
        Function1<String, C1D6O> function1 = c1d6qLIZ.LIZIZ;
        if (function1 != null && (c1d6oInvoke = function1.invoke(name)) != null) {
            return c1d6oInvoke;
        }
        return new SpStorage(name);
    }
}
