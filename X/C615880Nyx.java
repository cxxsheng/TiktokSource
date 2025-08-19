package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615880Nyx extends RecyclerView.Adapter<C615940Nz3> {
    public final List<C615860Nyv> a = new ArrayList();
    public Function1<? super String, Unit> b;
    public Function2<? super String, ? super String, Unit> c;
    public Function4<? super View, ? super C615860Nyv, ? super Integer, ? super Function0<Unit>, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C615940Nz3 holder = (C615940Nz3) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (((ArrayList) this.a).size() != 0) {
            C615860Nyv vo = (C615860Nyv) ((ArrayList) this.a).get(i);
            Function1<? super String, Unit> function1 = this.b;
            Function2<? super String, ? super String, Unit> function2 = this.c;
            Function4<? super View, ? super C615860Nyv, ? super Integer, ? super Function0<Unit>, Unit> function4 = this.d;
            holder.getClass();
            Intrinsics.checkNotNullParameter(vo, "vo");
            if (i != 0) {
                if (i != 1) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 1;
            }
            holder.a.D1(vo, function1, function2, function4, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ef6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowHeadBubbleBaseCard");
        return new C615940Nz3((WindowHeadBubbleBaseCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
