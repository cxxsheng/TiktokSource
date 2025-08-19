package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210185176u extends C0XF0<C178J, C177N> {
    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C178J item) {
        C177N holder = (C177N) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        item.getClass();
        holder.a.setText((CharSequence) null);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C177N(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc0, parent, false));
    }
}
