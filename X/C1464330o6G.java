package X;

import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464330o6G implements InterfaceC1464390o6M {
    public final /* synthetic */ SingleEmitter<Boolean> LIZ;

    @Override // X.InterfaceC1464390o6M
    public final void onDismiss() {
        this.LIZ.onSuccess(Boolean.FALSE);
    }

    public C1464330o6G(SingleEmitter<Boolean> singleEmitter) {
        this.LIZ = singleEmitter;
    }

    @Override // X.InterfaceC1464390o6M
    public final void LIZ(boolean z) {
        this.LIZ.onSuccess(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1464390o6M
    public final void onError(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.onError(new Exception(reason));
    }
}
