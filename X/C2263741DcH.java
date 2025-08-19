package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import com.ss.android.ugc.aweme.social.gif.GifScene;
import com.ss.android.ugc.aweme.social.gif.SearchGifViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263741DcH extends JediBaseSingleTypeAdapter<GifEmoji> {
    public final InterfaceC1893780zGv A;
    public final GifEmojiListViewModel B;
    public final CommentColorMode C;
    public C2263811DcO D;
    public GifScene z;

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SearchGifViewHolder searchGifViewHolder = new SearchGifViewHolder(parent, this.A, this.z, this.C);
        searchGifViewHolder.h = this.D;
        return searchGifViewHolder;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        SearchGifViewHolder searchGifViewHolder;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        C1050390dKc c1050390dKcLIZ = null;
        if ((holder instanceof SearchGifViewHolder) && (searchGifViewHolder = (SearchGifViewHolder) holder) != null) {
            Context context = searchGifViewHolder.itemView.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity);
            }
            if (CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
                searchGifViewHolder.withState((JediViewModel) searchGifViewHolder.e.getValue(), new ALambdaS510S0200000_37(c1050390dKcLIZ, searchGifViewHolder, 76));
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        SearchGifViewHolder searchGifViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof SearchGifViewHolder) && (searchGifViewHolder = (SearchGifViewHolder) holder) != null && CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            searchGifViewHolder.withState((JediViewModel) searchGifViewHolder.e.getValue(), new ALambdaS921S0100000_37(searchGifViewHolder, 519));
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.z == GifScene.QUICK_GIF) {
            DmtStatusView dmtStatusView2 = new DmtStatusView(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView2, new RecyclerView.LayoutParams(0, 0));
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d0424, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            TextView textView = (TextView) viewInflate;
            textView.setTextColor(CommentColorUtil.LIZ(UGFileUtilsKt.getContext(), R.color.TextPrimary, this.C));
            boolean zLIZIZ = C846410X2e.LIZIZ(C1041280d5v.LIZJ());
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(UGFileUtilsKt.getContext());
            builderCreateDefaultBuilder.setColorMode(zLIZIZ ? 1 : 0);
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            return new C1334180kiL(this, dmtStatusView2, textView);
        }
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        Context context = parent.getContext();
        if (context != null) {
            View view = viewHolderOnCreateFooterViewHolder.itemView;
            if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-2, -1));
                int iLIZ = CommentColorUtil.LIZ(context, R.color.TextPrimary, this.C);
                DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
                dmtTextView.setTextColor(iLIZ);
                dmtTextView.setText(R.string.__res_0x7f112b06);
                DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
                dmtTextView2.setTextColor(iLIZ);
                dmtTextView2.setText(R.string.__res_0x7f11226e);
                DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(context);
                builderCreateDefaultBuilder2.setEmptyView(dmtTextView2);
                builderCreateDefaultBuilder2.setErrorView(dmtTextView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder2);
            }
        }
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.C0DXG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        String id;
        GifEmojiListViewModel gifEmojiListViewModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (holder instanceof SearchGifViewHolder) {
            SearchGifViewHolder searchGifViewHolder = (SearchGifViewHolder) holder;
            GifScene scene = this.z;
            searchGifViewHolder.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            searchGifViewHolder.c = scene;
        }
        super.onBindViewHolder(holder, i, payloads);
        GifEmoji gifEmoji = (GifEmoji) DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if (gifEmoji != null && (id = gifEmoji.getId()) != null && (gifEmojiListViewModel = this.B) != null && !((ArrayList) gifEmojiListViewModel.c).contains(id)) {
            ((ArrayList) gifEmojiListViewModel.c).add(id);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2263741DcH(C0D2H parent, GifScene scene, InterfaceC1893780zGv gifEmojiActionListener, GifEmojiListViewModel gifEmojiListViewModel, CommentColorMode colorMode, int i) {
        super(parent, new DiffUtil.ItemCallback<GifEmoji>() { // from class: X.1DcI
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(GifEmoji p0, GifEmoji p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(GifEmoji gifEmoji, GifEmoji gifEmoji2) {
                GifEmoji p0 = gifEmoji;
                GifEmoji p1 = gifEmoji2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.getId(), p1.getId());
            }
        }, (JediListPrefetcher.Fetcher) null);
        gifEmojiListViewModel = (i & 8) != 0 ? null : gifEmojiListViewModel;
        colorMode = (i & 32) != 0 ? CommentColorMode.MODE_LIGHT : colorMode;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(gifEmojiActionListener, "gifEmojiActionListener");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.z = scene;
        this.A = gifEmojiActionListener;
        this.B = gifEmojiListViewModel;
        this.C = colorMode;
    }
}
