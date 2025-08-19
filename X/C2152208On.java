package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2152208On extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final HotSpotListDialog a;
    public List<? extends HotSearchItem> b;
    public final int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C2152208On(HotSpotListDialog fragment, HotSpotMainViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = fragment;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        this.c = R.layout.__res_0x7f0d15f5;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.08Oo] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), this.c, p0, false);
        int i2 = C2152108Om.c;
        Intrinsics.checkNotNull(view);
        ?? r1 = new InterfaceC2151908Ok() { // from class: X.08Oo
            @Override // X.InterfaceC2151908Ok
            public final void LIZ(HotSearchItem item, int i3) {
                Intrinsics.checkNotNullParameter(item, "item");
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_click", (Map<String, String>) C1320190kLm.LJFF(context, item, i3 + 1), "com.ss.android.ugc.aweme.hotspot.list.HotSpotListHeaderAdapter", "com.ss.android.ugc.aweme.hotspot.list.HotSpotListHeaderAdapter$onCreateViewHolder$1", "onClick", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
                BaseHotSpotListDialog.switch$default(this.a, item, null, 2, null);
            }
        };
        Intrinsics.checkNotNullParameter(view, "view");
        return new C2152108Om(view, r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C2152108Om c2152108Om = (C2152108Om) p0;
        HotSearchItem item = this.b.get(i);
        c2152108Om.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        String word = item.getWord();
        Intrinsics.checkNotNull(word);
        if (word.length() <= 10) {
            c2152108Om.b.setText(item.getWord());
        } else {
            TextView textView = c2152108Om.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            String word2 = item.getWord();
            Intrinsics.checkNotNull(word2);
            sb.append((Object) word2.subSequence(0, 9));
            sb.append("...");
            textView.setText(StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2152108Om.itemView, new ACListenerS3S0201000_4(i, c2152108Om, item, 13));
        if (!item.getHasSentMob()) {
            item.setHasSentMob(true);
            Context context = c2152108Om.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_show", (Map<String, String>) C1320190kLm.LJFF(context, item, i + 1), "com.ss.android.ugc.aweme.hotspot.list.HotSpotListHeaderAdapter", "com.ss.android.ugc.aweme.hotspot.list.HotSpotListHeaderAdapter$HeaderViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
        }
    }
}
