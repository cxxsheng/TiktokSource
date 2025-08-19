package X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309890k5A<D> extends AbstractC1309930k5E<D> {
    public final List<AbstractC1309890k5A<?>> c;

    @Override // X.AbstractC1309930k5E
    public void LIZ() {
        Iterator<AbstractC1309890k5A<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.AbstractC1309930k5E
    public void LIZJ() {
        Iterator<AbstractC1309890k5A<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.AbstractC1309930k5E
    public void LIZLLL() {
        Iterator<AbstractC1309890k5A<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    public D LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1309890k5A(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = new ArrayList();
    }

    public final void LJI(List<? extends AbstractC1309890k5A<?>> childList) {
        Intrinsics.checkNotNullParameter(childList, "childList");
        for (AbstractC1309930k5E abstractC1309930k5E : childList) {
            abstractC1309930k5E.b = this.b;
            ((ArrayList) this.c).add(abstractC1309930k5E);
        }
    }

    @Override // X.AbstractC1309930k5E
    public void LIZIZ(int i, Object obj) {
        if (obj == null) {
            return;
        }
        for (AbstractC1309890k5A<?> abstractC1309890k5A : this.c) {
            abstractC1309890k5A.LIZIZ(i, abstractC1309890k5A.LJII(obj));
        }
    }
}
