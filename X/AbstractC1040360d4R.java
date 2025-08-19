package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1040360d4R extends RecyclerView.ViewHolder {
    public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> a;
    public final C1040370d4S b;

    public final <S extends InterfaceC961310b0w, T extends AbstractC1040350d4Q<S>> T h2(Class<T> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return (T) this.b.get(c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1040360d4R(View itemView, List<? extends AbstractC1040350d4Q<? extends InterfaceC961310b0w>> componentList) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        this.a = componentList;
        this.b = new C1040370d4S(componentList);
        Iterator it = componentList.iterator();
        while (it.hasNext()) {
            AbstractC1040350d4Q abstractC1040350d4Q = (AbstractC1040350d4Q) it.next();
            abstractC1040350d4Q.LIZ = this.b;
            abstractC1040350d4Q.LJIILJJIL(itemView, this);
        }
    }
}
