package X;

import Y.ACListenerS16S0200000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import java.util.List;

/* renamed from: X.05h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1461305h2 extends RecyclerView.Adapter<C1461405h3> {
    public final List<CountryCode> a;
    public final int b = R.layout.__res_0x7f0d03b3;
    public InterfaceC1461505h4 c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1461305h2(List list) {
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1461405h3(LayoutInflater.from(viewGroup.getContext()).inflate(this.b, (ViewGroup) null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1461405h3 c1461405h3 = (C1461405h3) viewHolder;
        CountryCode countryCode = this.a.get(i);
        if (i != 0 && TextUtils.equals(this.a.get(i - 1).LIZIZ, countryCode.LIZIZ)) {
            c1461405h3.a.setVisibility(8);
        } else {
            c1461405h3.a.setVisibility(0);
            c1461405h3.a.setText(countryCode.LIZIZ);
        }
        if (countryCode.LIZIZ.isEmpty()) {
            c1461405h3.a.setVisibility(8);
        }
        c1461405h3.b.setText(countryCode.LIZ);
        c1461405h3.c.setText(countryCode.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1461405h3.itemView, new ACListenerS16S0200000_2(countryCode, this, 263));
    }
}
