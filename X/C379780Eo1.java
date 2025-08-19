package X;

import X.AbstractC380560EpH;
import X.InterfaceC379220En7;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379780Eo1<M extends InterfaceC379220En7, E extends AbstractC380560EpH> implements InterfaceC381750ErC<M> {
    public final Function0<InterfaceC379550Ene<M, E>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C379780Eo1(Function0<? extends InterfaceC379550Ene<M, E>> storageProvider) {
        Intrinsics.checkNotNullParameter(storageProvider, "storageProvider");
        this.LIZ = storageProvider;
    }

    @Override // X.InterfaceC381750ErC
    public final void LIZ(List<? extends M> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ.invoke().LJIIIIZZ().LIZ(items);
    }

    @Override // X.InterfaceC381750ErC
    public final void delete(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.LIZ.invoke().LJIIIIZZ().LJI(CollectionsKt___CollectionsKt.filterNotNull(ids), null);
    }
}
