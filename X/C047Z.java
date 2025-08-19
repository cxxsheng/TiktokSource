package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047Z {
    public final String LIZ;
    public final Function3<Long, Boolean, String, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C047Z(String id, Function3<? super Long, ? super Boolean, ? super String, Unit> func) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(func, "func");
        this.LIZ = id;
        this.LIZIZ = func;
    }
}
