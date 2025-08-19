package X;

import kotlin.jvm.internal.Ref;

/* renamed from: X.1GNX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNX extends C1GNW {
    public final /* synthetic */ Ref.ObjectRef<AutoCloseable> b;
    public final /* synthetic */ Ref.ObjectRef<AutoCloseable> c;

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        AutoCloseable autoCloseable = this.b.element;
        if (autoCloseable != null) {
            autoCloseable.close();
        }
        AutoCloseable autoCloseable2 = this.c.element;
        if (autoCloseable2 != null) {
            autoCloseable2.close();
        }
    }

    public C1GNX(Ref.ObjectRef<AutoCloseable> objectRef, Ref.ObjectRef<AutoCloseable> objectRef2) {
        this.b = objectRef;
        this.c = objectRef2;
    }
}
