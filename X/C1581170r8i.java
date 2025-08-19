package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581170r8i extends C0XF0<ViewOnClickListenerC1581590r9O, C1581200r8l> {
    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ViewOnClickListenerC1581590r9O viewOnClickListenerC1581590r9O) {
        C1581200r8l holder = (C1581200r8l) viewHolder;
        ViewOnClickListenerC1581590r9O item = viewOnClickListenerC1581590r9O;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.c = item;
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
