package X;

import com.ss.android.ugc.aweme.sticker.types.composer.ComposerStickerPresenter;
import com.ss.android.ugc.effectmanager.effect.model.ComposerNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* renamed from: X.0xZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828700xZx implements List<ComposerNode>, KMutableList {
    public final /* synthetic */ List<ComposerNode> a;
    public final /* synthetic */ ComposerStickerPresenter b;

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends ComposerNode> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.addAll(i, elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends ComposerNode> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.addAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.containsAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<ComposerNode> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.List
    public final ListIterator<ComposerNode> listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List
    public final ListIterator<ComposerNode> listIterator(int i) {
        return this.a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.removeAll(elements);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.a.retainAll(elements);
    }

    @Override // java.util.List
    public final List<ComposerNode> subList(int i, int i2) {
        return this.a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        ((ArrayList) this.b.h).clear();
        this.b.j.setValue(this);
    }

    @Override // java.util.List
    public final ComposerNode get(int i) {
        return this.a.get(i);
    }

    @Override // java.util.List
    public final ComposerNode remove(int i) {
        return this.a.remove(i);
    }

    public C1828700xZx(ComposerStickerPresenter composerStickerPresenter) {
        this.b = composerStickerPresenter;
        this.a = composerStickerPresenter.h;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object element) {
        Intrinsics.checkNotNullParameter(element, "element");
        boolean zAdd = ((ArrayList) this.b.h).add(element);
        this.b.j.setValue(this);
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object element) {
        if (!(element instanceof ComposerNode)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        return this.a.contains(element);
    }

    @Override // java.util.List
    public final int indexOf(Object element) {
        if (!(element instanceof ComposerNode)) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        return this.a.indexOf(element);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object element) {
        if (!(element instanceof ComposerNode)) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        return this.a.lastIndexOf(element);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object element) {
        if (!(element instanceof ComposerNode)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(element, "element");
        boolean zRemove = ((ArrayList) this.b.h).remove(element);
        this.b.j.setValue(this);
        return zRemove;
    }

    @Override // java.util.List
    public final void add(int i, ComposerNode element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.a.add(i, element);
    }

    @Override // java.util.List
    public final ComposerNode set(int i, ComposerNode element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.a.set(i, element);
    }
}
