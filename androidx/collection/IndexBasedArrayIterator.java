package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* loaded from: classes32.dex */
public abstract class IndexBasedArrayIterator<T> implements Iterator<T>, KMutableIterator {
    public boolean canRemove;
    public int index;
    public int size;

    public abstract T elementAt(int i);

    public abstract void removeAt(int i);

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.index < this.size) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            T tElementAt = elementAt(this.index);
            this.index++;
            this.canRemove = true;
            return tElementAt;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.canRemove) {
            int i = this.index - 1;
            this.index = i;
            removeAt(i);
            this.size--;
            this.canRemove = false;
            return;
        }
        "Call next() before removing an element.".toString();
        throw new IllegalStateException("Call next() before removing an element.");
    }

    public IndexBasedArrayIterator(int i) {
        this.size = i;
    }
}
