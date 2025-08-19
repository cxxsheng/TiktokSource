package X;

import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351870Dk6 {
    public final Function1<C351820Dk1, Unit> LIZ;
    public boolean LIZIZ;
    public final ArrayDeque<C351820Dk1> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C351870Dk6(Function1<? super C351820Dk1, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZ = consumer;
        this.LIZJ = new ArrayDeque<>();
    }
}
