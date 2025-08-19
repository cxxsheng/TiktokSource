package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FV9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FV9 {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1FV8] */
    public static C1FV8 LIZ(List defaultHandlers) {
        Intrinsics.checkNotNullParameter(defaultHandlers, "defaultHandlers");
        ?? r2 = new C1FV7<DATA, STATE>() { // from class: X.1FV8
            public static final /* synthetic */ int b = 0;
            public final List<C1FV6<DATA, STATE>> a = new ArrayList();

            @Override // X.C1FV7
            public final void LIZIZ(C1FV6<DATA, STATE> handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                ((ArrayList) this.a).add(handler);
            }

            @Override // X.C1FV7
            public final void LIZJ(Function1<? super C1FV6<DATA, STATE>, Boolean> predicate) {
                Intrinsics.checkNotNullParameter(predicate, "predicate");
                CollectionsKt__MutableCollectionsKt.removeAll((List) this.a, (Function1) predicate);
            }

            @Override // X.C1FV6
            public final void LIZ(int i, InterfaceC568000M9j interfaceC568000M9j, Object obj) {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    ((C1FV6) it.next()).LIZ(i, interfaceC568000M9j, obj);
                }
            }
        };
        Iterator it = defaultHandlers.iterator();
        while (it.hasNext()) {
            r2.LIZIZ((C1FV6) it.next());
        }
        return r2;
    }
}
