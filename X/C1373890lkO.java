package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373890lkO<T> extends AbstractC1373880lkN<T> {
    public final List<T> LIZ;
    public final List<T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1373890lkO(List<? extends T> oldData, List<? extends T> newData) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.LIZ = oldData;
        this.LIZIZ = newData;
    }
}
