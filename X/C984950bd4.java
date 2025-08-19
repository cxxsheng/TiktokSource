package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984950bd4 extends RecyclerView.OnScrollListener {
    public final CopyOnWriteArraySet<InterfaceC985450bds> a = new CopyOnWriteArraySet<>();
    public boolean b;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1 && !this.b) {
            Iterator<InterfaceC985450bds> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            this.b = true;
        }
    }
}
