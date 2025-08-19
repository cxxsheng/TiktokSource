package androidx.navigation;

import X.C20343614cB;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class NavigatorProvider {
    public static final Map<Class<?>, String> LIZIZ = new LinkedHashMap();
    public final Map<String, Navigator<? extends NavDestination>> LIZ = new LinkedHashMap();

    public final <T extends Navigator<?>> T getNavigator(Class<T> navigatorClass) {
        Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
        return (T) LIZ(C20343614cB.LIZ(navigatorClass));
    }

    public final <T extends Navigator<?>> T LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() > 0) {
            T t2 = (T) ((LinkedHashMap) this.LIZ).get(name);
            if (t2 != null) {
                return t2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not find Navigator with name \"");
            sb.append(name);
            sb.append("\". You must call NavController.addNavigator() for each navigation type.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        "navigator name cannot be an empty string".toString();
        throw new IllegalArgumentException("navigator name cannot be an empty string");
    }
}
