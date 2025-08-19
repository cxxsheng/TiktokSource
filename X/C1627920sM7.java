package X;

import X.InterfaceC1627490sLQ;
import X.InterfaceC21071517Re;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627920sM7<H extends InterfaceC1627490sLQ, R extends InterfaceC21071517Re> {
    public final Class<H> LIZ;
    public final Class<R> LIZIZ;
    public final Function1<H, R> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1627920sM7(Class<H> hostType, Class<R> revenueType, Function1<? super H, ? extends R> constructor) {
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        Intrinsics.checkNotNullParameter(revenueType, "revenueType");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.LIZ = hostType;
        this.LIZIZ = revenueType;
        this.LIZJ = constructor;
    }
}
