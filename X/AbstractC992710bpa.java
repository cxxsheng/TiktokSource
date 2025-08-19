package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC992710bpa implements InterfaceC992870bpq {
    public final InterfaceC992870bpq LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC992870bpq
    public abstract /* synthetic */ void onEvent(InterfaceC978770bT6 interfaceC978770bT6);

    @Override // X.InterfaceC992870bpq
    public final String getName() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public AbstractC992710bpa(InterfaceC992870bpq subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.LIZ = subscriber;
        this.LIZIZ = subscriber.getName();
    }

    public final boolean equals(Object obj) {
        AbstractC992710bpa abstractC992710bpa;
        InterfaceC992870bpq interfaceC992870bpq = null;
        if ((obj instanceof AbstractC992710bpa) && (abstractC992710bpa = (AbstractC992710bpa) obj) != null) {
            interfaceC992870bpq = abstractC992710bpa.LIZ;
        }
        return Intrinsics.areEqual(interfaceC992870bpq, this.LIZ);
    }
}
