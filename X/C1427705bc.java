package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1427705bc extends RecyclerView.Adapter<C1427805bd> {
    public final InterfaceC1427605bb a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public List<? extends InterfaceC1094210eTI> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1427805bd holder = (C1427805bd) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.f.get(i).LJII(this.b, holder.a);
        holder.b.setText(this.f.get(i).label());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 60));
        if (this.f.get(i).s2()) {
            holder.itemView.setAlpha(this.f.get(i).LJIIL());
        } else {
            holder.itemView.setAlpha(1.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.e) {
            i2 = R.layout.__res_0x7f0d20e8;
        } else if (!this.b) {
            i2 = R.layout.__res_0x7f0d20e6;
        } else {
            i2 = R.layout.__res_0x7f0d20e7;
        }
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1427805bd c1427805bd = new C1427805bd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (this.c) {
            c1427805bd.b.setVisibility(8);
        }
        DmtTextView dmtTextView = c1427805bd.b;
        Integer numValueOf = Integer.valueOf(this.d);
        if (numValueOf.intValue() != 0) {
            z = true;
        }
        if (Boolean.valueOf(z).booleanValue()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = numValueOf.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(parent.getResources(), R.color.__res_0x7f061900);
        }
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        return c1427805bd;
    }

    public C1427705bc(InterfaceC1427605bb listener, boolean z, boolean z2, int i, boolean z3) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = z;
        this.c = z2;
        this.d = i;
        this.e = z3;
        this.f = CollectionsKt__CollectionsKt.emptyList();
    }
}
