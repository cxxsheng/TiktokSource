package X;

import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.183S, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183S {
    public final HashMap<Object, C183R> LIZ = new HashMap<>();

    public final synchronized void LIZ(Object obj) {
        Disposable disposable;
        C183R c183rRemove = this.LIZ.remove(obj);
        if (c183rRemove != null && (disposable = c183rRemove.LIZIZ) != null) {
            disposable.dispose();
        }
    }
}
