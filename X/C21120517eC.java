package X;

import com.bytedance.android.anya.MVIState;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.17eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21120517eC<T extends MVIState<?>> extends C21120317eA<T>.a<T, ListIterator<T>> implements ListIterator<T>, KMutableListIterator {
    public final /* synthetic */ C21120317eA e;

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.c - 1;
        this.c = i;
        this.a = i;
        return ((ListIterator) this.b).previous();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        MVIState mVIState = (MVIState) obj;
        mVIState.notifyParentNodeChange = this.e.LIZLLL();
        this.e.LJI(new C21119617e3(this.a));
        ((ListIterator) this.b).set(mVIState);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        MVIState mVIState = (MVIState) obj;
        mVIState.notifyParentNodeChange = this.e.LIZLLL();
        this.e.LJI(new C21120217e9(this.c));
        this.c++;
        this.a = -1;
        ((ListIterator) this.b).add(mVIState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21120517eC(C21120317eA c21120317eA, ListIterator<T> listIterator, int i) {
        super(listIterator, i);
        this.e = c21120317eA;
    }
}
