package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: X.0sjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642480sjb implements C07VH {
    public final Map<String, PriorityQueue<C1642500sjd>> a = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.a).clear();
    }
}
