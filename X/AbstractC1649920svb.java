package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1649920svb {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public final Map<String, List<String>> LIZJ = new LinkedHashMap();
    public final List<AbstractC21067417Pp> LIZLLL = new ArrayList();

    public final void LIZ(AbstractC21067417Pp middleware) {
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        ((ArrayList) this.LIZLLL).add(middleware);
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(key, value);
    }
}
