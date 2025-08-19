package X;

import com.bytedance.live.zdanmaku.data.Danmaku;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.0rgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602230rgg<T extends Danmaku> implements ListIterator<T>, KMutableListIterator {
    public T a;
    public final ListIterator<T> b;
    public final InterfaceC1602200rgd<T> c;

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        T next = this.b.next();
        this.a = next;
        return next;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        T tPrevious = this.b.previous();
        this.a = tPrevious;
        return tPrevious;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.b.remove();
        T t2 = this.a;
        if (t2 != null) {
            t2.LJFF(Danmaku.State.HIDDEN);
            this.c.LIZIZ(t2);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        Danmaku danmaku = (Danmaku) obj;
        ListIterator<T> listIterator = this.b;
        danmaku.LJFF(Danmaku.State.VISIBLE);
        this.c.LIZ(danmaku);
        listIterator.add(danmaku);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        Danmaku danmaku = (Danmaku) obj;
        ListIterator<T> listIterator = this.b;
        danmaku.LJFF(Danmaku.State.VISIBLE);
        this.c.LIZ(danmaku);
        listIterator.set(danmaku);
        T t2 = this.a;
        if (t2 != null) {
            t2.LJFF(Danmaku.State.HIDDEN);
            this.c.LIZIZ(t2);
        }
    }

    public C1602230rgg(ListIterator<T> listIterator, InterfaceC1602200rgd<T> interfaceC1602200rgd) {
        this.b = listIterator;
        this.c = interfaceC1602200rgd;
    }
}
