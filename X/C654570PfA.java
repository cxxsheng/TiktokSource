package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654570PfA<T> extends RecyclerView.Adapter<AbstractC654630PfG<T>> {
    public final int a;
    public InterfaceC654660PfJ<T> b;
    public final InterfaceC654650PfI<T> c;
    public List<? extends T> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends T> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        T t2;
        AbstractC654630PfG holder = (AbstractC654630PfG) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends T> list = this.d;
        if (list != null && (t2 = list.get(i)) != null) {
            holder.h2(i, t2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC654660PfJ<T> interfaceC654660PfJ = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2020, parent, false);
        if (this.a > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(this.a, C1621630sBy.LIZJ(150.0f)));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        AbstractC654630PfG<T> abstractC654630PfGLIZ = interfaceC654660PfJ.LIZ((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        abstractC654630PfGLIZ.a = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC654630PfGLIZ.itemView, R.id.fam);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        abstractC654630PfGLIZ.i2((HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return abstractC654630PfGLIZ;
    }

    public C654570PfA(int i, InterfaceC654660PfJ vhProvider, C654610PfE adapterClickCallback) {
        Intrinsics.checkNotNullParameter(vhProvider, "vhProvider");
        Intrinsics.checkNotNullParameter(adapterClickCallback, "adapterClickCallback");
        this.a = i;
        this.b = vhProvider;
        this.c = adapterClickCallback;
    }
}
