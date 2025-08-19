package X;

import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PX implements C17PW, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17PW
    public final Single<C17PY> getServerTimestamp() {
        C17PY c17py = (C17PY) C21248617yr.LIZLLL(C17PY.class);
        c17py.setServerTimestamp(C946800adX.LIZ());
        c17py.setSendTimestamp(System.currentTimeMillis());
        Single<C17PY> singleJust = Single.just(c17py);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        return singleJust;
    }
}
