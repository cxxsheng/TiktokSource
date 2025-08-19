package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2151108Oc extends RecyclerView.Adapter<C2151008Ob> implements InterfaceC2150908Oa {
    public List<C16J4> a;
    public InterfaceC2151208Od b;
    public C16J4 c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C16J4> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setData(List<C16J4> list) {
        this.a = list;
        if (list != null) {
            for (C16J4 c16j4 : list) {
                Integer numLJFF = c16j4.LJFF();
                if (numLJFF != null && numLJFF.intValue() == 1) {
                    this.c = c16j4;
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C2151008Ob(parent);
    }

    @Override // X.InterfaceC2150908Oa
    public final void LLIILZL(View target, C16J4 item) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC2151208Od interfaceC2151208Od = this.b;
        if (interfaceC2151208Od != null && interfaceC2151208Od.LIZ(target, item)) {
            return;
        }
        this.c = item;
        InterfaceC2151208Od interfaceC2151208Od2 = this.b;
        if (interfaceC2151208Od2 != null) {
            interfaceC2151208Od2.LIZIZ(target, item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C16J4 c16j4;
        C2151008Ob holder = (C2151008Ob) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C16J4> list = this.a;
        if (list != null && (c16j4 = list.get(i)) != null) {
            boolean zAreEqual = Intrinsics.areEqual(c16j4, this.c);
            holder.getClass();
            holder.b.setText(c16j4.LIZIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS18S0200000_4(holder, c16j4, 368));
            if (zAreEqual) {
                holder.b.setTextColor(holder.d);
            } else {
                holder.b.setTextColor(holder.c);
            }
            holder.a = this;
        }
    }
}
