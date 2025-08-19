package X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280140jJB extends WeakReference<InterfaceC1280150jJC> {
    public final long LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1280140jJB(InterfaceC1280150jJC ref, ReferenceQueue<InterfaceC1280150jJC> queue, long j) {
        super(ref, queue);
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.LIZ = j;
    }
}
