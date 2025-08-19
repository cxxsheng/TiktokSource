package X;

import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.0roj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607220roj implements ListIterator<AbsBarrage>, KMutableListIterator {
    public AbsBarrage a;
    public final ListIterator<AbsBarrage> b;
    public final InterfaceC1607230rok c;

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
        AbsBarrage next = this.b.next();
        this.a = next;
        return next;
    }

    @Override // java.util.ListIterator
    public final AbsBarrage previous() {
        AbsBarrage absBarragePrevious = this.b.previous();
        this.a = absBarragePrevious;
        return absBarragePrevious;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.b.remove();
        AbsBarrage absBarrage = this.a;
        if (absBarrage != null) {
            absBarrage.LJIILL(AbsBarrage.State.HIDDEN);
            this.c.LIZIZ(absBarrage);
        }
    }

    @Override // java.util.ListIterator
    public final void add(AbsBarrage absBarrage) {
        AbsBarrage absBarrage2 = absBarrage;
        ListIterator<AbsBarrage> listIterator = this.b;
        absBarrage2.LJIILL(AbsBarrage.State.VISIBLE);
        this.c.LIZ();
        listIterator.add(absBarrage2);
    }

    @Override // java.util.ListIterator
    public final void set(AbsBarrage absBarrage) {
        AbsBarrage absBarrage2 = absBarrage;
        ListIterator<AbsBarrage> listIterator = this.b;
        absBarrage2.LJIILL(AbsBarrage.State.VISIBLE);
        this.c.LIZ();
        listIterator.set(absBarrage2);
        AbsBarrage absBarrage3 = this.a;
        if (absBarrage3 != null) {
            absBarrage3.LJIILL(AbsBarrage.State.HIDDEN);
            this.c.LIZIZ(absBarrage3);
        }
    }

    public C1607220roj(ListIterator<AbsBarrage> listIterator, InterfaceC1607230rok interfaceC1607230rok) {
        this.b = listIterator;
        this.c = interfaceC1607230rok;
    }
}
