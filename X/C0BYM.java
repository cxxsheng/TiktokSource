package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.GuestApplyPaidQueueViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYM extends C0XF0<C0BYL, GuestApplyPaidQueueViewHolder> {
    public final Function1<Integer, Unit> b;
    public final boolean c;
    public final Function1<Integer, Unit> d;

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0BYL c0byl) {
        GuestApplyPaidQueueViewHolder holder = (GuestApplyPaidQueueViewHolder) viewHolder;
        C0BYL item = c0byl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h2(item.LIZ, item.LIZIZ, item.LIZJ);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d400e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new GuestApplyPaidQueueViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, this.d);
    }

    public C0BYM(Function1 tabClickListener, Function1 function1, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        function1 = (i & 4) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(tabClickListener, "tabClickListener");
        this.b = tabClickListener;
        this.c = z;
        this.d = function1;
    }
}
