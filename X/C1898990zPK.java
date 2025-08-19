package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.0zPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898990zPK implements Iterator<View>, KMutableIterator {
    public int a;
    public final /* synthetic */ ViewGroup b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.getChildCount()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        ViewGroup viewGroup = this.b;
        int i = this.a - 1;
        this.a = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, i);
    }

    @Override // java.util.Iterator
    public final View next() {
        ViewGroup viewGroup = this.b;
        int i = this.a;
        this.a = i + 1;
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    public C1898990zPK(ViewGroup viewGroup) {
        this.b = viewGroup;
    }
}
