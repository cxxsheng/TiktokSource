package X;

import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.model.ErrorBackendItem;
import io.reactivex.ObservableEmitter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0ZyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921400ZyZ {
    public static volatile C921400ZyZ LIZIZ;
    public final Map<Class<?>, C921580Zyr> LIZ = new HashMap();

    public static C921400ZyZ LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C921400ZyZ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C921400ZyZ();
                }
            }
        }
        return LIZIZ;
    }

    public static void LIZJ() {
        if (LIZIZ != null && LIZIZ.LIZ != null && ((HashMap) LIZIZ.LIZ).size() > 0) {
            ((HashMap) LIZIZ.LIZ).clear();
        }
    }

    public final void LIZ() {
        Iterator it = ((HashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            C921580Zyr c921580Zyr = (C921580Zyr) ((Map.Entry) it.next()).getValue();
            if (!c921580Zyr.LIZLLL) {
                ErrorBackendItem errorBackendItem = new ErrorBackendItem();
                ObservableEmitter<BackendItem> observableEmitter = c921580Zyr.LIZIZ;
                if (observableEmitter != null) {
                    observableEmitter.onNext(errorBackendItem);
                    c921580Zyr.LIZLLL = true;
                }
            }
        }
    }
}
