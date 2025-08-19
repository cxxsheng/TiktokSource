package X;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605700NiX {
    public final int LIZ = 1;
    public final Map<Class<?>, C605710NiY<? extends Object>> LIZIZ = new LinkedHashMap();
    public final HashMap<String, LinkedList<TextView>> LIZJ = new HashMap<>();

    public final synchronized void LIZIZ(View resource, Class clazz) {
        C605710NiY c605710NiY;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(clazz);
        if ((obj instanceof C605710NiY) && (c605710NiY = (C605710NiY) obj) != null) {
            c605710NiY.LIZIZ(resource);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized <T extends View> T LIZ(Class<T> clazz, Function0<? extends T> resourceGenerator) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(resourceGenerator, "resourceGenerator");
        if (this.LIZIZ.containsKey(clazz) && ((LinkedHashMap) this.LIZIZ).get(clazz) != null) {
            Object obj = ((LinkedHashMap) this.LIZIZ).get(clazz);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.store.utils.window.SimplePool<T of com.bytedance.android.ec.store.product.widget.MultiplePools.borrow>");
            t2 = (T) ((C605710NiY) obj).LIZ(resourceGenerator);
        } else {
            final int i = this.LIZ;
            C605710NiY<T> c605710NiY = new C605710NiY<T>(i) { // from class: X.0NiV
            };
            this.LIZIZ.put(clazz, c605710NiY);
            t2 = (T) c605710NiY.LIZ(resourceGenerator);
        }
        return t2;
    }
}
