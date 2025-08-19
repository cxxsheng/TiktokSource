package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1673680tXv implements InterfaceC1673640tXr {
    public final C146D a;
    public final InterfaceC1673490tXc b;
    public final Function1<InterfaceC21510018zv, Boolean> c;

    public void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public boolean LIZLLL(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return false;
    }

    public void LJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public void LJFF(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public void LJI(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
    }

    public boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return false;
    }

    public Object LIZ(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public Object LJII(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public Object LIZIZ(InterfaceC374620Efh interfaceC374620Efh, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1673680tXv(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        this.a = provider;
        this.b = lokiProvider;
        this.c = isEnterClearedProvider;
    }
}
