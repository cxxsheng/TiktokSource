package X;

import Y.ACListenerS43S0100000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0BdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296610BdA extends RecyclerView.Adapter<AbstractC296620BdB<RoomDecoration>> {
    public final C0BK5 d;
    public final List<RoomDecoration> a = new ArrayList();
    public int b = -1;
    public int c = -1;
    public final ACListenerS43S0100000_6 e = new ACListenerS43S0100000_6(this, 235);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.b;
        if (i == i2) {
            return 1;
        }
        if (i > i2 && i < this.c) {
            return 3;
        }
        if (i == this.c) {
            return 2;
        }
        return 4;
    }

    public final void LLLLIL(C1480460oWH c1480460oWH) {
        if (c1480460oWH == null) {
            return;
        }
        if (c1480460oWH.LJIIIIZZ() != null && c1480460oWH.LJIIIIZZ().size() > 0) {
            this.a.add(null);
            this.a.addAll(c1480460oWH.LJIIIIZZ());
            this.b = (this.a.size() - c1480460oWH.LJIIIIZZ().size()) - 1;
        }
        if (c1480460oWH.LJI() != null && c1480460oWH.LJI().size() > 0) {
            this.a.add(null);
            this.a.addAll(c1480460oWH.LJI());
            this.c = (this.a.size() - c1480460oWH.LJI().size()) - 1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC296620BdB) viewHolder).h2(((ArrayList) this.a).get(i));
    }

    public C296610BdA(C1480460oWH c1480460oWH, C0BK5 c0bk5) {
        LLLLIL(c1480460oWH);
        this.d = c0bk5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return new C296650BdE(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3906, viewGroup, false), this.e);
                }
                return new C296660BdF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3905, viewGroup, false), this.e);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3c46, viewGroup, false);
            return new AbstractC296620BdB<RoomDecoration>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0BdC
                @Override // X.AbstractC296620BdB
                public final /* bridge */ /* synthetic */ void h2(RoomDecoration roomDecoration) {
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3c45, viewGroup, false);
        return new AbstractC296620BdB<RoomDecoration>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0BdD
            @Override // X.AbstractC296620BdB
            public final /* bridge */ /* synthetic */ void h2(RoomDecoration roomDecoration) {
            }
        };
    }
}
