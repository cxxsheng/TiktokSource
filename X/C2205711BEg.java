package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.1BEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205711BEg implements ListIterator<Aweme>, KMutableListIterator {
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return -1;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return C2205701BEf.b;
    }

    @Override // java.util.ListIterator
    public final Aweme previous() {
        return C2205701BEf.b;
    }

    @Override // java.util.ListIterator
    public final void add(Aweme element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // java.util.ListIterator
    public final void set(Aweme element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }
}
