package X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373680EeB {
    public final List<String> LIZ = new ArrayList();
    public final List<String> LIZIZ = new ArrayList();

    public final void LIZ(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String name = (String) entry.getKey();
                String value = (String) entry.getValue();
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(value, "value");
                ((ArrayList) this.LIZ).add(C398170Fca.LIZ(name));
                ((ArrayList) this.LIZIZ).add(C398170Fca.LIZ(value));
            }
        }
    }
}
