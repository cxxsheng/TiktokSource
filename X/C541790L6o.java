package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541790L6o implements InterfaceC1629260sOH {
    public final /* synthetic */ InterfaceC541800L6p a;

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        this.a.onSyncSuccess();
    }

    public C541790L6o(InterfaceC541800L6p interfaceC541800L6p) {
        this.a = interfaceC541800L6p;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.LIZ(e);
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a.LIZIZ();
    }
}
