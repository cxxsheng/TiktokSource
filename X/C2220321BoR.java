package X;

import Y.AComparatorS72S0000000_19;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220321BoR {
    public final C2372461HnF LIZ;
    public volatile CopyOnWriteArrayList<C2372471HnG> LIZIZ;

    public C2220321BoR(C2372461HnF config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new CopyOnWriteArrayList<>();
    }

    public final void LIZ(C2372471HnG data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LIZIZ.size() < this.LIZ.LIZIZ()) {
            this.LIZIZ.add(data);
        } else {
            CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.LIZIZ);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(this.LIZIZ, new AComparatorS72S0000000_19(71)));
        this.LIZIZ.clear();
        this.LIZIZ.addAll(mutableList);
    }
}
