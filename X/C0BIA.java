package X;

import Y.ACListenerS43S0100000_6;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BIA extends RecyclerView.ViewHolder {
    public final C0BKK a;
    public List<C0BKD> b;
    public final RecyclerView c;
    public final C0BKB d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0BKB, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public C0BIA(View itemView, C0BKK c0bkk) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c0bkk;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l85);
        this.c = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l81);
        ?? r3 = new RecyclerView.Adapter<C0BKA>() { // from class: X.0BKB
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.b.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                C0BKD c0bkd;
                String str;
                String str2;
                TeenSearchViewModel teenSearchViewModel;
                TeenSearchViewModel teenSearchViewModel2;
                TeenSearchViewModel teenSearchViewModel3;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                int adapterPosition = holder.getAdapterPosition();
                String str3 = null;
                if (adapterPosition >= 0 && adapterPosition < this.a.b.size() && (c0bkd = this.a.b.get(adapterPosition)) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    C0BKK c0bkk2 = this.a.a;
                    if (c0bkk2 != null && (teenSearchViewModel3 = c0bkk2.a) != null) {
                        str = teenSearchViewModel3.k;
                    } else {
                        str = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("impr_id", str);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    C0BKK c0bkk3 = this.a.a;
                    if (c0bkk3 != null && (teenSearchViewModel2 = c0bkk3.a) != null) {
                        str2 = teenSearchViewModel2.k;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(str2));
                    eventMapBuilderNewBuilder.appendParam("words_source", "recom_search");
                    eventMapBuilderNewBuilder.appendParam("words_position", holder.getAdapterPosition());
                    eventMapBuilderNewBuilder.appendParam("words_content", c0bkd.LIZJ());
                    eventMapBuilderNewBuilder.appendParam("group_id", c0bkd.LIZ());
                    C0BKK c0bkk4 = this.a.a;
                    if (c0bkk4 != null && (teenSearchViewModel = c0bkk4.a) != null) {
                        str3 = teenSearchViewModel.b;
                    }
                    eventMapBuilderNewBuilder.appendParam("search_position", str3);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                    Intrinsics.checkNotNull(mapBuilder);
                    c1298460jmj.onEvent("trending_words_show", mapBuilder);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36ea, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0BKA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.a);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0BKD c0bkd;
                C0BKA holder = (C0BKA) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (i >= 0 && i < this.a.b.size() && (c0bkd = this.a.b.get(i)) != null) {
                    holder.getClass();
                    holder.d = c0bkd;
                    holder.c.setImageDrawable(null);
                    holder.b.setText(c0bkd.LIZJ());
                    int iLIZLLL = c0bkd.LIZLLL();
                    int[] iArr = C0BKE.LIZ;
                    if (iLIZLLL > 0 && iLIZLLL <= 2) {
                        Drawable drawable = ContextCompat.getDrawable(holder.itemView.getContext(), iArr[iLIZLLL - 1]);
                        String strLIZJ = c0bkd.LIZJ();
                        if (drawable != null) {
                            if (holder.b.getPaint().measureText(strLIZJ) <= holder.e - drawable.getIntrinsicWidth()) {
                                holder.c.setImageDrawable(drawable);
                            }
                        }
                    }
                }
            }
        };
        this.d = r3;
        recyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(), 2));
        recyclerView.setAdapter(r3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 597));
    }
}
