package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectInnerVideoAdapter;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304440jwN extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC1304240jw3 {
    public final TeenCollectTabFragment a;
    public final List<Aweme> b;
    public final List<TeenAlbumInfo> c;
    public C1300500jq1 d;
    public C1304220jw1 e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = !this.c.isEmpty() ? 1 : 0;
        if (!this.b.isEmpty()) {
            return i + 1;
        }
        return i;
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        C1304220jw1 c1304220jw1 = this.e;
        if (c1304220jw1 != null) {
            c1304220jw1.LJIILJJIL(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0 && (!this.b.isEmpty())) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1304220jw1) {
            holder.getClass();
            EventBusWrapper.unregister(holder);
        }
    }

    public C1304440jwN(TeenCollectTabFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1300500jq1) {
            C1300500jq1 c1300500jq1 = (C1300500jq1) holder;
            this.d = c1300500jq1;
            if (c1300500jq1 != null) {
                c1300500jq1.h2(new C1305130jxU(0, this.b, (Integer) null, 12));
                return;
            }
            return;
        }
        if (!(holder instanceof C1304220jw1)) {
            return;
        }
        C1304220jw1 c1304220jw1 = (C1304220jw1) holder;
        this.e = c1304220jw1;
        if (c1304220jw1 == null) {
            return;
        }
        c1304220jw1.h2(new C1305130jxU(0, this.c, (Integer) null, 12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36b0, parent, false);
        if (i == 1) {
            final TeenCollectTabFragment teenCollectTabFragment = this.a;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new TeenCollectBaseBlockViewHolder<Aweme>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, teenCollectTabFragment) { // from class: X.0jq1
                @Override // X.InterfaceC1304240jw3
                public final void LJIILJJIL(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
                public final int k2() {
                    return R.drawable.__res_0x7f085e6a;
                }

                @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
                public final int l2() {
                    return R.string.__res_0x7f118981;
                }

                @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
                public final AbstractC1304430jwM<Aweme> i2() {
                    return new TeenCollectInnerVideoAdapter(this.a);
                }

                @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
                public final HashMap<String, String> j2() {
                    String string;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("page_type", "detail_aweme");
                    Bundle arguments = this.a.getArguments();
                    if (arguments == null || (string = arguments.getString("enter_from")) == null) {
                        string = "";
                    }
                    pairArr[1] = TuplesKt.to("enter_from", string);
                    return MapsKt__MapsKt.hashMapOf(pairArr);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, teenCollectTabFragment);
                    Intrinsics.checkNotNullParameter(teenCollectTabFragment, "fragment");
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        TeenCollectTabFragment teenCollectTabFragment2 = this.a;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1304220jw1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, teenCollectTabFragment2);
    }
}
