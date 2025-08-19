package X;

import androidx.lifecycle.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21336518Vc<T> implements Observer {
    public static final C21336518Vc<T> a = new C21336518Vc<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        C21337218Vj state = (C21337218Vj) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        String str = state.LIZ;
        if (Intrinsics.areEqual(str, "Showing")) {
            Disposable disposable = C21334318Ug.LIZ;
            String str2 = state.LIZIZ;
            if (Intrinsics.areEqual(str2, "TopView")) {
                i = 2;
            } else if (Intrinsics.areEqual(str2, "NormalSplash")) {
                i = 1;
            } else {
                i = 0;
            }
            C21334318Ug.LJ = i;
            return;
        }
        Intrinsics.areEqual(str, "Gone");
    }
}
