package X;

import Y.ACListenerS29S1100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.SearchHotWordView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366550lYY extends RecyclerView.Adapter<SearchHotWordView.SearchHotWordVh> {
    public final RecyclerView a;
    public InterfaceC1229704km b;
    public final List<String> c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C1366550lYY(RecyclerView rv) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.a = rv;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f8e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SearchHotWordView.SearchHotWordVh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        SearchHotWordView.SearchHotWordVh holder = (SearchHotWordView.SearchHotWordVh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.c).size()) {
            String hotWord = (String) ((ArrayList) this.c).get(i);
            InterfaceC1229704km interfaceC1229704km = this.b;
            holder.getClass();
            Intrinsics.checkNotNullParameter(hotWord, "hotWord");
            Object value = holder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(hotWord);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS29S1100000_2(interfaceC1229704km, hotWord, 19));
            if (!this.d) {
                TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0lYZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayoutManager linearLayoutManager;
                        RecyclerView.LayoutManager layoutManager = this.a.a.getLayoutManager();
                        if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            int i2 = i;
                            C1366550lYY c1366550lYY = this.a;
                            if (linearLayoutManager.findLastVisibleItemPosition() == i2 && !c1366550lYY.d) {
                                c1366550lYY.d = true;
                                C1742570vL2.LIZ("enter_store_search_perf");
                            }
                        }
                    }
                });
            }
        }
    }
}
