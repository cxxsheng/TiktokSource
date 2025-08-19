package X;

import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21216317te<T> {
    public final PriorityBlockingQueue<T> LIZ;

    public C21216317te(Comparator comparator) {
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.LIZ = new PriorityBlockingQueue<>(10, comparator);
    }
}
