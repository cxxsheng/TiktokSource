package X;

import Y.ACListenerS41S0100000_3;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.arch.core.util.Function;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.ss.android.ugc.aweme.R;
import java.util.Collections;
import java.util.List;

/* renamed from: X.07aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1930007aR extends RecyclerView.Adapter<AbstractC1930107aS<RoomDecoration>> {
    public final int b;
    public final Function<RoomDecoration, Void> c;
    public List<RoomDecoration> a = Collections.emptyList();
    public final ACListenerS41S0100000_3 d = new ACListenerS41S0100000_3(this, 145);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC1930107aS) viewHolder).h2(this.a.get(i));
    }

    public C1930007aR(int i, C1480640oWZ c1480640oWZ) {
        this.b = i;
        this.c = c1480640oWZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            if (i == 1) {
                return new C1930307aU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3906, viewGroup, false), this.d);
            }
            throw new IllegalArgumentException("view type should be one of DECORATION and DECORATION_TEXT");
        }
        return new C1930207aT(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3905, viewGroup, false), this.d);
    }
}
