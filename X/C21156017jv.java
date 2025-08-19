package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21156017jv implements C07VH, InterfaceC21155917ju {
    public final InterfaceC1642330sjM a;
    public final HashMap<Object, C17QH> b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21155917ju
    public final Map<Object, C17QH> C9() {
        return this.b;
    }

    @Override // X.InterfaceC21155917ju
    public final C17QH HN0(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.b.get(key);
    }

    public C21156017jv(InterfaceC1642330sjM roomService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = roomService;
        this.b = new HashMap<>();
    }

    @Override // X.InterfaceC21155917ju
    public final void wI(Object key, C17QH filter) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.b.put(key, filter);
    }
}
