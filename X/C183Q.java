package X;

import Y.AActionS208S0300000_43;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.CompletableSubject;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.183Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183Q {
    public static final C183S LIZ = new C183S();

    public static final void LIZ(Object obj, C1627510sLS c1627510sLS) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        C183S c183s = LIZ;
        synchronized (c183s) {
            c183s.LIZ(obj);
            CompletableSubject completableSubject = new CompletableSubject();
            Disposable disposable = completableSubject.subscribe(new AActionS208S0300000_43(c183s, obj, c1627510sLS, 0));
            HashMap<Object, C183R> map = c183s.LIZ;
            Intrinsics.checkNotNullExpressionValue(disposable, "disposable");
            map.put(obj, new C183R(c1627510sLS, disposable));
            c1627510sLS.Yk1().subscribe(completableSubject);
        }
    }
}
