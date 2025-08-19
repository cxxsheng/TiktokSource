package X;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JXS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JXS {
    public final Function3<File, Boolean, String, Unit> LIZ;
    public final Function1<Throwable, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0JXS(Function3<? super File, ? super Boolean, ? super String, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.LIZ = onSuccess;
        this.LIZIZ = onError;
    }
}
