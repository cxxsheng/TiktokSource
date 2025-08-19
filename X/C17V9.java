package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17V9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17V9 implements C17PZ, C07VH {
    public final C17VC a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17PZ
    public final Observable<C17VI> observeTeamPlayInfo() {
        return this.a.LIZ();
    }

    public C17V9(C17VC dataRepository) {
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        this.a = dataRepository;
        C17VB.LIZ("TeamPlayAioService", "init =>>> ");
    }
}
