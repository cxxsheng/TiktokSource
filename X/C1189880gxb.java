package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189880gxb extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public List<SuggestWord> h;
    public final /* synthetic */ VisualSearchSugFragment i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    public C1189880gxb(VisualSearchSugFragment visualSearchSugFragment) {
        this.i = visualSearchSugFragment;
        int iDip2Px = (int) UIUtils.dip2Px(2.0f);
        this.a = iDip2Px * 2;
        this.b = iDip2Px * 4;
        this.c = iDip2Px * 7;
        this.d = iDip2Px * 8;
        this.e = iDip2Px * 14;
        this.f = iDip2Px * 28;
        this.g = ScreenUtils.getScreenWidth(visualSearchSugFragment.requireContext());
        this.h = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LLLLIL(List<SuggestWord> words) {
        C1189990gxm c1189990gxm;
        InterfaceC1189960gxj interfaceC1189960gxj;
        Intrinsics.checkNotNullParameter(words, "words");
        if ((!words.isEmpty()) && (c1189990gxm = this.i.d) != null && (interfaceC1189960gxj = c1189990gxm.g) != null) {
            interfaceC1189960gxj.LJIIIZ(words.size());
        }
        this.h = words;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C1189870gxa c1189870gxa;
        SuggestWord suggestWord;
        C1189990gxm c1189990gxm;
        InterfaceC1189960gxj interfaceC1189960gxj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1189870gxa) && (c1189870gxa = (C1189870gxa) holder) != null && (suggestWord = c1189870gxa.c) != null && (c1189990gxm = c1189870gxa.d.i.d) != null && (interfaceC1189960gxj = c1189990gxm.g) != null) {
            interfaceC1189960gxj.LIZJ(suggestWord, c1189870gxa.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1189870gxa(this, context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String prefix;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1189870gxa c1189870gxa = (C1189870gxa) holder;
        SuggestWord recommendWord = this.h.get(i);
        c1189870gxa.getClass();
        Intrinsics.checkNotNullParameter(recommendWord, "recommendWord");
        c1189870gxa.c = recommendWord;
        String prefix2 = recommendWord.getPrefix();
        if (prefix2 != null && !StringsKt__StringsKt.isBlank(prefix2)) {
            prefix = recommendWord.getPrefix();
        } else {
            prefix = "";
        }
        TextView textView = c1189870gxa.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix);
        sb.append(recommendWord.getText());
        textView.setText(StringBuilderCache.release(sb));
        String tagText = recommendWord.getTagText();
        if (tagText != null && tagText.length() != 0) {
            c1189870gxa.b.setVisibility(0);
            c1189870gxa.b.setText(tagText);
            TextView textView2 = c1189870gxa.a;
            C1189880gxb c1189880gxb = c1189870gxa.d;
            textView2.setMaxWidth((((c1189880gxb.g - c1189880gxb.e) - (c1189880gxb.d * 3)) - c1189880gxb.a) - ((int) textView2.getPaint().measureText(tagText)));
            return;
        }
        c1189870gxa.b.setVisibility(8);
        TextView textView3 = c1189870gxa.a;
        C1189880gxb c1189880gxb2 = c1189870gxa.d;
        textView3.setMaxWidth(((c1189880gxb2.g - c1189880gxb2.e) - (c1189880gxb2.d * 3)) - c1189880gxb2.b);
    }
}
