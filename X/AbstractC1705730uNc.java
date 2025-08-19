package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1705730uNc {
    public final List<InterfaceC1710610uVU<?>> LIZ = new ArrayList();

    public abstract void LIZ();

    public List<InterfaceC1710610uVU<?>> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0uNb] */
    public final C1705720uNb LIZJ(AbstractC1705730uNc other) {
        Intrinsics.checkNotNullParameter(other, "other");
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1705730uNc[]{this, other});
        return new AbstractC1705730uNc(listListOf) { // from class: X.0uNb
            public final List<AbstractC1705730uNc> LIZIZ;

            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                Iterator<T> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((AbstractC1705730uNc) it.next()).LIZ();
                }
            }

            @Override // X.AbstractC1705730uNc
            public final List<InterfaceC1710610uVU<?>> LIZIZ() {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((AbstractC1705730uNc) it.next()).LIZIZ());
                }
                return arrayList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listListOf, "subBuilders");
                this.LIZIZ = listListOf;
            }
        };
    }
}
