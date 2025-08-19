package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829850xbo extends RecyclerView.Adapter<C1829620xbR> {
    public final C1829910xbu<InterfaceC1829780xbh> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZJ.size();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0xbr] */
    public C1829850xbo(YaTaInstance yaTaInstance) {
        this.a = new C1829910xbu<>(yaTaInstance, this, new DiffUtil.ItemCallback<InterfaceC1829780xbh>() { // from class: X.0xbr
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(InterfaceC1829780xbh interfaceC1829780xbh, InterfaceC1829780xbh interfaceC1829780xbh2) {
                return C1829890xbs.LIZ(interfaceC1829780xbh, interfaceC1829780xbh2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(InterfaceC1829780xbh interfaceC1829780xbh, InterfaceC1829780xbh interfaceC1829780xbh2) {
                return Intrinsics.areEqual(interfaceC1829780xbh.LIZJ().LJIJJ(), interfaceC1829780xbh2.LIZJ().LJIJJ());
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.LIZJ.get(i).LIZIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1829620xbR c1829620xbR = (C1829620xbR) viewHolder;
        InterfaceC1829780xbh interfaceC1829780xbh = this.a.LIZJ.get(i);
        c1829620xbR.a = interfaceC1829780xbh;
        interfaceC1829780xbh.LIZLLL(c1829620xbR.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        Object next;
        Iterator<T> it = this.a.LIZJ.iterator();
        while (true) {
            view = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1829780xbh) next).LIZIZ() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1829780xbh interfaceC1829780xbh = (InterfaceC1829780xbh) next;
        if (interfaceC1829780xbh != null) {
            View viewLIZ = interfaceC1829780xbh.LIZ();
            if (viewLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new RecyclerView.LayoutParams(-1, -2));
                view = viewLIZ;
            }
            if (view == null) {
                Intrinsics.throwNpe();
            }
            C1829620xbR c1829620xbR = new C1829620xbR(view);
            c1829620xbR.a = interfaceC1829780xbh;
            return c1829620xbR;
        }
        throw new RuntimeException("create vh error.");
    }
}
