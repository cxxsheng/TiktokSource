package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581180r8j extends C0XF0<ViewOnClickListenerC1581610r9Q, C1581200r8l> {
    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ViewOnClickListenerC1581610r9Q viewOnClickListenerC1581610r9Q) {
        C1581200r8l holder = (C1581200r8l) viewHolder;
        ViewOnClickListenerC1581610r9Q item = viewOnClickListenerC1581610r9Q;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.b = item;
        holder.h2(item.e);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1581200r8l.d;
        return C1581190r8k.LIZ(inflater, parent);
    }
}
