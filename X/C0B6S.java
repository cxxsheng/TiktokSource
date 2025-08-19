package X;

import Y.ACListenerS6S0110000_2;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.search.impl.search.LiveSearchHistoryManager;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B6S extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C288140BAz> a;
    public final String b;
    public C08TT c;
    public boolean d;
    public final C0B6T e;

    public final int LLLLIL() {
        if (((ArrayList) this.a).size() > 10) {
            return 10;
        }
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!this.d && ((ArrayList) this.a).size() > 5) {
            return 6;
        }
        if (this.d && ((ArrayList) this.a).size() > 5) {
            return LLLLIL() + 1;
        }
        return LLLLIL();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0B6T] */
    public C0B6S(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new ArrayList();
        this.b = "";
        ViewModelProviders.of(activity).get(LiveSearchIntermediateViewModel.class);
        this.e = new InterfaceC1297404vh() { // from class: X.0B6T
            @Override // X.InterfaceC1297404vh
            public final void LIZ() {
                C0B6S c0b6s = this.LIZ;
                c0b6s.d = true;
                c0b6s.notifyDataSetChanged();
                HashMap map = new HashMap();
                map.put("action_type", "show_all");
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_history", false, map, new Object[0]);
            }

            @Override // X.InterfaceC1297404vh
            public final void deleteAll() {
                C0B6S c0b6s = this.LIZ;
                c0b6s.d = false;
                ((ArrayList) c0b6s.a).clear();
                this.LIZ.notifyDataSetChanged();
                LiveSearchHistoryManager.LIZ.getClass();
                LiveSearchHistoryManager.LIZIZ(new ArrayList());
                HashMap map = new HashMap();
                map.put("action_type", "clear_all");
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_history", false, map, new Object[0]);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!this.d && ((ArrayList) this.a).size() > 5 && i == 5) {
            return 2;
        }
        if (this.d && ((ArrayList) this.a).size() > 5 && i == LLLLIL()) {
            return 3;
        }
        if (i >= 0 && i < ((ArrayList) this.a).size() && ((C288140BAz) ((ArrayList) this.a).get(i)).LIZLLL()) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            int i2 = C0B4F.b;
            return C0B4G.LIZ(parent, this.c);
        }
        if (i != 3 && i != 2) {
            int i3 = C0B6W.a;
            return C0B6U.LIZ(parent);
        }
        int i4 = C0B6W.a;
        return C0B6U.LIZ(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        boolean z = true;
        if (itemViewType == 1) {
            ((C0B4F) holder).h2((C288140BAz) ((ArrayList) this.a).get(i), this.b, i, new C0B4H() { // from class: X.0B6V
                @Override // X.C0B4H
                public final void LIZ(int i3) {
                    if (i3 >= 0 && i3 < ((ArrayList) this.LIZ.a).size()) {
                        ((ArrayList) this.LIZ.a).remove(i3);
                    }
                    this.LIZ.notifyDataSetChanged();
                }
            });
            return;
        }
        if (!(holder instanceof C0B6W)) {
            return;
        }
        if (itemViewType != 2) {
            z = false;
        }
        C0B6T listener = this.e;
        Intrinsics.checkNotNullParameter(listener, "listener");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.text);
        if (z) {
            i2 = R.string.__res_0x7f11aeb6;
        } else {
            i2 = R.string.__res_0x7f11aeb7;
        }
        textView.setText(C1621630sBy.LJJIII(i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS6S0110000_2(listener, z, 26));
    }
}
