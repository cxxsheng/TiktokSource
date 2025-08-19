package X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21215717tY {
    public final C21215217tT LIZ;
    public final List<InterfaceC21216517tg> LIZIZ;

    public final List<InterfaceC21216517tg> LIZIZ() {
        return CollectionsKt___CollectionsKt.toList(this.LIZIZ);
    }

    public final void LIZ(C21212317t0 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((CopyOnWriteArrayList) this.LIZIZ).add(result);
    }

    public C21215717tY(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = new CopyOnWriteArrayList();
    }
}
