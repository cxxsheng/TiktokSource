package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1El1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294641El1 extends RecyclerView.Adapter<AbstractC2294591Ekw<? extends InterfaceC1101290eei>> {
    public List<InterfaceC1101290eei> a = new ArrayList();
    public final HashMap<Class<? extends InterfaceC1101290eei>, AbstractC2294651El2<InterfaceC1101290eei, AbstractC2294591Ekw<InterfaceC1101290eei>>> b = new HashMap<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC2294591Ekw holder = (AbstractC2294591Ekw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.LLJILJIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC2294591Ekw holder = (AbstractC2294591Ekw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetached();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC1101290eei interfaceC1101290eei = this.a.get(i);
        AbstractC2294651El2<InterfaceC1101290eei, AbstractC2294591Ekw<InterfaceC1101290eei>> abstractC2294651El2 = this.b.get(interfaceC1101290eei.getClass());
        if (abstractC2294651El2 != null) {
            return abstractC2294651El2.LIZ(interfaceC1101290eei);
        }
        throw new NotImplementedError(null, 1, null);
    }

    public final void LLLLIL(Class<? extends InterfaceC1101290eei> clazz, AbstractC2294651El2<? extends InterfaceC1101290eei, ? extends AbstractC2294591Ekw<? extends InterfaceC1101290eei>> binder) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(binder, "binder");
        this.b.put(clazz, binder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC2294591Ekw holder = (AbstractC2294591Ekw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getClass();
        Intrinsics.checkNotNullParameter(this, "adapter");
        getItemCount();
        holder.onBind(this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Collection<AbstractC2294651El2<InterfaceC1101290eei, AbstractC2294591Ekw<InterfaceC1101290eei>>> collectionValues = this.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            AbstractC2294651El2 abstractC2294651El2 = (AbstractC2294651El2) it.next();
            if (abstractC2294651El2.LIZIZ(i)) {
                return (RecyclerView.ViewHolder) abstractC2294651El2.LIZJ(parent);
            }
        }
        throw new NotImplementedError(null, 1, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC2294591Ekw holder = (AbstractC2294591Ekw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        holder.getClass();
        Intrinsics.checkNotNullParameter(this, "adapter");
        getItemCount();
        holder.h2(this.a.get(i), payloads);
    }
}
