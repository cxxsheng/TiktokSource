package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0Lr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560030Lr4<L> implements Iterable<L>, KMappedMarker {
    public final LinkedHashSet<L> a = new LinkedHashSet<>();

    @Override // java.lang.Iterable
    public final Iterator<L> iterator() {
        Iterator<L> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        return it;
    }
}
