package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708000uRH implements InterfaceC1707960uRD {
    public final Map<Class<? extends AbstractC1707970uRE>, AbstractC1707970uRE> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC1707960uRD
    public final void LIZ(Class<? extends AbstractC1707970uRE> task, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(task, "task");
        AbstractC1707970uRE abstractC1707970uRE = (AbstractC1707970uRE) ((LinkedHashMap) this.LIZ).get(task);
        if (abstractC1707970uRE != null) {
            abstractC1707970uRE.LIZ(map);
        }
    }
}
