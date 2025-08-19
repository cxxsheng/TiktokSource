package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0XEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C849740XEz extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<?> a;
    public InterfaceC293720BWl b;

    public C849740XEz() {
        this(Collections.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public void setItems(List<?> list) {
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        LLLLIL(viewHolder).LJ(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        LLLLIL(viewHolder).LJFF(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        LLLLIL(viewHolder).LJI(viewHolder);
    }

    public C849740XEz(List<?> list) {
        C0XEP c0xep = new C0XEP();
        this.a = list;
        this.b = c0xep;
    }

    public final C0XF0 LLLLIL(RecyclerView.ViewHolder viewHolder) {
        return ((C0XEP) this.b).LIZ(viewHolder.getItemViewType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        LLLLIL(viewHolder).getClass();
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return ((C0XEP) this.b).LIZ(getItemViewType(i)).LIZ(this.a.get(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r7) {
        /*
            r6 = this;
            java.util.List<?> r0 = r6.a
            java.lang.Object r5 = r0.get(r7)
            X.0BWl r4 = r6.b
            java.lang.Class r3 = r5.getClass()
            X.0XEP r4 = (X.C0XEP) r4
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.indexOf(r3)
            r1 = -1
            if (r2 != r1) goto L37
            r2 = 0
        L1a:
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r2 >= r0) goto L4d
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto L37
            int r2 = r2 + 1
            goto L1a
        L37:
            if (r2 == r1) goto L4d
            X.0BWl r0 = r6.b
            X.0XEP r0 = (X.C0XEP) r0
            java.util.List<X.0XF2<?>> r0 = r0.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0XF2 r0 = (X.C0XF2) r0
            int r0 = r0.LIZ(r5)
            int r2 = r2 + r0
            return r2
        L4d:
            me.drakeet.multitype.BinderNotFoundException r1 = new me.drakeet.multitype.BinderNotFoundException
            java.lang.Class r0 = r5.getClass()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C849740XEz.getItemViewType(int):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        throw new IllegalAccessError("You should not call this method. Call RecyclerView.Adapter#onBindViewHolder(holder, position, payloads) instead.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        C0XF0<?, ?> c0xf0LIZ = ((C0XEP) this.b).LIZ(i);
        c0xf0LIZ.a = this;
        return c0xf0LIZ.LIZLLL(layoutInflaterFrom, viewGroup);
    }

    public final <T> void LLLLJI(Class<? extends T> cls, C0XF0<T, ?> c0xf0) {
        ((C0XEP) this.b).LIZIZ(cls);
        InterfaceC293720BWl interfaceC293720BWl = this.b;
        C0XF2<T> c0xf2 = new C0XF2<T>() { // from class: X.0XF1
            @Override // X.C0XF2
            public final int LIZ(T t2) {
                return 0;
            }
        };
        C0XEP c0xep = (C0XEP) interfaceC293720BWl;
        ((ArrayList) c0xep.LIZ).add(cls);
        ((ArrayList) c0xep.LIZIZ).add(c0xf0);
        ((ArrayList) c0xep.LIZJ).add(c0xf2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        ((C0XEP) this.b).LIZ(viewHolder.getItemViewType()).LIZJ(this.a.get(i), viewHolder, list);
    }
}
