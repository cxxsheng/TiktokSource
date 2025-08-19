package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692470QzC extends RecyclerView.Adapter<C692480QzD> {
    public List<C692500QzF> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C692500QzF> list = this.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("models");
            list = null;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C692480QzD holder = (C692480QzD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(i, holder, false, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02a9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C692480QzD(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLIL(int i, InterfaceC692490QzE interfaceC692490QzE, boolean z, boolean z2) {
        List<C692500QzF> list = this.a;
        List<C692500QzF> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("models");
            list = null;
        }
        if (i < list.size() && i >= 0) {
            List<C692500QzF> list3 = this.a;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("models");
            } else {
                list2 = list3;
            }
            int i2 = list2.get(i).LIZIZ;
            if (i2 != 1) {
                if (i2 != 2) {
                    interfaceC692490QzE.l();
                    return;
                } else {
                    interfaceC692490QzE.A(z2);
                    return;
                }
            }
            interfaceC692490QzE.LLIIJLIL(z);
        }
    }
}
