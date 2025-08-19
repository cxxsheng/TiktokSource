package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.luna.viewholder.LunaOriginMusicTitleInfo;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Avj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199361Avj extends AbstractC1334170kiK {
    public PerformanceInfoList A;
    public List<Track> B;
    public final AnonymousClass0593 v;
    public final int w;
    public RecyclerView x;
    public final ArrayList<Object> y;
    public int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.size();
    }

    public final String LLLLLZIL() {
        StringBuilder sb = StringBuilderCache.get();
        MusicPluginGlueService.LJ().LIZLLL();
        sb.append(C821560W4p.LIZ.LIZLLL());
        sb.append("&show_musician_card_in_sidebar=");
        sb.append(this.z);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.x = recyclerView;
    }

    public final Object LLLLLZ(int i) {
        if (i >= 0 && i < this.y.size()) {
            return this.y.get(i);
        }
        return null;
    }

    public final void LLLLLZL(PerformanceInfoList performanceInfo) {
        Intrinsics.checkNotNullParameter(performanceInfo, "performanceInfo");
        this.A = performanceInfo;
        List<Track> list = this.B;
        if (list != null && !list.isEmpty()) {
            LLLLZ(null, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (Intrinsics.areEqual(LLLLLZ(i), (Object) 1)) {
            return 1;
        }
        if (Intrinsics.areEqual(LLLLLZ(i), (Object) 2)) {
            return 2;
        }
        if (LLLLLZ(i) instanceof Track) {
            return 3;
        }
        if (LLLLLZ(i) instanceof PerformanceInfoList) {
            return 4;
        }
        return super.getBasicItemViewType(i);
    }

    public C2199361Avj(AnonymousClass0593 interaction, int i) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.v = interaction;
        this.w = i;
        this.y = new ArrayList<>();
    }

    public final void LLLLZ(String str, boolean z) {
        this.y.clear();
        if (LLLLLZIL().length() > 0 && this.w == 1) {
            this.y.add(1);
        }
        PerformanceInfoList performanceInfoList = this.A;
        if (performanceInfoList != null && performanceInfoList.isValid()) {
            this.y.add(performanceInfoList);
        }
        List<Track> list = this.B;
        if (list != null && (true ^ list.isEmpty())) {
            this.y.add(2);
            this.y.addAll(list);
        }
        notifyDataSetChanged();
        if (z && str != null) {
            C1349360l6p.LIZ();
            C1349350l6o.LJIIJJI(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object objLLLLLZ = LLLLLZ(i);
        if (holder instanceof C105E) {
            ((C105E) holder).h2(new LunaOriginMusicTitleInfo(C1900440zRf.LJFF(R.string.__res_0x7f116fb3), C1900440zRf.LJFF(R.string.__res_0x7f116fb2)));
            return;
        }
        if ((holder instanceof C2198181Atp) && (objLLLLLZ instanceof Track)) {
            ((C2198181Atp) holder).h2((Track) objLLLLLZ);
            return;
        }
        if (holder instanceof C2199391Avm) {
            C2199391Avm c2199391Avm = (C2199391Avm) holder;
            c2199391Avm.h2(LLLLLZIL());
            String uri = LLLLLZIL();
            Intrinsics.checkNotNullParameter(uri, "uri");
            c2199391Avm.a.loadUri(BulletUriBuilder.oldToNew(uri), null, c2199391Avm.b, new C1018420cV3());
            return;
        }
        if (!(holder instanceof C1349960l7n) || !(objLLLLLZ instanceof PerformanceInfoList)) {
            return;
        }
        ((C1349960l7n) holder).h2((PerformanceInfoList) objLLLLLZ);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b1d, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C2198181Atp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.v);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b67, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C1349960l7n(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.v);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b1d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C2198181Atp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.v);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2be0, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C105E(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2b66, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        return new C2199391Avm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }
}
