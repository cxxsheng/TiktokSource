package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05BR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05BR extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final C05BS b;
    public final List<RecCoverTitleBean> c;
    public final List<Long> d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<RecCoverTitleBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    public C05BR(Context mContext, C05BS listener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = mContext;
        this.b = listener;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            i2 = R.layout.__res_0x7f0d26fe;
        } else {
            i2 = R.layout.__res_0x7f0d26fd;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        return new C1298604vt(this, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < getItemCount() && (holder instanceof C1298604vt)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 55));
            RecCoverTitleBean bean = (RecCoverTitleBean) ((ArrayList) this.c).get(i);
            C1298604vt c1298604vt = (C1298604vt) holder;
            Intrinsics.checkNotNullParameter(bean, "bean");
            if (CoverTextEditorOptimizeExperiment.LIZ()) {
                c1298604vt.a.setBackgroundResource(R.drawable.__res_0x7f084aa6);
            } else {
                c1298604vt.a.setBackgroundResource(R.drawable.__res_0x7f084aa5);
            }
            c1298604vt.a.setText(bean.getContent());
            if (!((ArrayList) c1298604vt.b.d).contains(Long.valueOf(bean.getId()))) {
                ((ArrayList) c1298604vt.b.d).add(Long.valueOf(bean.getId()));
            }
        }
    }
}
