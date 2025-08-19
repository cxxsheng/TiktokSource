package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765910vwg {
    public static final ConcurrentHashMap<String, C1765910vwg> LIZIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<C10CQ> LIZ;

    public C1765910vwg(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.LIZ = new CopyOnWriteArrayList<>();
    }

    public final void LIZ(C10CQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.add(listener);
    }
}
