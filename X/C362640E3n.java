package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362640E3n<T> {
    public final Function2<String, T, T> LIZ;
    public final Function2<String, T, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C362640E3n(Function2<? super String, ? super T, ? extends T> read, Function2<? super String, ? super T, Unit> write) {
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(write, "write");
        this.LIZ = read;
        this.LIZIZ = write;
    }
}
