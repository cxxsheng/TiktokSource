package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20977816wH implements InterfaceC20978916wS<C20978016wJ> {
    public final C17F4 a;
    public final InterfaceC20979516wY b;
    public Disposable c;

    @Override // X.InterfaceC20978916wS
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20978916wS
    public final void detach() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C20977816wH(C17F4 dynamicLayoutClient, C20978116wK context) {
        Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = dynamicLayoutClient;
        this.b = context;
    }
}
