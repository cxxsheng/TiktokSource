package X;

import Y.ACListenerS9S0101000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OC, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OC extends RecyclerView.Adapter<C08OD> {
    public final MutableLiveData<String> a;
    public final MutableLiveData<SearchPropMobEvent> b;
    public final C1826370xWC c;
    public final Function0<String> d;
    public final List<Pair<String, Long>> e;
    public String f;
    public Pair<String, ? extends Set<Integer>> g;
    public boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    public final void LLLLIL() {
        if (this.h) {
            return;
        }
        this.h = true;
        int i = 0;
        for (Pair<String, Long> pair : this.e) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair<String, Long> pair2 = pair;
            if (this.g == null) {
                this.g = new Pair<>(this.f, new LinkedHashSet());
            }
            Pair<String, ? extends Set<Integer>> pair3 = this.g;
            if (pair3 != null && (!Intrinsics.areEqual(pair3.getFirst(), this.f) || !pair3.getSecond().contains(Integer.valueOf(i)))) {
                pair3.getSecond().add(Integer.valueOf(i));
                this.b.setValue(new SearchPropMobEvent.GuessTagTrendingWordsShow(String.valueOf(i2), pair2.getFirst(), this.d.invoke(), pair2.getSecond().longValue(), this.f));
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e82, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08OD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
    }

    public final void LLLLJI(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            this.f = str;
            ((ArrayList) this.e).clear();
            ((ArrayList) this.e).addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C08OD holder = (C08OD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            holder.a.setText((CharSequence) ((Pair) ((ArrayList) this.e).get(i)).getFirst());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 8));
        }
    }

    public C08OC(MutableLiveData itemClickLiveEvent, MutableLiveData searchPropMobEvent, C1826370xWC stickerViewConfigure, Function0 panelUnfold) {
        Intrinsics.checkNotNullParameter(itemClickLiveEvent, "itemClickLiveEvent");
        Intrinsics.checkNotNullParameter(searchPropMobEvent, "searchPropMobEvent");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        this.a = itemClickLiveEvent;
        this.b = searchPropMobEvent;
        this.c = stickerViewConfigure;
        this.d = panelUnfold;
        this.e = new ArrayList();
    }
}
