package X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1FwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327201FwR {
    public final Map<String, AbstractC2327651FxA> LIZ = new HashMap(2);
    public final Set<String> LIZIZ = new HashSet();
    public final Set<String> LIZJ = new HashSet();
    public boolean LIZLLL;

    public final void LIZ(AbstractC2327651FxA abstractC2327651FxA) {
        for (String str : abstractC2327651FxA.LIZJ()) {
            if (!((HashMap) this.LIZ).containsKey(str)) {
                ((HashMap) this.LIZ).put(str, abstractC2327651FxA);
            }
        }
    }
}
