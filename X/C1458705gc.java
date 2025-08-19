package X;

import Y.ACListenerS16S0200000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1458705gc extends RecyclerView.Adapter<C1458805gd> {
    public final List<CountryCode> a;
    public final int b;
    public InterfaceC1458605gb c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1458705gc(List contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.a = contacts;
        this.b = R.layout.__res_0x7f0d0a7a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.b, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return new C1458805gd(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1458805gd holder = (C1458805gd) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        CountryCode countryCode = this.a.get(i);
        if (i != 0 && TextUtils.equals(this.a.get(i - 1).LIZIZ, countryCode.LIZIZ)) {
            holder.a.setVisibility(8);
        } else {
            holder.a.setVisibility(0);
            holder.a.setText(countryCode.LIZIZ);
        }
        if (countryCode.LIZIZ.length() == 0) {
            holder.a.setVisibility(8);
        }
        holder.b.setText(countryCode.LIZ);
        holder.c.setText(countryCode.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(this, countryCode, 413));
    }
}
