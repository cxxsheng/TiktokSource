package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0pHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509930pHo {
    public static final Map<String, ContextProviderFactory> LIZ = new LinkedHashMap();

    public static void LIZJ(String str) {
        if (str != null) {
            LIZ.remove(str);
        }
    }

    public static ContextProviderFactory LIZ(String str) {
        if (str != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) ((LinkedHashMap) LIZ).get(str);
            if (contextProviderFactory == null) {
                return new ContextProviderFactory();
            }
            return contextProviderFactory;
        }
        return new ContextProviderFactory();
    }

    public static void LIZIZ(ContextProviderFactory contextProviderFactory, String str) {
        if (str != null) {
            if (contextProviderFactory == null) {
                contextProviderFactory = new ContextProviderFactory();
            }
            LIZ.put(str, contextProviderFactory);
        }
    }
}
