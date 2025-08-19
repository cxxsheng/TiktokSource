package X;

import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.0bGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970980bGX {
    public final HashMap<String, C970970bGW> LIZ = new HashMap<>();

    public final synchronized void LIZ(String str) {
        Disposable disposable;
        C970970bGW c970970bGWRemove = this.LIZ.remove(str);
        if (c970970bGWRemove != null && (disposable = c970970bGWRemove.LIZIZ) != null) {
            disposable.dispose();
        }
    }
}
