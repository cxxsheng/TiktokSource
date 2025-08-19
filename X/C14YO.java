package X;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14YO, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14YO {
    public static final C14YO LIZ = new C14YO();
    public static final Map<Class<?>, C14YP<?>> LIZIZ = new LinkedHashMap();

    public final synchronized void LIZ() {
        Iterator it = ((LinkedHashMap) LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((C14YP) ((Map.Entry) it.next()).getValue()).clearCache();
        }
    }

    public final <T, C extends C14YP<T>> T LIZIZ(Class<C> clazz) {
        C14YP c14yp;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        synchronized (this) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
            C cNewInstance = linkedHashMap.get(clazz);
            if (cNewInstance == null) {
                Constructor<C> declaredConstructor = clazz.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                cNewInstance = declaredConstructor.newInstance(new Object[0]);
                Intrinsics.checkNotNullExpressionValue(cNewInstance, "let(...)");
                linkedHashMap.put(clazz, cNewInstance);
            }
            Intrinsics.checkNotNull(cNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.data.IHomeTabDataAdapter<T of com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataAdapterImpl.getConverter>");
            c14yp = (C14YP) cNewInstance;
        }
        return (T) c14yp.convert();
    }
}
