package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.widget.KolCustomRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.149b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202600149b extends RecyclerView.Adapter<C202601149c> {
    public final C149U a;
    public final RecyclerView b;
    public final ArrayList<InterfaceC202605149g> c;
    public final HashSet<String> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC202605149g interfaceC202605149g = (InterfaceC202605149g) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (interfaceC202605149g == null || !Intrinsics.areEqual(interfaceC202605149g.isLoading(), Boolean.TRUE)) {
            return 0;
        }
        return 1;
    }

    public C202600149b(C149U listener, KolCustomRecyclerView rv) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.a = listener;
        this.b = rv;
        this.c = new ArrayList<>();
        this.d = new HashSet<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0756, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C202601149c(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.d, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0758, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C202601149c(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a, this.d, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C202603149e c202603149e;
        C202601149c holder = (C202601149c) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC202605149g interfaceC202605149g = (InterfaceC202605149g) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (interfaceC202605149g != null) {
            if (!Intrinsics.areEqual(interfaceC202605149g.isLoading(), Boolean.TRUE)) {
                String str = null;
                if ((interfaceC202605149g instanceof C202603149e) && (c202603149e = (C202603149e) interfaceC202605149g) != null) {
                    holder.getClass();
                    holder.h = i;
                    C202603149e c202603149e2 = holder.i;
                    if (c202603149e2 != null) {
                        str = c202603149e2.LIZ;
                    }
                    if (!Intrinsics.areEqual(str, c202603149e.LIZ)) {
                        FrescoHelper.bindImage(holder.c, c202603149e.LIZJ);
                        FrescoHelper.LIZJ(holder.d, c202603149e.LJ);
                        TextView textView = holder.e;
                        if (textView != null) {
                            textView.setText(c202603149e.LJFF);
                        }
                        holder.i = c202603149e;
                    }
                    C202603149e c202603149e3 = holder.i;
                    if (c202603149e3 != null && c202603149e3.LJIIL) {
                        TextView textView2 = holder.g;
                        if (textView2 != null) {
                            textView2.setVisibility(0);
                        }
                    } else {
                        TextView textView3 = holder.g;
                        if (textView3 != null) {
                            textView3.setVisibility(8);
                        }
                    }
                    boolean z = c202603149e.LJIIJJI;
                    if (!Intrinsics.areEqual(holder.j, Boolean.valueOf(z))) {
                        holder.j = Boolean.valueOf(z);
                        if (z) {
                            ImageView imageView = holder.f;
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f08111c);
                            }
                        } else {
                            ImageView imageView2 = holder.f;
                            if (imageView2 != null) {
                                imageView2.setImageResource(R.drawable.__res_0x7f08111d);
                            }
                        }
                    }
                }
            }
            if (getItemCount() - i == 5) {
                this.a.LIZIZ();
            }
        }
    }
}
