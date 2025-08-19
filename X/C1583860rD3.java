package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0rD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583860rD3 extends RecyclerView.Adapter<C1583830rD0> {
    public final Context a;
    public final LayoutInflater b;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public InterfaceC1583770rCu i;
    public final List<BaseEmoji> c = new ArrayList();
    public final boolean h = false;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((BaseEmoji) ((ArrayList) this.c).get(i)).getType().ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1583830rD0 c1583830rD0 = (C1583830rD0) viewHolder;
        BaseEmoji baseEmoji = (BaseEmoji) ((ArrayList) this.c).get(i);
        if (baseEmoji != null) {
            if (baseEmoji.getType() == BaseEmoji.Type.DummyEmoji) {
                c1583830rD0.itemView.setVisibility(4);
                return;
            }
            c1583830rD0.h2(baseEmoji);
            InterfaceC1583770rCu interfaceC1583770rCu = this.i;
            if (interfaceC1583770rCu == null) {
                return;
            }
            c1583830rD0.b = interfaceC1583770rCu;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        C1583830rD0 c1583830rD0 = new C1583830rD0(this.b.inflate(R.layout.__res_0x7f0d3cf4, (ViewGroup) null));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1583830rD0.itemView, new ViewGroup.LayoutParams(this.g / this.e, (int) C1752906my.LIZ(this.a, 62.0f)));
        return c1583830rD0;
    }

    public C1583860rD3(Context context, int i, int i2, int i3) {
        this.a = context;
        this.b = LayoutInflater.from(context);
        this.d = i;
        this.e = i2;
        this.f = i * i2;
        this.g = i3;
    }
}
