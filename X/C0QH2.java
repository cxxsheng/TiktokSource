package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0QH2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QH2 implements C07VH {
    public final Map<String, Set<String>> a = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.a).clear();
    }
}
